package X;

import Y.AObjectS46S0000000_43;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028617Ar {
    public final C21029017Av LIZ;
    public final InterfaceC21036817Dv LIZIZ;
    public final Lazy LIZJ;
    public IRenderView LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public final AbsLivePlayerView LIZLLL() {
        ViewParent parent;
        IRenderView iRenderView = this.LIZLLL;
        if (iRenderView != null) {
            parent = iRenderView.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof AbsLivePlayerView)) {
            return null;
        }
        return (AbsLivePlayerView) parent;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r8 = this;
            java.lang.String r1 = "MultiAnchorFeedView"
            java.lang.String r0 = "reset"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            boolean r0 = r8.LJFF
            if (r0 != 0) goto Lc
            return
        Lc:
            com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView r6 = r8.LIZLLL()
            r1 = 0
            if (r6 == 0) goto Lc5
            android.view.ViewParent r2 = r6.getParent()
        L17:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 == 0) goto Lc2
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto Lc2
            android.view.ViewGroup$LayoutParams r7 = r2.getLayoutParams()
        L23:
            boolean r0 = r7 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto Lbf
            android.widget.FrameLayout$LayoutParams r7 = (android.widget.FrameLayout.LayoutParams) r7
        L29:
            r3 = 0
            r4 = 17
            if (r7 == 0) goto Lbc
            r7.gravity = r4
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            if (r0 == 0) goto L77
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJIIL()
            if (r0 == 0) goto L77
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r6.getClient()
            if (r0 == 0) goto L48
            kotlin.Pair r2 = r0.getVideoSize()
            if (r2 != 0) goto L55
        L48:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.<init>(r1, r0)
        L55:
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r5 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            if (r2 == 0) goto L77
            int r0 = X.C1539540q3Z.LJFF()
            float r1 = (float) r0
            float r0 = (float) r5
            float r1 = r1 * r0
            float r0 = (float) r2
            float r1 = r1 / r0
            int r0 = (int) r1
            r7.width = r0
        L77:
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L86
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L86
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r7)
        L86:
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
        L8a:
            boolean r0 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L97
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            if (r1 == 0) goto L97
            r1.gravity = r4
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r1)
        L97:
            com.bytedance.android.livesdkapi.view.IRenderView r1 = r8.LIZLLL
            if (r1 == 0) goto L9f
            r0 = 2
            r1.setScaleType(r0)
        L9f:
            com.bytedance.android.livesdkapi.view.IRenderView r2 = r8.LIZLLL
            if (r2 == 0) goto Lae
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            r1.gravity = r4
            r2.setLayoutParams(r1)
        Lae:
            kotlin.Lazy r0 = r8.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.17DQ r0 = (X.C17DQ) r0
            r0.LIZIZ()
            r8.LJFF = r3
            return
        Lbc:
            if (r6 == 0) goto L8a
            goto L86
        Lbf:
            r7 = r1
            goto L29
        Lc2:
            r7 = r1
            goto L23
        Lc5:
            r2 = r1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028617Ar.LIZIZ():void");
    }

    public final void LIZ() {
        AbsLivePlayerView absLivePlayerViewLIZLLL;
        View view;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParamsLIZJ;
        ViewGroup.LayoutParams layoutParamsLIZJ2;
        if (!this.LJ || (absLivePlayerViewLIZLLL = LIZLLL()) == null) {
            return;
        }
        C21030217Bh c21030217Bh = this.LIZ.LJFF;
        if (c21030217Bh != null) {
            AbsLivePlayerView absLivePlayerViewLIZLLL2 = LIZLLL();
            View view2 = null;
            if (absLivePlayerViewLIZLLL2 != null) {
                Object parent = absLivePlayerViewLIZLLL2.getParent();
                if (parent instanceof ViewGroup) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                IRenderView renderView = absLivePlayerViewLIZLLL2.getRenderView();
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                ViewGroup.LayoutParams layoutParams2 = absLivePlayerViewLIZLLL2.getLayoutParams();
                ViewGroup.LayoutParams layoutParams3 = renderView.getLayoutParams();
                if (Intrinsics.areEqual(layoutParams, layoutParams2) || Intrinsics.areEqual(layoutParams, layoutParams3) || Intrinsics.areEqual(layoutParams2, layoutParams3)) {
                    ViewGroup.LayoutParams layoutParamsLIZJ3 = LIZJ(view, null);
                    if (layoutParamsLIZJ3 != null && (layoutParamsLIZJ = LIZJ(absLivePlayerViewLIZLLL2, null)) != null && (layoutParamsLIZJ2 = LIZJ(null, absLivePlayerViewLIZLLL2)) != null) {
                        if (view != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParamsLIZJ3);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(absLivePlayerViewLIZLLL2, layoutParamsLIZJ);
                        renderView.setLayoutParams(layoutParamsLIZJ2);
                    }
                }
                this.LIZ.getClass();
                Object parent2 = absLivePlayerViewLIZLLL.getParent();
                if (parent2 instanceof ViewGroup) {
                    view2 = (View) parent2;
                }
                C21029017Av.LIZLLL(view2);
                C21029017Av.LIZLLL(absLivePlayerViewLIZLLL);
                C21029017Av c21029017Av = this.LIZ;
                IRenderView renderView2 = absLivePlayerViewLIZLLL.getRenderView();
                c21029017Av.getClass();
                Intrinsics.checkNotNullParameter(renderView2, "renderView");
                renderView2.setScaleType(4);
                renderView2.setStrictMeasureData(new C0ZR4(c21030217Bh.LIZ, c21030217Bh.LIZIZ));
                if (renderView2.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(c21030217Bh.LIZ, c21030217Bh.LIZIZ);
                    layoutParams4.gravity = C17B5.LIZ(c21030217Bh.LJ);
                    layoutParams4.topMargin = c21030217Bh.LIZJ;
                    layoutParams4.leftMargin = c21030217Bh.LIZLLL;
                    if (!C21029017Av.LIZJ(renderView2.getLayoutParams(), layoutParams4)) {
                        renderView2.setLayoutParams(layoutParams4);
                    }
                }
                if (!this.LJFF) {
                    ((C17DQ) this.LIZJ.getValue()).LIZ();
                    this.LJFF = true;
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare env failed, player = ");
            sb.append(absLivePlayerViewLIZLLL);
            sb.append(", player parent = ");
            sb.append(absLivePlayerViewLIZLLL.getParent());
            sb.append(", render = ");
            sb.append(absLivePlayerViewLIZLLL.getRenderView());
            ALogger.i("MultiAnchorFeedView", StringBuilderCache.release(sb));
            return;
        }
        LIZIZ();
    }

    public C21028617Ar(C21029017Av feedMultiLayout, InterfaceC21036817Dv interfaceC21036817Dv) {
        Intrinsics.checkNotNullParameter(feedMultiLayout, "feedMultiLayout");
        this.LIZ = feedMultiLayout;
        this.LIZIZ = interfaceC21036817Dv;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(169));
    }

    public static ViewGroup.LayoutParams LIZJ(View view, AbsLivePlayerView absLivePlayerView) {
        ViewParent parent = absLivePlayerView;
        if (absLivePlayerView == null) {
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
        }
        if (parent instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        if (!(parent instanceof RelativeLayout)) {
            return null;
        }
        return new RelativeLayout.LayoutParams(-1, -1);
    }
}
