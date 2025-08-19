package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028517Aq {
    public final C17C3 LIZ;
    public final C21029417Az LIZIZ;
    public final C17B3 LIZJ;
    public IRenderView LIZLLL;
    public RevSeiFrame LJ;
    public boolean LJFF;
    public boolean LJI;
    public C17E6 LJII;

    public final AbsLivePlayerView LIZJ() {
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
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r8 = this;
            java.lang.String r1 = "RevPkFullFeedView"
            java.lang.String r0 = "reset"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
            boolean r0 = r8.LJI
            if (r0 != 0) goto Lc
            return
        Lc:
            com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView r6 = r8.LIZJ()
            r1 = 0
            if (r6 == 0) goto Lc1
            android.view.ViewParent r2 = r6.getParent()
        L17:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 == 0) goto Lbe
            android.view.View r2 = (android.view.View) r2
            if (r2 == 0) goto Lbe
            android.view.ViewGroup$LayoutParams r7 = r2.getLayoutParams()
        L23:
            boolean r0 = r7 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto Lbb
            android.widget.FrameLayout$LayoutParams r7 = (android.widget.FrameLayout.LayoutParams) r7
        L29:
            r3 = 0
            r4 = 17
            if (r7 == 0) goto Lb8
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
            X.17E6 r0 = r8.LJII
            if (r0 == 0) goto Lb5
            r0.onPkToNormal()
        Lb5:
            r8.LJI = r3
            return
        Lb8:
            if (r6 == 0) goto L8a
            goto L86
        Lbb:
            r7 = r1
            goto L29
        Lbe:
            r7 = r1
            goto L23
        Lc1:
            r2 = r1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028517Aq.LIZ():void");
    }

    public final void LIZLLL() {
        C17DR c17dr;
        String str;
        View view;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParamsLIZIZ;
        ViewGroup.LayoutParams layoutParamsLIZIZ2;
        ViewParent parent;
        if (!this.LJFF || (c17dr = this.LIZIZ.LJIIJ) == null) {
            return;
        }
        AbsLivePlayerView absLivePlayerViewLIZJ = LIZJ();
        View view2 = null;
        if (absLivePlayerViewLIZJ == null) {
            if (c17dr instanceof C17DO) {
                IRenderView iRenderView = this.LIZLLL;
                if (iRenderView != null) {
                    parent = iRenderView.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof AbsLivePlayerView) {
                    return;
                }
            } else {
                return;
            }
        }
        C21029417Az c21029417Az = this.LIZIZ;
        Matrix matrix = c21029417Az.LJIIIIZZ;
        RectF rectF = c21029417Az.LJI;
        RectF rectF2 = c21029417Az.LJII;
        if (matrix != null && rectF != null && rectF2 != null) {
            if (absLivePlayerViewLIZJ != null && !(c17dr instanceof C17DO)) {
                AbsLivePlayerView absLivePlayerViewLIZJ2 = LIZJ();
                if (absLivePlayerViewLIZJ2 != null) {
                    Object parent2 = absLivePlayerViewLIZJ2.getParent();
                    if (parent2 instanceof ViewGroup) {
                        view = (View) parent2;
                    } else {
                        view = null;
                    }
                    IRenderView renderView = absLivePlayerViewLIZJ2.getRenderView();
                    if (view != null) {
                        layoutParams = view.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = absLivePlayerViewLIZJ2.getLayoutParams();
                    ViewGroup.LayoutParams layoutParams3 = renderView.getLayoutParams();
                    if (Intrinsics.areEqual(layoutParams, layoutParams2) || Intrinsics.areEqual(layoutParams, layoutParams3) || Intrinsics.areEqual(layoutParams2, layoutParams3)) {
                        ViewGroup.LayoutParams layoutParamsLIZIZ3 = LIZIZ(view, null);
                        if (layoutParamsLIZIZ3 != null && (layoutParamsLIZIZ = LIZIZ(absLivePlayerViewLIZJ2, null)) != null && (layoutParamsLIZIZ2 = LIZIZ(null, absLivePlayerViewLIZJ2)) != null) {
                            if (view != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParamsLIZIZ3);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(absLivePlayerViewLIZJ2, layoutParamsLIZIZ);
                            renderView.setLayoutParams(layoutParamsLIZIZ2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepare env failed, player = ");
                        sb.append(absLivePlayerViewLIZJ);
                        sb.append(", player parent = ");
                        sb.append(absLivePlayerViewLIZJ.getParent());
                        sb.append(", render = ");
                        sb.append(absLivePlayerViewLIZJ.getRenderView());
                        ALogger.i("RevPkFullFeedView", StringBuilderCache.release(sb));
                    }
                    this.LIZIZ.getClass();
                    Object parent3 = absLivePlayerViewLIZJ.getParent();
                    if (parent3 instanceof ViewGroup) {
                        view2 = (View) parent3;
                    }
                    C21029417Az.LIZIZ(view2);
                    C21029417Az.LIZIZ(absLivePlayerViewLIZJ);
                    C21029417Az c21029417Az2 = this.LIZIZ;
                    IRenderView renderView2 = absLivePlayerViewLIZJ.getRenderView();
                    c21029417Az2.getClass();
                    Intrinsics.checkNotNullParameter(renderView2, "renderView");
                    int iWidth = (int) rectF2.width();
                    int iHeight = (int) rectF2.height();
                    int i = (int) rectF2.top;
                    int i2 = (int) rectF2.left;
                    renderView2.setScaleType(4);
                    renderView2.setStrictMeasureData(new C0ZR4(iWidth, iHeight));
                    if (renderView2.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iWidth, iHeight);
                        layoutParams4.gravity = 51;
                        layoutParams4.topMargin = i;
                        layoutParams4.leftMargin = i2;
                        if (!C21029417Az.LIZ(renderView2.getLayoutParams(), layoutParams4)) {
                            renderView2.setLayoutParams(layoutParams4);
                        }
                    }
                    this.LJI = true;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prepare env failed, player = ");
                    sb2.append(absLivePlayerViewLIZJ);
                    sb2.append(", player parent = ");
                    sb2.append(absLivePlayerViewLIZJ.getParent());
                    sb2.append(", render = ");
                    sb2.append(absLivePlayerViewLIZJ.getRenderView());
                    ALogger.i("RevPkFullFeedView", StringBuilderCache.release(sb2));
                }
            }
            RevSeiFrame revSeiFrame = this.LJ;
            MutableLiveData<C20977716wG> mutableLiveData = this.LIZ.LIZLLL;
            if (revSeiFrame == null || (str = revSeiFrame.LIZ) == null) {
                str = "";
            }
            mutableLiveData.setValue(new C20977716wG(matrix, rectF, str, C212676184p.LJ.LIZIZ));
            this.LIZJ.LIZ(c17dr);
            return;
        }
        LIZ();
        this.LIZ.LIZLLL.setValue(null);
        this.LIZJ.LIZ(null);
    }

    public static ViewGroup.LayoutParams LIZIZ(View view, AbsLivePlayerView absLivePlayerView) {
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

    public C21028517Aq(C17C3 scope, C21029417Az pkFeedLayout, boolean z) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(pkFeedLayout, "pkFeedLayout");
        this.LIZ = scope;
        this.LIZIZ = pkFeedLayout;
        this.LIZJ = new C17B3(scope, z);
    }
}
