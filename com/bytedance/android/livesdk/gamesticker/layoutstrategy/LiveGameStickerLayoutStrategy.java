package com.bytedance.android.livesdk.gamesticker.layoutstrategy;

import X.C183O;
import X.C1HOS;
import X.C1HOV;
import X.C2361231HOk;
import X.C2361241HOl;
import X.C2361251HOm;
import X.C2361261HOn;
import X.C2361271HOo;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveGameStickerLayoutStrategy {
    public final long LIZ;
    public final LifecycleOwner LIZIZ;
    public final ILivePlayerClient LIZJ;
    public final DataCenter LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public C1HOS LJIIIZ;

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" live ");
        sb.append(str);
        ALogger.d("LayoutStrategyLive", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(boolean z) {
        C1HOS c1hos;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged isPortrait:");
        sb.append(z);
        LIZ(StringBuilderCache.release(sb));
        if (FoldScreenUtils.LJFF()) {
            C2361241HOl c2361241HOl = (C2361241HOl) this.LJI.getValue();
            c2361241HOl.LIZIZ("detach");
            c2361241HOl.LJ = null;
            C1HOV c1hov = C1HOV.LIZ;
            GameStickerScene gameStickerScene = GameStickerScene.ENTER;
            C183O c183oLJFF = c1hov.LJFF(gameStickerScene);
            if (c183oLJFF != null) {
                c183oLJFF.dl1(null);
                c183oLJFF.el1(null);
                c183oLJFF.g = null;
                c183oLJFF.li0(c2361241HOl.LIZIZ);
                c183oLJFF.B81(null);
            }
            IRenderView renderView = c2361241HOl.LIZJ.getRenderView();
            if (renderView != null) {
                renderView.LIZ(c2361241HOl.LJIIIIZZ);
            }
            DataCenter dataCenter = c2361241HOl.LIZLLL;
            if (dataCenter != null) {
                dataCenter.removeObserver("live_render_view_params", c2361241HOl.LJI);
            }
            c2361241HOl.LIZJ.multiRenderController().LIZLLL().LIZIZ.removeObserver(c2361241HOl.LJII);
            C2361261HOn c2361261HOn = (C2361261HOn) this.LJII.getValue();
            c2361261HOn.LIZJ("detach");
            c2361261HOn.LIZLLL = null;
            IRenderView renderView2 = c2361261HOn.LIZJ.getRenderView();
            if (renderView2 != null) {
                renderView2.LIZ(c2361261HOn.LJ);
                renderView2.LJI(c2361261HOn.LJFF);
            }
            C183O c183oLIZIZ = c2361261HOn.LIZIZ();
            if (c183oLIZIZ != null) {
                c183oLIZIZ.h = null;
                c183oLIZIZ.c = null;
                c183oLIZIZ.JZ0(null);
                c183oLIZIZ.li0(c2361261HOn.LIZIZ);
            }
            if (z) {
                C1HOS c1hos2 = this.LJIIIZ;
                if (c1hos2 != null) {
                    C2361241HOl c2361241HOl2 = (C2361241HOl) this.LJI.getValue();
                    c2361241HOl2.getClass();
                    c2361241HOl2.LIZIZ("attach");
                    c2361241HOl2.LJ = c1hos2;
                    IRenderView renderView3 = c2361241HOl2.LIZJ.getRenderView();
                    if (renderView3 != null) {
                        renderView3.LIZLLL(c2361241HOl2.LJIIIIZZ);
                    }
                    C183O c183oLJFF2 = c1hov.LJFF(gameStickerScene);
                    if (c183oLJFF2 != null) {
                        c183oLJFF2.g = new ALambdaS882S0100000_51(c2361241HOl2, 58);
                    }
                    C183O c183oLJFF3 = c1hov.LJFF(gameStickerScene);
                    if (c183oLJFF3 != null) {
                        c183oLJFF3.cl1(c2361241HOl2.LIZIZ);
                    }
                    C1HOS c1hos3 = c2361241HOl2.LJ;
                    if (c1hos3 != null) {
                        c1hos3.LJ(c2361241HOl2);
                    }
                    DataCenter dataCenter2 = c2361241HOl2.LIZLLL;
                    if (dataCenter2 != null) {
                        dataCenter2.observe("live_render_view_params", c2361241HOl2.LJI);
                    }
                    c2361241HOl2.LIZJ.multiRenderController().LIZLLL().LIZIZ.observe(c2361241HOl2.LIZIZ, c2361241HOl2.LJII);
                    return;
                }
                return;
            }
            if (FoldScreenUtils.LJ()) {
                C1HOS c1hos4 = this.LJIIIZ;
                if (c1hos4 == null) {
                    return;
                }
                C2361251HOm c2361251HOm = (C2361251HOm) this.LJIIIIZZ.getValue();
                c2361251HOm.getClass();
                c2361251HOm.LIZJ("attach");
                c2361251HOm.LIZLLL = c1hos4;
                IRenderView renderView4 = c2361251HOm.LIZJ.getRenderView();
                if (renderView4 != null) {
                    renderView4.LIZLLL(c2361251HOm.LJ);
                    renderView4.LIZJ(c2361251HOm.LJFF);
                }
                C183O c183oLIZIZ2 = c2361251HOm.LIZIZ();
                if (c183oLIZIZ2 != null) {
                    c183oLIZIZ2.g = new ALambdaS882S0100000_51(c2361251HOm, 56);
                }
                C183O c183oLIZIZ3 = c2361251HOm.LIZIZ();
                if (c183oLIZIZ3 != null) {
                    c183oLIZIZ3.cl1(c2361251HOm.LIZIZ);
                }
                C1HOS c1hos5 = c2361251HOm.LIZLLL;
                if (c1hos5 == null) {
                    return;
                }
                c1hos5.LJ(c2361251HOm);
                return;
            }
            if (FoldScreenUtils.LJ() || (c1hos = this.LJIIIZ) == null) {
                return;
            }
            C2361261HOn c2361261HOn2 = (C2361261HOn) this.LJII.getValue();
            c2361261HOn2.getClass();
            c2361261HOn2.LIZJ("attach");
            c2361261HOn2.LIZLLL = c1hos;
            IRenderView renderView5 = c2361261HOn2.LIZJ.getRenderView();
            if (renderView5 != null) {
                renderView5.LIZJ(c2361261HOn2.LJFF);
                renderView5.LIZLLL(c2361261HOn2.LJ);
            }
            C183O c183oLJFF4 = c1hov.LJFF(gameStickerScene);
            if (c183oLJFF4 != null) {
                c183oLJFF4.g = new ALambdaS882S0100000_51(c2361261HOn2, 57);
            }
            C183O c183oLJFF5 = c1hov.LJFF(gameStickerScene);
            if (c183oLJFF5 != null) {
                c183oLJFF5.cl1(c2361261HOn2.LIZIZ);
            }
            C1HOS c1hos6 = c2361261HOn2.LIZLLL;
            if (c1hos6 != null) {
                c1hos6.LJIIJ(0.0f, 0.0f, 1.0f, 1.0f);
            }
            C1HOS c1hos7 = c2361261HOn2.LIZLLL;
            if (c1hos7 == null) {
                return;
            }
            c1hos7.LJ(c2361261HOn2);
            return;
        }
        ((C2361231HOk) this.LJ.getValue()).LIZIZ();
        ((C2361271HOo) this.LJFF.getValue()).LIZIZ();
        if (z) {
            C1HOS c1hos8 = this.LJIIIZ;
            if (c1hos8 != null) {
                C2361231HOk c2361231HOk = (C2361231HOk) this.LJ.getValue();
                c2361231HOk.getClass();
                c2361231HOk.LIZJ("attach");
                c2361231HOk.LJ = c1hos8;
                c1hos8.LJIIJ(0.0f, 0.0f, 1.0f, 1.0f);
                C1HOS c1hos9 = c2361231HOk.LJ;
                if (c1hos9 != null) {
                    c1hos9.LJ(c2361231HOk);
                }
                DataCenter dataCenter3 = c2361231HOk.LIZLLL;
                VideoViewParams videoViewParams = null;
                if (dataCenter3 != null) {
                    videoViewParams = (VideoViewParams) dataCenter3.get("live_render_view_params", (String) null);
                }
                c2361231HOk.LIZLLL(videoViewParams);
                c2361231HOk.LIZJ.multiRenderController().LIZLLL().LIZIZ.observe(c2361231HOk.LIZIZ, c2361231HOk.LJII);
                DataCenter dataCenter4 = c2361231HOk.LIZLLL;
                if (dataCenter4 != null) {
                    dataCenter4.observe("live_render_view_params", c2361231HOk.LJI);
                    return;
                }
                return;
            }
            return;
        }
        C1HOS c1hos10 = this.LJIIIZ;
        if (c1hos10 == null) {
            return;
        }
        C2361271HOo c2361271HOo = (C2361271HOo) this.LJFF.getValue();
        c2361271HOo.getClass();
        c2361271HOo.LIZLLL("attach");
        c2361271HOo.LIZLLL = c1hos10;
        IRenderView renderView6 = c2361271HOo.LIZJ.getRenderView();
        if (renderView6 != null) {
            renderView6.LIZJ(c2361271HOo.LJFF);
            renderView6.LIZLLL(c2361271HOo.LJ);
        }
        C1HOS c1hos11 = c2361271HOo.LIZLLL;
        if (c1hos11 != null) {
            c1hos11.LJIIJ(0.0f, 0.0f, 1.0f, 1.0f);
        }
        C1HOS c1hos12 = c2361271HOo.LIZLLL;
        if (c1hos12 == null) {
            return;
        }
        c1hos12.LJ(c2361271HOo);
    }

    public LiveGameStickerLayoutStrategy(long j, LifecycleOwner owner, ILivePlayerClient player, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = j;
        this.LIZIZ = owner;
        this.LIZJ = player;
        this.LIZLLL = dataCenter;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 63));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 62));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 61));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 60));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 59));
    }
}
