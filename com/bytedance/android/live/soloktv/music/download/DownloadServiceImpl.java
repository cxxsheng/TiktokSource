package com.bytedance.android.live.soloktv.music.download;

import X.C0PDC;
import X.C270280Abn;
import X.C271050Ad2;
import X.C652320PbX;
import X.C652340PbZ;
import X.C652410Pbg;
import X.C652510Pbq;
import X.C653560PdX;
import X.C653580PdZ;
import X.C657670PkA;
import X.C668970Q5s;
import X.InterfaceC652420Pbh;
import X.InterfaceC652450Pbk;
import X.InterfaceC653400PdH;
import X.InterfaceC657780PkL;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.music.download.DownloadException;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.soloktv.model.PracticeSongModel;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel$preparePracticeResource$3;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS102S0100100_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class DownloadServiceImpl implements InterfaceC652450Pbk {
    public InterfaceC652420Pbh LIZ;
    public Disposable LIZIZ;
    public PublishSubject<Boolean> LIZJ;
    public PublishSubject<Boolean> LIZLLL;
    public PublishSubject<Boolean> LJ;
    public Context LJFF;
    public C652340PbZ LJI;
    public String LJII;
    public String LJIIIIZZ;

    public final void LIZJ() {
        C652320PbX c652320PbX;
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        C270280Abn.LIZ().LJ();
        C652340PbZ c652340PbZ = this.LJI;
        if ((c652340PbZ instanceof C652320PbX) && (c652320PbX = (C652320PbX) c652340PbZ) != null) {
            c652320PbX.LJIILJJIL = null;
            c652320PbX.LJIIJJI = null;
            c652320PbX.LJIIL = null;
        }
        C653580PdZ.G.getClass();
        C652510Pbq.LIZJ(null);
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LIZLLL();
    }

    @Override // X.InterfaceC652450Pbk
    public final void LIZ(C652410Pbg result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LIZJ();
    }

    @Override // X.InterfaceC652450Pbk
    public final void LIZIZ(C652410Pbg result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LIZJ();
    }

    public final void LIZLLL(PracticeSongViewModel$preparePracticeResource$3 callback) {
        C652320PbX c652320PbX;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C652340PbZ c652340PbZ = this.LJI;
        if (c652340PbZ == null) {
            return;
        }
        this.LIZ = callback;
        Intrinsics.checkNotNull(c652340PbZ);
        MusicPanel musicPanel = c652340PbZ.LIZ;
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.LIZJ = PublishSubject.create();
        this.LIZLLL = PublishSubject.create();
        this.LJ = PublishSubject.create();
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LIZJ = System.currentTimeMillis();
        this.LIZIZ = Observable.zip(this.LIZJ, this.LJ, new BiFunction() { // from class: X.06tu
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                boolean z;
                Boolean t1 = (Boolean) obj;
                Boolean t2 = (Boolean) obj2;
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                if (t1.booleanValue() && t2.booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, musicPanel, 53), 151), new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, musicPanel, 54), 151));
        long jCurrentTimeMillis = System.currentTimeMillis();
        C653580PdZ.G.getClass();
        PracticeSongModel practiceSongModel = C652510Pbq.LIZ().i;
        if (practiceSongModel != null) {
            practiceSongModel.LIZJ(new ALambdaS102S0100100_15(this, jCurrentTimeMillis, 1));
        }
        C652340PbZ c652340PbZ2 = this.LJI;
        if ((c652340PbZ2 instanceof C652320PbX) && (c652320PbX = (C652320PbX) c652340PbZ2) != null) {
            c652320PbX.LJIILIIL = this.LIZJ;
            c652320PbX.LJIILJJIL = this.LIZ;
        }
        if (c652340PbZ2 != null) {
            Context context = this.LJFF;
            String str = this.LJII;
            if (str == null) {
                str = "";
            }
            C652340PbZ.LJ(c652340PbZ2, context, str, this.LJIIIIZZ, false, 20);
        }
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        KtvMusicControlManager ktvMusicControlManagerLIZ = C270280Abn.LIZ();
        C652340PbZ node = this.LJI;
        Intrinsics.checkNotNull(node);
        ktvMusicControlManagerLIZ.getClass();
        Intrinsics.checkNotNullParameter(node, "node");
        ktvMusicControlManagerLIZ.LJI(node, this);
        ktvMusicControlManagerLIZ.LIZIZ.LIZIZ(node);
        Function1<? super IMusicControlNode, Unit> function1 = ktvMusicControlManagerLIZ.LIZJ;
        if (function1 != null) {
            function1.invoke(node);
        }
    }

    public final void LJ(Function3<? super MusicPanel, ? super String, ? super String, Unit> delayDownloadCallback, Function3<? super MusicPanel, ? super Integer, ? super String, Unit> errorCallback) {
        C652320PbX c652320PbX;
        String strLJJIFFI;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(delayDownloadCallback, "delayDownloadCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LIZJ = System.currentTimeMillis();
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.LIZIZ = Observable.zip(this.LIZJ, this.LIZLLL, new BiFunction() { // from class: X.06tt
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                boolean z;
                Boolean t1 = (Boolean) obj;
                Boolean t2 = (Boolean) obj2;
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                if (t1.booleanValue() && t2.booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 341), 151), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 342), 151));
        C652340PbZ c652340PbZ = this.LJI;
        if ((c652340PbZ instanceof C652320PbX) && (c652320PbX = (C652320PbX) c652340PbZ) != null) {
            c652320PbX.LJIIJJI = delayDownloadCallback;
            c652320PbX.LJIIL = errorCallback;
            MusicPanel panel = c652320PbX.LIZ;
            Intrinsics.checkNotNullParameter(panel, "panel");
            int i = 1;
            if (!KtvUtilsKt.LJJIJ(panel)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current music not support origin switch ;; isSupportAccompaniment == ");
                sb.append(KtvUtilsKt.LJJIII(panel));
                sb.append(" ;; isSupportOrigin == ");
                sb.append(KtvUtilsKt.LJJIJIIJIL(panel));
                ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb));
                PublishSubject<Boolean> publishSubject = c652320PbX.LJIILIIL;
                if (publishSubject != null) {
                    publishSubject.onNext(Boolean.TRUE);
                }
                C652510Pbq c652510Pbq = C653580PdZ.G;
                C0PDC c0pdc = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
                c652510Pbq.getClass();
                C652510Pbq.LIZJ(c0pdc);
            } else {
                C652510Pbq c652510Pbq2 = C653580PdZ.G;
                C0PDC c0pdc2 = new C0PDC(DownloadResourceType.OTHER_RESOURCE, true);
                c652510Pbq2.getClass();
                C652510Pbq.LIZJ(c0pdc2);
                KtvMusicManager.LJIIJJI = c652320PbX.LJIILJJIL;
                if (C668970Q5s.LJJLIIIJ().getEnableFakeMusicSound() && !TextUtils.isEmpty(C668970Q5s.LJJLIIIJ().getFakeMusicSoundUrl())) {
                    C652320PbX.LJIIJ(panel);
                }
                KtvMusicManager.LJ(ktvMusicManager, panel, c652320PbX.LJIILL, false, new C271050Ad2(false, false, 30), false, 20);
            }
            KtvMusic music = c652320PbX.LIZ.getMusic();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C653560PdX.LIZ.getClass();
            if (C653560PdX.LJIIIZ()) {
                i = 2;
            }
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            C653580PdZ.G.getClass();
            InterfaceC653400PdH interfaceC653400PdH = C652510Pbq.LIZ().r;
            if (interfaceC653400PdH != null) {
                long jLJIILIIL = music.LJIILIIL();
                String strLJIJJ = music.LJIJJ();
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (strLJJIFFI = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                    strLJJIFFI = music.LJJIFFI();
                }
                interfaceC653400PdH.LIZLLL(new C657670PkA(jLJIILIIL, strLJIJJ, strLJJIFFI, 0L, i, 32), null, new InterfaceC657780PkL() { // from class: X.0Pba
                    @Override // X.InterfaceC657780PkL
                    public final void LIZJ(C657670PkA param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // X.InterfaceC657780PkL
                    public final void LIZIZ(C657670PkA param, String localPath, String vid, String str) throws JSONException {
                        MusicPanel value;
                        Intrinsics.checkNotNullParameter(param, "param");
                        Intrinsics.checkNotNullParameter(localPath, "localPath");
                        Intrinsics.checkNotNullParameter(vid, "vid");
                        InterfaceC652420Pbh interfaceC652420Pbh = this.LIZ.LIZ;
                        if (interfaceC652420Pbh != null) {
                            C652460Pbl c652460Pbl = new C652460Pbl();
                            C653580PdZ.G.getClass();
                            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
                            if (interfaceC1162704ZyAl1 != null) {
                                value = interfaceC1162704ZyAl1.getValue();
                            } else {
                                value = null;
                            }
                            interfaceC652420Pbh.LIZJ(c652460Pbl, value, str, jCurrentTimeMillis2);
                        }
                        PublishSubject<Boolean> publishSubject2 = this.LIZ.LIZLLL;
                        if (publishSubject2 != null) {
                            publishSubject2.onNext(Boolean.TRUE);
                        }
                        C652520Pbr c652520Pbr = C652520Pbr.LIZ;
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        c652520Pbr.getClass();
                        JSONObject jSONObject = new JSONObject();
                        c652520Pbr.LJIIL(jSONObject);
                        jSONObject.put("download_url", localPath);
                        jSONObject.put("type", "mv");
                        jSONObject.put("resource_key", vid);
                        jSONObject.put("error_code", 0);
                        jSONObject.put("duration", jCurrentTimeMillis3);
                        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.BusinessSoloKtvDownloadResult, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                        String strLIZIZ = C269880Ab9.LIZIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SoloKtvFullLinkMonitor");
                        sb2.append(" :");
                        sb2.append("type: mv download success");
                        sb2.append(", invoke class :");
                        sb2.append(C652520Pbr.class.getSimpleName());
                        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                        String strLIZIZ2 = C269880Ab9.LIZIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("DownloadServiceImpl");
                        sb3.append(" :");
                        sb3.append("listenMvDownLoad success");
                        sb3.append(", invoke class :");
                        sb3.append(C652350Pba.class.getSimpleName());
                        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC657780PkL
                    public final void LIZ(C657670PkA param, int i2, String str, String vid, String str2) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Intrinsics.checkNotNullParameter(vid, "vid");
                        PublishSubject<Boolean> publishSubject2 = this.LIZ.LIZLLL;
                        MusicPanel value = null;
                        if (publishSubject2 != null) {
                            publishSubject2.onError(new DownloadException(str, null));
                        }
                        InterfaceC652420Pbh interfaceC652420Pbh = this.LIZ.LIZ;
                        if (interfaceC652420Pbh != null) {
                            C652460Pbl c652460Pbl = new C652460Pbl();
                            C653580PdZ.G.getClass();
                            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
                            if (interfaceC1162704ZyAl1 != null) {
                                value = interfaceC1162704ZyAl1.getValue();
                            }
                            interfaceC652420Pbh.LIZIZ(c652460Pbl, value, i2, str, str2);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("listenMvDownLoad failed, des: ");
                        sb2.append(str);
                        String strRelease = StringBuilderCache.release(sb2);
                        String strLIZIZ = C269880Ab9.LIZIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("DownloadServiceImpl");
                        sb3.append(" :");
                        sb3.append(strRelease);
                        sb3.append(", invoke class :");
                        sb3.append(C652350Pba.class.getSimpleName());
                        ALogger.i(strLIZIZ, StringBuilderCache.release(sb3));
                    }
                });
            }
        }
    }
}
