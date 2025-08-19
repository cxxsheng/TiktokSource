package X;

import Y.AConsumerS102S0100000_15;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.model.api.PromptsResult;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.music.download.DownloadException;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.api.SoloKtvApi;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS22S0200100_5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652320PbX extends C652340PbZ {
    public Function3<? super MusicPanel, ? super String, ? super String, Unit> LJIIJJI;
    public Function3<? super MusicPanel, ? super Integer, ? super String, Unit> LJIIL;
    public PublishSubject<Boolean> LJIILIIL;
    public InterfaceC652420Pbh LJIILJJIL;
    public final C652330PbY LJIILL;

    public static void LJIIJ(MusicPanel musicPanel) {
        C268450AXg c268450AXgLJIIL = musicPanel.getMusic().LJIIL();
        if (c268450AXgLJIIL != null) {
            c268450AXgLJIIL.LIZ = C668970Q5s.LJJLIIIJ().getFakeMusicSoundUrl();
        }
        C268450AXg c268450AXgLJIIIZ = musicPanel.getMusic().LJIIIZ();
        if (c268450AXgLJIIIZ != null) {
            c268450AXgLJIIIZ.LIZ = C668970Q5s.LJJLIIIJ().getFakeMusicSoundUrl();
        }
    }

    @Override // X.C652340PbZ
    public final void LJFF(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LJIIJJI = this.LJIILJJIL;
        if (C668970Q5s.LJJLIIIJ().getEnableFakeMusicSound() && !TextUtils.isEmpty(C668970Q5s.LJJLIIIJ().getFakeMusicSoundUrl())) {
            LJIIJ(panel);
        }
        C653560PdX.LIZ.getClass();
        boolean zLIZIZ = C653560PdX.LIZIZ(panel, true);
        C652510Pbq c652510Pbq = C653580PdZ.G;
        C0PDC c0pdc = new C0PDC(DownloadResourceType.MAIN_RESOURCE, true);
        c652510Pbq.getClass();
        C652510Pbq.LIZJ(c0pdc);
        KtvMusicManager.LJ(ktvMusicManager, panel, this.LJIILL, false, new C271050Ad2(zLIZIZ, !zLIZIZ, 24), false, 20);
    }

    @Override // X.C652340PbZ
    public final void LJIIIIZZ(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (this.LJI == null) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectMultiKtvMusicPanel fail, context or room is null");
            sb.append(", invoke class :");
            sb.append(C652320PbX.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            LJI(panel);
            return;
        }
        String str = this.LJIIIIZZ;
        if (str != null && str.length() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addMusic, panel=");
            sb2.append(panel);
            String strRelease = StringBuilderCache.release(sb2);
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", invoke class :");
            sb3.append(C652320PbX.class.getSimpleName());
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
            CompositeDisposable compositeDisposable = this.LIZJ;
            SoloKtvApi soloKtvApi = (SoloKtvApi) LiveClient.get().getService(SoloKtvApi.class);
            long jLJIILIIL = panel.getMusic().LJIILIIL();
            int iLJJIIJZLJL = panel.getMusic().LJJIIJZLJL();
            C653580PdZ.G.getClass();
            Observable<C12M5<PromptsResult>> observableAddSong = soloKtvApi.addSong(jLJIILIIL, iLJJIIJZLJL, C652510Pbq.LIZ().f1963m);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            compositeDisposable.add(observableAddSong.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS22S0200100_5(jCurrentTimeMillis, panel, this, 7), 150), new AConsumerS102S0100000_15((Function1) new ALambdaS22S0200100_5(jCurrentTimeMillis, panel, this, 8), 150)));
            return;
        }
        String strLIZIZ3 = C269880Ab9.LIZIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("selectMultiKtvMusicPanel fail, songSourceis null");
        sb4.append(", invoke class :");
        sb4.append(C652320PbX.class.getSimpleName());
        ALogger.i(strLIZIZ3, StringBuilderCache.release(sb4));
        LJI(panel);
    }

    @Override // X.C652340PbZ
    public final void LJIIIZ(int i, MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        panel.setState(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0PbY] */
    public C652320PbX(final MusicPanel musicPanel, ModeType modeType) {
        super(musicPanel, modeType);
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        this.LJIILL = new InterfaceC271070Ad4() { // from class: X.0PbY
            @Override // X.InterfaceC271070Ad4
            public final void LIZJ(int i, MusicPanel panel) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                this.getClass();
                InterfaceC652420Pbh interfaceC652420Pbh = this.LJIILJJIL;
                if (interfaceC652420Pbh != null) {
                    interfaceC652420Pbh.LIZ(i, musicPanel);
                }
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZ(MusicPanel musicPanel2, int i, String errorMsg) {
                DownloadResourceType downloadResourceType;
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (musicPanel2 == null) {
                    return;
                }
                KtvMusicManager.LJIIJJI = null;
                C652520Pbr.LIZ.getClass();
                if (KtvMusicManager.LJIIJ.invoke(errorMsg).booleanValue()) {
                    PublishSubject<Boolean> publishSubject = this.LJIILIIL;
                    if (publishSubject != null) {
                        publishSubject.onError(new DownloadException(errorMsg, C1621630sBy.LJJIII(R.string.__res_0x7f119e93)));
                    }
                } else {
                    PublishSubject<Boolean> publishSubject2 = this.LJIILIIL;
                    if (publishSubject2 != null) {
                        publishSubject2.onError(new DownloadException(errorMsg, C1621630sBy.LJJIII(R.string.__res_0x7f119e27)));
                    }
                }
                this.LJI(musicPanel2);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddMusicControlNode");
                sb.append(" :");
                sb.append("music download failed");
                sb.append(", invoke class :");
                sb.append(C652330PbY.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
                C653580PdZ.G.getClass();
                C0PDC c0pdcLIZIZ = C652510Pbq.LIZIZ();
                if (c0pdcLIZIZ != null) {
                    downloadResourceType = c0pdcLIZIZ.LIZ;
                } else {
                    downloadResourceType = null;
                }
                if (downloadResourceType == DownloadResourceType.OTHER_RESOURCE) {
                    Function3<? super MusicPanel, ? super Integer, ? super String, Unit> function3 = this.LJIIL;
                    if (function3 != null) {
                        function3.invoke(musicPanel2, Integer.valueOf(i), errorMsg);
                    }
                    this.LJIIL = null;
                }
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZIZ(MusicPanel musicPanel2, String str, String str2) {
                DownloadResourceType downloadResourceType;
                String str3;
                DownloadResourceType downloadResourceType2;
                if (musicPanel2 == null) {
                    return;
                }
                KtvMusicManager.LJIIJJI = null;
                C652520Pbr.LIZ.getClass();
                C652320PbX c652320PbX = this;
                c652320PbX.getClass();
                c652320PbX.LJIIIIZZ(musicPanel2);
                C653580PdZ.G.getClass();
                C0PDC c0pdcLIZIZ = C652510Pbq.LIZIZ();
                if (c0pdcLIZIZ != null) {
                    downloadResourceType = c0pdcLIZIZ.LIZ;
                } else {
                    downloadResourceType = null;
                }
                if (downloadResourceType == DownloadResourceType.MAIN_RESOURCE) {
                    str3 = "mainResource";
                } else {
                    str3 = "otherResource";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadResourceType == ");
                sb.append(str3);
                sb.append(" ;; musicDuration == ");
                sb.append(System.currentTimeMillis() - KtvMusicManager.LIZJ);
                ALogger.i("solo_ktv_download_opt_tag", StringBuilderCache.release(sb));
                PublishSubject<Boolean> publishSubject = this.LJIILIIL;
                if (publishSubject != null) {
                    publishSubject.onNext(Boolean.TRUE);
                }
                C0PDC c0pdcLIZIZ2 = C652510Pbq.LIZIZ();
                if (c0pdcLIZIZ2 != null) {
                    downloadResourceType2 = c0pdcLIZIZ2.LIZ;
                } else {
                    downloadResourceType2 = null;
                }
                if (downloadResourceType2 == DownloadResourceType.OTHER_RESOURCE) {
                    Function3<? super MusicPanel, ? super String, ? super String, Unit> function3 = this.LJIIJJI;
                    if (function3 != null) {
                        function3.invoke(musicPanel2, str, str2);
                    }
                    this.LJIIJJI = null;
                }
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AddMusicControlNode");
                sb2.append(" :");
                sb2.append("music download Success");
                sb2.append(", invoke class :");
                sb2.append(C652330PbY.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            }
        };
    }
}
