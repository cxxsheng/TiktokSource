package X;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nFM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431530nFM implements InterfaceC1424630n4E {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0nFP] */
    @Override // X.InterfaceC1424630n4E
    public final void LIZ(final C1425210n5A chain) {
        InterfaceC1616790s4A<Sticker> interfaceC1616790s4ADl1;
        Intrinsics.checkNotNullParameter(chain, "chain");
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1432340nGf liveComposerPresenter = C1435400nLb.LIZ(chain.LIZIZ).LIZIZ().getLiveComposerPresenter();
        InterfaceC1432230nGU interfaceC1432230nGULJIIJ = C1435400nLb.LIZ(chain.LIZIZ).LIZIZ().LJIIJ();
        final LiveEffectAigcTaskManager liveEffectAigcTaskManagerLIZJ = C1435400nLb.LIZ(chain.LIZIZ).LIZIZ().LIZJ();
        Intrinsics.checkNotNullExpressionValue(liveEffectAigcTaskManagerLIZJ, "getLiveEffectAigcTaskManager(...)");
        final StickerDialogUIViewModel stickerDialogUIViewModel = (StickerDialogUIViewModel) C1431410nFA.LIZ(chain.LIZJ, StickerDialogUIViewModel.class);
        final Sticker sticker = chain.LJ;
        if (liveComposerPresenter.H4(sticker)) {
            if (sticker.isAigcSticker()) {
                if (liveEffectAigcTaskManagerLIZJ.LJIIJ) {
                    LIZJ(chain, true);
                    return;
                } else {
                    liveEffectAigcTaskManagerLIZJ.LJIIJJI(new InterfaceC1418710mug() { // from class: X.0nFN
                        @Override // X.InterfaceC1418710mug
                        public final void onFail() {
                            C1431530nFM c1431530nFM = this.LIZ;
                            C1425210n5A c1425210n5A = chain;
                            c1431530nFM.getClass();
                            C1431530nFM.LIZIZ(c1425210n5A, "aigc特效初始化失败");
                        }

                        @Override // X.InterfaceC1418710mug
                        public final void onSuccess() {
                            C1431530nFM c1431530nFM = this.LIZ;
                            C1425210n5A c1425210n5A = chain;
                            c1431530nFM.getClass();
                            C1431530nFM.LIZJ(c1425210n5A, true);
                        }
                    });
                    return;
                }
            }
            LIZJ(chain, true);
            return;
        }
        sticker.setDownloading(true);
        if (stickerDialogUIViewModel != null && (interfaceC1616790s4ADl1 = stickerDialogUIViewModel.dl1()) != null) {
            interfaceC1616790s4ADl1.LIZ(sticker);
        }
        interfaceC1432230nGULJIIJ.LJFF(new C1431580nFR() { // from class: X.0nFP
            @Override // X.InterfaceC1436390nNC
            public final void LIZJ() {
                sticker.setDownloading(false);
                sticker.setDownloaded(false);
                C1431530nFM c1431530nFM = this;
                C1425210n5A c1425210n5A = chain;
                c1431530nFM.getClass();
                C1431530nFM.LIZIZ(c1425210n5A, "下载失败");
            }

            @Override // X.InterfaceC1436390nNC
            public final void LIZLLL(final Sticker sticker2) {
                InterfaceC1616790s4A<Sticker> interfaceC1616790s4ACl1;
                InterfaceC1616790s4A<Sticker> interfaceC1616790s4ACl12;
                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                sticker2.setDownloading(false);
                sticker2.setDownloaded(true);
                if (sticker.isAigcSticker()) {
                    LiveEffectAigcTaskManager liveEffectAigcTaskManager = liveEffectAigcTaskManagerLIZJ;
                    if (liveEffectAigcTaskManager.LJIIJ) {
                        C1425210n5A c1425210n5A = chain;
                        c1425210n5A.getClass();
                        c1425210n5A.LJ = sticker2;
                        StickerDialogUIViewModel stickerDialogUIViewModel2 = stickerDialogUIViewModel;
                        if (stickerDialogUIViewModel2 != null && (interfaceC1616790s4ACl12 = stickerDialogUIViewModel2.cl1()) != null) {
                            interfaceC1616790s4ACl12.LIZ(sticker2);
                        }
                        C1431530nFM c1431530nFM = this;
                        C1425210n5A c1425210n5A2 = chain;
                        c1431530nFM.getClass();
                        C1431530nFM.LIZJ(c1425210n5A2, false);
                        return;
                    }
                    final C1425210n5A c1425210n5A3 = chain;
                    final StickerDialogUIViewModel stickerDialogUIViewModel3 = stickerDialogUIViewModel;
                    final C1431530nFM c1431530nFM2 = this;
                    liveEffectAigcTaskManager.LJIIJJI(new InterfaceC1418710mug() { // from class: X.0nFO
                        @Override // X.InterfaceC1418710mug
                        public final void onFail() {
                            C1431530nFM c1431530nFM3 = c1431530nFM2;
                            C1425210n5A c1425210n5A4 = c1425210n5A3;
                            c1431530nFM3.getClass();
                            C1431530nFM.LIZIZ(c1425210n5A4, "aigc特效初始化失败");
                        }

                        @Override // X.InterfaceC1418710mug
                        public final void onSuccess() {
                            InterfaceC1616790s4A<Sticker> interfaceC1616790s4ACl13;
                            C1425210n5A c1425210n5A4 = c1425210n5A3;
                            Sticker sticker3 = sticker2;
                            c1425210n5A4.getClass();
                            Intrinsics.checkNotNullParameter(sticker3, "<set-?>");
                            c1425210n5A4.LJ = sticker3;
                            StickerDialogUIViewModel stickerDialogUIViewModel4 = stickerDialogUIViewModel3;
                            if (stickerDialogUIViewModel4 != null && (interfaceC1616790s4ACl13 = stickerDialogUIViewModel4.cl1()) != null) {
                                interfaceC1616790s4ACl13.LIZ(sticker2);
                            }
                            C1431530nFM c1431530nFM3 = c1431530nFM2;
                            C1425210n5A c1425210n5A5 = c1425210n5A3;
                            c1431530nFM3.getClass();
                            C1431530nFM.LIZJ(c1425210n5A5, false);
                        }
                    });
                    return;
                }
                C1425210n5A c1425210n5A4 = chain;
                c1425210n5A4.getClass();
                c1425210n5A4.LJ = sticker2;
                StickerDialogUIViewModel stickerDialogUIViewModel4 = stickerDialogUIViewModel;
                if (stickerDialogUIViewModel4 != null && (interfaceC1616790s4ACl1 = stickerDialogUIViewModel4.cl1()) != null) {
                    interfaceC1616790s4ACl1.LIZ(sticker2);
                }
                C1431530nFM c1431530nFM3 = this;
                C1425210n5A c1425210n5A5 = chain;
                c1431530nFM3.getClass();
                C1431530nFM.LIZJ(c1425210n5A5, false);
            }
        }, sticker, chain.LIZLLL);
    }

    public static void LIZJ(C1425210n5A c1425210n5A, boolean z) {
        C1431610nFU c1431610nFU = c1425210n5A.LJII;
        c1431610nFU.LJ = z;
        c1431610nFU.LIZIZ = c1425210n5A.LJ;
        c1431610nFU.LJI = System.currentTimeMillis();
        c1425210n5A.LIZ();
    }

    public static void LIZIZ(C1425210n5A c1425210n5A, String reason) {
        List<String> list = LiveEffectContext.LJII;
        ((InterfaceC1431570nFQ) C1435400nLb.LIZ(c1425210n5A.LIZIZ).LJI.getValue()).LIZ(c1425210n5A.LJII, c1425210n5A.LIZJ.getPage());
        Intrinsics.checkNotNullParameter(reason, "reason");
        c1425210n5A.LJIIIIZZ = false;
    }
}
