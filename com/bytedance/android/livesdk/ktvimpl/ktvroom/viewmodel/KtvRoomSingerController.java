package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0C7H;
import X.C0PRG;
import X.C0PS0;
import X.C0PV5;
import X.C0PV8;
import X.C0PVD;
import X.C0PVG;
import X.C0PVI;
import X.C0PVJ;
import X.C0PVK;
import X.C0PVL;
import X.C0PVR;
import X.C0PVZ;
import X.C0PWE;
import X.C0PWP;
import X.C1631590sS2;
import X.C18567078w;
import X.C1887107Ko;
import X.C269530Aaa;
import X.C269880Ab9;
import X.C269910AbC;
import X.C269950AbG;
import X.C270280Abn;
import X.C270760AcZ;
import X.C299210BhM;
import X.C307620Buv;
import X.C307660Buz;
import X.C311420C2n;
import X.C648770PQa;
import X.C650070PVa;
import X.C650160PVj;
import X.C652410Pbg;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1162704Zy;
import X.InterfaceC639450Ovs;
import X.InterfaceC649050PRc;
import X.InterfaceC650530PWu;
import X.InterfaceC652450Pbk;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvRoomSingerController extends C0PVD implements InterfaceC652450Pbk {
    public static final /* synthetic */ int LJJIJIIJI = 0;
    public final C0PV5 LIZ;
    public final InterfaceC639450Ovs LIZIZ;
    public final InterfaceC649050PRc LIZJ;
    public final Function2<Integer, Long, Unit> LIZLLL;
    public C650070PVa LJ;
    public boolean LJFF;
    public C0PV8 LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final MutableLiveData<Boolean> LJIIIZ;
    public final MutableLiveData<Boolean> LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public Disposable LJIIZILJ;
    public final CompositeDisposable LJIJ;
    public final EmptyDisposable LJIJI;
    public final long LJIJJ;
    public final C0PVR LJIJJLI;
    public boolean LJIL;
    public long LJJ;
    public final long LJJI;
    public final KtvContext LJJIFFI;
    public final boolean LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final C299210BhM LJJIIJZLJL;
    public final InterfaceC649050PRc LJJIIZ;
    public JSONObject LJJIIZI;
    public KtvMusic LJJIJ;

    @Override // X.InterfaceC652450Pbk
    public final void LIZIZ(C652410Pbg result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.C0PVD
    public final void LJI(C0PV8 seiModel, JSONObject sourceSei) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        Intrinsics.checkNotNullParameter(sourceSei, "sourceSei");
    }

    public final BaseCoreViewModel LJIILJJIL() {
        return (BaseCoreViewModel) this.LJJIFFI.ol1().getValue();
    }

    public final KtvCoreController LJIILL() {
        return (KtvCoreController) this.LJJIII.getValue();
    }

    public final InterfaceC650530PWu LJIILLIIL() {
        return (InterfaceC650530PWu) this.LJJIIJ.getValue();
    }

    public final void LJIIIZ() {
        this.LJIIZILJ.dispose();
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("有歌词，开始ping");
        sb.append(", invoke class :");
        sb.append(KtvRoomSingerController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(0L, this.LJIJJ, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "interval(...)");
        Disposable disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 607), 273));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJIIZILJ = disposableSubscribe;
    }

    public final void LJIIJ() {
        this.LJIIZILJ.dispose();
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("没有歌词，开始ping");
        sb.append(", invoke class :");
        sb.append(KtvRoomSingerController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(0L, this.LJIJJ, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "interval(...)");
        Disposable disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 608), 273));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJIIZILJ = disposableSubscribe;
    }

    public final void LJIJJ() {
        AbstractC650090PVc c0pvi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("togglePause:sendPauseEvent is pause: ");
        sb.append(LJIILL().LJIILL);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvRoomSingerController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        BaseCoreViewModel baseCoreViewModelLJIILJJIL = LJIILJJIL();
        if (baseCoreViewModelLJIILJJIL != null) {
            if (LJIILL().LJIILL) {
                c0pvi = new C0PVJ(null);
            } else {
                c0pvi = new C0PVI(0);
            }
            baseCoreViewModelLJIILJJIL.aQ(c0pvi, "KtvRoomSingerController");
        }
    }

    @Override // X.C0PVD
    public final void LJIIIIZZ() {
        BaseCoreViewModel baseCoreViewModelLJIILJJIL;
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("歌曲演唱结束，停止发送sei");
        sb.append(", invoke class :");
        sb.append(KtvRoomSingerController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        this.LJIIZILJ.dispose();
        this.LJIJ.dispose();
        EmptyDisposable emptyDisposable = this.LJIJI;
        if (emptyDisposable != null) {
            emptyDisposable.dispose();
        }
        LJIILL().LJIIJJI();
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ(this.LJJIIJZLJL);
        C0PVZ curState = null;
        if (!C270760AcZ.LJIIIIZZ()) {
            LJIILL().LJIIIZ();
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1162704ZyNl1 = ktvContextLJI.nl1()) != null) {
                interfaceC1162704ZyNl1.setValue(null);
            }
        }
        BaseCoreViewModel baseCoreViewModelLJIILJJIL2 = LJIILJJIL();
        if (baseCoreViewModelLJIILJJIL2 != null) {
            curState = baseCoreViewModelLJIILJJIL2.getCurState();
        }
        if (!(curState instanceof C650160PVj)) {
            KtvContext.L1.getClass();
            if (C269950AbG.LIZ(C0PWP.LJI()) == null && (baseCoreViewModelLJIILJJIL = LJIILJJIL()) != null) {
                baseCoreViewModelLJIILJJIL.aQ(C0PVL.LIZJ, "KtvRoomSingerController");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIIL() throws org.json.JSONException {
        /*
            r6 = this;
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = r6.LJIILL()
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r0.LJIIIIZZ
            if (r0 == 0) goto Ld6
            com.bytedance.android.livesdk.message.model.KtvMusic r5 = r0.getMusic()
            if (r5 == 0) goto Ld6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "获取歌词url，"
            r1.append(r0)
            java.util.List r0 = r5.LJIILLIIL()
            java.lang.String r3 = ""
            if (r0 == 0) goto L27
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L28
        L27:
            r0 = r3
        L28:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = X.C269880Ab9.LIZIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = ", invoke class :"
            r1.append(r0)
            java.lang.Class<com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController> r0 = com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "lyrics_type"
            int r0 = r5.LJIILL()
            org.json.JSONObject r2 = r2.put(r1, r0)
            float r0 = r5.LJIJI()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "lyrics_offset"
            org.json.JSONObject r1 = r2.put(r0, r1)
            java.util.List r0 = r5.LJIILLIIL()
            if (r0 == 0) goto L79
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            if (r0 == 0) goto L79
            r3 = r0
        L79:
            java.lang.String r0 = "lyric_url"
            org.json.JSONObject r2 = r1.put(r0, r3)
            org.json.JSONArray r1 = new org.json.JSONArray
            java.util.List r0 = r5.LJFF()
            r1.<init>(r0)
            java.lang.String r0 = "copyrighted_app_ids"
            org.json.JSONObject r4 = r2.put(r0, r1)
            org.json.JSONArray r3 = new org.json.JSONArray
            java.util.Map r2 = r5.LJIIIIZZ()
            if (r2 == 0) goto Lad
            X.0PV9 r0 = X.C0PV9.LIZ
            r0.getClass()
            long r0 = X.C0PV9.LIZLLL
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r2.get(r0)
            X.09fR r0 = (X.C2470609fR) r0
            if (r0 == 0) goto Lad
            java.util.List<java.lang.String> r0 = r0.b
            if (r0 != 0) goto Lb1
        Lad:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Lb1:
            r3.<init>(r0)
            java.lang.String r0 = "copyrighted_region_ids"
            org.json.JSONObject r2 = r4.put(r0, r3)
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = r6.LJIILL()
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r0.LJIIIIZZ
            if (r0 == 0) goto Ld2
            boolean r1 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIJZLJL(r0)
            r0 = 1
            if (r1 != r0) goto Ld2
            java.lang.String r1 = "midi_url"
            java.lang.String r0 = r5.LJIJJLI()
            r2.put(r1, r0)
        Ld2:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        Ld6:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController.LJIIL():org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIILIIL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController.LJIILIIL():org.json.JSONObject");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PVD
    public final void LJII(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) throws JSONException {
        Intrinsics.checkNotNullParameter(valid, "valid");
        AbstractC650250PVs abstractC650250PVs = (AbstractC650250PVs) valid.LIZLLL;
        if (abstractC650250PVs != null) {
            LJIJI(abstractC650250PVs);
        }
    }

    @Override // X.InterfaceC652450Pbk
    public final void LIZ(C652410Pbg result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (C0PVG.LIZ[result.LIZ.ordinal()] == 1) {
            C307620Buv.f.getClass();
            if (!C269530Aaa.LIZLLL() && !((Boolean) KtvSettingHelper.LLIIJLIL.getValue()).booleanValue()) {
                LJIJJ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PVD
    public final void LIZJ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        KtvMusic music;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C0PVZ c0pvz = (C0PVZ) valid.LIZJ;
        if ((c0pvz instanceof C0PWE) && !(valid.LIZ instanceof C0PWE)) {
            MusicPanel musicPanelLIZIZ = c0pvz.LIZIZ();
            if (musicPanelLIZIZ == null || (music = musicPanelLIZIZ.getMusic()) == null || !KtvUtilsKt.LJJI(music)) {
                C307620Buv.f.getClass();
                if (!C269530Aaa.LIZLLL()) {
                    return;
                }
            }
            InterfaceC650530PWu interfaceC650530PWuLJIILLIIL = LJIILLIIL();
            if (interfaceC650530PWuLJIILLIIL != null) {
                interfaceC650530PWuLJIILLIIL.LIZ();
            }
        }
    }

    public static void LJIIJJI(KtvRoomSingerController ktvRoomSingerController) {
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        List<MusicPanel> listFl1;
        MusicPanel musicPanel;
        KtvMusic music;
        if (!ktvRoomSingerController.LJIILJJIL) {
            ktvRoomSingerController.LJIILL = "cut";
        }
        BaseCoreViewModel baseCoreViewModelLJIILJJIL = ktvRoomSingerController.LJIILJJIL();
        if (baseCoreViewModelLJIILJJIL != null && (curState = baseCoreViewModelLJIILJJIL.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null) {
            KtvContext.L1.getClass();
            C0PS0 c0ps0LIZLLL = C269950AbG.LIZLLL(C0PWP.LJIIIZ());
            if (c0ps0LIZLLL != null && (listFl1 = c0ps0LIZLLL.fl1()) != null && (musicPanel = (MusicPanel) KtvUtilsKt.LJJIJLIJ(0, listFl1)) != null && (music = musicPanel.getMusic()) != null && musicPanelLIZIZ.getMusic().LJIILIIL() == music.LJIILIIL()) {
                if (musicPanel.getMusic().LJJIJ(C307660Buz.LIZJ())) {
                    Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
                    C270280Abn.LIZ().LIZLLL(new CutMusicControlNode(musicPanelLIZIZ), null);
                    return;
                }
                return;
            }
            Lazy<KtvMusicControlManager> lazy2 = KtvMusicControlManager.LIZLLL;
            C270280Abn.LIZ().LIZLLL(new CutMusicControlNode(musicPanelLIZIZ), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PVD
    public final void LJFF(C0PV8 seiModel) {
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        String str;
        String strLJII;
        String strLJII2;
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        C0PV8 c0pv8 = this.LJI;
        if (c0pv8 == null || seiModel.LJJIIJ() != c0pv8.LJJIIJ()) {
            this.LJI = seiModel;
        }
        int iLJJIIJ = seiModel.LJJIIJ();
        if (iLJJIIJ != 0) {
            String str2 = "";
            if (iLJJIIJ != 1) {
                if (iLJJIIJ == 2) {
                    C269910AbC c269910AbCLJIL = seiModel.LJIL();
                    if (c269910AbCLJIL != null && (strLJII2 = c269910AbCLJIL.LJII()) != null) {
                        str2 = strLJII2;
                    }
                    if (!C0PVD.LJ(str2)) {
                        C0PVL c0pvl = C0PVL.LIZJ;
                        BaseCoreViewModel baseCoreViewModelLJIILJJIL = LJIILJJIL();
                        if (baseCoreViewModelLJIILJJIL != null) {
                            baseCoreViewModelLJIILJJIL.aQ(c0pvl, "KtvRoomSingerController");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            C269910AbC c269910AbCLJIL2 = seiModel.LJIL();
            if (c269910AbCLJIL2 != null && (strLJII = c269910AbCLJIL2.LJII()) != null) {
                str2 = strLJII;
            }
            if (!C0PVD.LJ(str2)) {
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 2) {
                    str = "cut";
                } else {
                    str = "break";
                }
                this.LJIILL = str;
                C0PVL c0pvl2 = C0PVL.LIZJ;
                BaseCoreViewModel baseCoreViewModelLJIILJJIL2 = LJIILJJIL();
                if (baseCoreViewModelLJIILJJIL2 == null) {
                    return;
                }
                baseCoreViewModelLJIILJJIL2.aQ(c0pvl2, "KtvRoomSingerController");
                return;
            }
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive watting state");
            sb.append(", invoke class :");
            sb.append(KtvRoomSingerController.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            KtvContext.L1.getClass();
            MusicPanel musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
            if (musicPanelLIZ == null || !C0PVD.LIZLLL(musicPanelLIZ.getMusic())) {
                return;
            }
            BaseCoreViewModel baseCoreViewModelLJIILJJIL3 = LJIILJJIL();
            if (baseCoreViewModelLJIILJJIL3 != null && (curState = baseCoreViewModelLJIILJJIL3.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null && music.LJIILIIL() == musicPanelLIZ.getMusic().LJIILIIL()) {
                return;
            }
            C0PRG.LJJJJJ(C0PRG.LIZIZ, musicPanelLIZ, "singer_comfirm");
            C0PVK c0pvk = new C0PVK(musicPanelLIZ);
            BaseCoreViewModel baseCoreViewModelLJIILJJIL4 = LJIILJJIL();
            if (baseCoreViewModelLJIILJJIL4 == null) {
                return;
            }
            baseCoreViewModelLJIILJJIL4.aQ(c0pvk, "KtvRoomSingerController");
            return;
        }
        C0PVL c0pvl3 = C0PVL.LIZJ;
        BaseCoreViewModel baseCoreViewModelLJIILJJIL5 = LJIILJJIL();
        if (baseCoreViewModelLJIILJJIL5 == null) {
            return;
        }
        baseCoreViewModelLJIILJJIL5.aQ(c0pvl3, "KtvRoomSingerController");
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(int r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController.LJIIZILJ(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(org.json.JSONObject r8) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController.LJIJJLI(org.json.JSONObject):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(X.AbstractC650250PVs r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1141
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController.LJIJI(X.0PVs):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0653  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(com.bytedance.android.livesdk.message.model.MusicPanel r57, boolean r58, boolean r59) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomSingerController.LJIJ(com.bytedance.android.livesdk.message.model.MusicPanel, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0BhM, X.0j1N] */
    public KtvRoomSingerController(C0PV5 dataEntity, CompositeDisposable cd, InterfaceC639450Ovs interfaceC639450Ovs, InterfaceC649050PRc interfaceC649050PRc, Function2<? super Integer, ? super Long, Unit> singerUpdateAction) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        Intrinsics.checkNotNullParameter(cd, "cd");
        Intrinsics.checkNotNullParameter(singerUpdateAction, "singerUpdateAction");
        this.LIZ = dataEntity;
        this.LIZIZ = interfaceC639450Ovs;
        this.LIZJ = interfaceC649050PRc;
        this.LIZLLL = singerUpdateAction;
        this.LJFF = true;
        this.LJII = -1;
        this.LJIIIZ = new MutableLiveData<>();
        this.LJIIJ = new MutableLiveData<>();
        this.LJIILL = LiveAudienceAvatarConfig.DEFAULT;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.LJIIZILJ = emptyDisposable;
        this.LJIJ = new CompositeDisposable();
        this.LJIJI = emptyDisposable;
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            jLongValue = KtvSettingHelper.LJIIL().LJIIIIZZ();
        } else {
            jLongValue = ((Number) C668970Q5s.LLLLLZIL.getValue(null, C668970Q5s.LIZ[203])).longValue() * 1000;
        }
        this.LJIJJ = jLongValue;
        KtvContext.L1.getClass();
        this.LJIJJLI = C0PWP.LJI().sl1().getValue();
        ReadOnlyProperty readOnlyProperty = C668970Q5s.E;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        this.LJJI = ((Number) readOnlyProperty.getValue(null, kPropertyArr[263])).longValue();
        this.LJJIFFI = C0PWP.LJI();
        this.LJJII = ((Boolean) C668970Q5s.B.getValue(null, kPropertyArr[260])).booleanValue();
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 478));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(182));
        ?? r2 = new C18567078w() { // from class: X.0BhM
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) {
                if (z) {
                    KtvContext.L1.getClass();
                    if (C0PWP.LJI().Fl1()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        KtvLoggerHelper.LJJII(linkedHashMap);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksonging_exit", linkedHashMap, IRoom.class, C274780Aj3.class);
                    }
                }
            }
        };
        this.LJJIIJZLJL = r2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvRoomSingerController init");
        sb.append(", invoke class :");
        sb.append(KtvRoomSingerController.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(r2);
        this.LJJIIZ = C0PWP.LJI().tl1().getValue();
        this.LJJIIZI = new JSONObject();
    }
}
