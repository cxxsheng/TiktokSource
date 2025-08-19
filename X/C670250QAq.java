package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0QAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670250QAq {
    public static int LIZ = -1;
    public static int LIZIZ;

    public static final boolean LJI() {
        boolean z;
        if (C666900Pz3.LIZ(LIZIZ)) {
            if (LIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            if (C1503405np.LIZIZ && z) {
                return true;
            }
            return false;
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ()) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(int i) {
        return C666900Pz3.LIZ(i);
    }

    public static final boolean LJFF(int i) {
        if ((!LJ(i) || !((Boolean) C0Q6W.G1.getValue(null, C0Q6W.LIZ[368])).booleanValue()) && i != 0) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(InterfaceC669630Q8g interfaceC669630Q8g) {
        Integer width;
        Integer height;
        ViewGroup.LayoutParams layoutParams;
        int iIntValue;
        int iIntValue2 = 0;
        if (interfaceC669630Q8g != null && (width = interfaceC669630Q8g.getWidth()) != null && width.intValue() > 0 && interfaceC669630Q8g != null && (height = interfaceC669630Q8g.getHeight()) != null && height.intValue() > 0 && interfaceC669630Q8g != null && (layoutParams = interfaceC669630Q8g.getLayoutParams()) != null) {
            Integer width2 = interfaceC669630Q8g.getWidth();
            if (width2 != null) {
                iIntValue = width2.intValue();
            } else {
                iIntValue = 0;
            }
            layoutParams.width = iIntValue;
            Integer height2 = interfaceC669630Q8g.getHeight();
            if (height2 != null) {
                iIntValue2 = height2.intValue();
            }
            layoutParams.height = iIntValue2;
            interfaceC669630Q8g.setLayoutParams(layoutParams);
        }
    }

    public static final int LIZLLL(Activity activity) {
        if (!FoldScreenUtils.LJ() && !PadConfigUtils.LIZJ()) {
            if (activity == null) {
                return C1621630sBy.LJIILLIIL();
            }
            boolean zIsNavBarVisible = ScreenUtils.isNavBarVisible(activity);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isNavBarVisible == ");
            sb.append(zIsNavBarVisible);
            sb.append(" ;; realScreenHeightV1 == ");
            sb.append(C1621630sBy.LJIILLIIL());
            sb.append(" ;;  realScreenHeightV2== ");
            sb.append(C1621630sBy.LJIIZILJ(activity) - C1621630sBy.LJJII());
            sb.append(" ;;  navBarHeight == ");
            sb.append(C1621630sBy.LJIIL());
            ALogger.w("FeedViewUtil", StringBuilderCache.release(sb));
            if (zIsNavBarVisible) {
                return C1621630sBy.LJIILLIIL();
            }
            return C1621630sBy.LJIIZILJ(activity) - C1621630sBy.LJJII();
        }
        return C1621630sBy.LJIL();
    }

    public static final ConstraintLayout.LayoutParams LIZJ(int i, int i2) {
        new ConstraintLayout.LayoutParams(-1, -2);
        if (C0Q6W.LJLJJI().LJIIIIZZ() && !FoldScreenUtils.LJFF() && !PadConfigUtils.LIZ()) {
            switch (i) {
                case 9:
                case 11:
                case 13:
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
                    layoutParams.leftToLeft = 0;
                    layoutParams.rightToRight = 0;
                    layoutParams.topToTop = 0;
                    layoutParams.constrainedWidth = true;
                    return layoutParams;
                case 10:
                    ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, -2);
                    layoutParams2.topToTop = 0;
                    layoutParams2.leftToLeft = 0;
                    layoutParams2.rightToLeft = i2;
                    layoutParams2.constrainedWidth = true;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = C1621630sBy.LIZJ(4.0f);
                    return layoutParams2;
                case 12:
                default:
                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, -2);
                    layoutParams3.leftToLeft = 0;
                    layoutParams3.rightToRight = 0;
                    layoutParams3.topToTop = 0;
                    layoutParams3.constrainedWidth = true;
                    return layoutParams3;
            }
        }
        switch (i) {
            case 9:
                ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-1, -2);
                layoutParams4.startToStart = 0;
                layoutParams4.leftToLeft = 0;
                layoutParams4.rightToRight = 0;
                layoutParams4.topToTop = i2;
                return layoutParams4;
            case 10:
                ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(0, -2);
                layoutParams5.topToTop = i2;
                layoutParams5.leftToLeft = 0;
                layoutParams5.rightToLeft = i2;
                layoutParams5.constrainedWidth = true;
                return layoutParams5;
            case 11:
                ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(-1, -2);
                layoutParams6.startToStart = 0;
                layoutParams6.leftToLeft = 0;
                layoutParams6.rightToRight = 0;
                layoutParams6.topToTop = i2;
                return layoutParams6;
            case 12:
            default:
                ConstraintLayout.LayoutParams layoutParams7 = new ConstraintLayout.LayoutParams(-1, -2);
                layoutParams7.leftToLeft = 0;
                layoutParams7.rightToRight = 0;
                layoutParams7.topToTop = 0;
                layoutParams7.constrainedWidth = true;
                return layoutParams7;
            case 13:
                ConstraintLayout.LayoutParams layoutParams8 = new ConstraintLayout.LayoutParams(-1, -2);
                layoutParams8.startToStart = 0;
                layoutParams8.leftToLeft = 0;
                layoutParams8.topToBottom = i2;
                return layoutParams8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093 A[PHI: r0
      0x0093: PHI (r0v2 long) = (r0v1 long), (r0v13 long) binds: [B:35:0x0090, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(X.InterfaceC669630Q8g r11, android.content.Context r12, com.bytedance.android.livesdkapi.depend.model.live.IRoom r13) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r11 == 0) goto L89
            android.view.ViewGroup$LayoutParams r3 = r11.getLayoutParams()
            if (r3 == 0) goto L89
            if (r13 == 0) goto L8e
            com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra r0 = r13.getStreamUrlExtraSafely()
            if (r0 == 0) goto L8e
            long r0 = r0.getWidthFlex()
        L19:
            com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra r2 = r13.getStreamUrlExtraSafely()
            if (r2 == 0) goto L93
            long r4 = r2.getHeightFlex()
        L23:
            int r10 = X.C1621630sBy.LJJIFFI()
            int r9 = X.C1621630sBy.LJJ()
            boolean r2 = com.bytedance.android.live.core.utils.screen.FoldScreenUtils.LJ()
            if (r2 != 0) goto L37
            boolean r2 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r2 == 0) goto L4e
        L37:
            boolean r2 = X.C1503405np.LIZIZ
            if (r2 == 0) goto L4e
            boolean r2 = X.C1503405np.LIZJ
            if (r2 == 0) goto L4e
            boolean r2 = X.C1503405np.LIZJ()
            if (r2 != 0) goto L4e
            int r9 = X.C1621630sBy.LJJ()
            int r2 = X.C1621630sBy.LJJII()
            int r9 = r9 - r2
        L4e:
            float r8 = (float) r10
            r7 = 1065353216(0x3f800000, float:1.0)
            float r8 = r8 * r7
            float r6 = (float) r0
            float r0 = r6 * r7
            float r8 = r8 / r0
            float r2 = (float) r4
            float r8 = r8 * r2
            float r1 = (float) r9
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 <= 0) goto L8c
            float r1 = r1 * r7
            float r2 = r2 * r7
            float r1 = r1 / r2
            float r6 = r6 * r1
            int r10 = (int) r6
        L62:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r3.width = r0
            boolean r0 = r12 instanceof android.app.Activity
            if (r0 == 0) goto L8a
            android.app.Activity r12 = (android.app.Activity) r12
        L80:
            int r0 = LIZLLL(r12)
            r3.height = r0
            r11.setLayoutParams(r3)
        L89:
            return
        L8a:
            r12 = 0
            goto L80
        L8c:
            int r9 = (int) r8
            goto L62
        L8e:
            r0 = 360(0x168, double:1.78E-321)
            if (r13 == 0) goto L93
            goto L19
        L93:
            r4 = 640(0x280, double:3.16E-321)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670250QAq.LIZ(X.0Q8g, android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJII(com.bytedance.android.livesdkapi.view.IRenderView r5, X.InterfaceC669630Q8g r6, int r7) {
        /*
            if (r5 == 0) goto L6
            r0 = 2
            r5.setScaleType(r0)
        L6:
            r4 = 0
            if (r5 == 0) goto L86
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
        Ld:
            boolean r0 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L84
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
        L13:
            r3 = -1
            r2 = 0
            if (r1 == 0) goto L80
            r0 = 17
            r1.gravity = r0
            r1.leftMargin = r2
            r1.rightMargin = r2
            r1.bottomMargin = r2
            r1.topMargin = r2
            r1.width = r3
            r1.height = r3
            r5.setLayoutParams(r1)
        L2a:
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
        L2e:
            boolean r0 = r1 instanceof android.widget.RelativeLayout.LayoutParams
            if (r0 == 0) goto L55
            android.widget.RelativeLayout$LayoutParams r1 = (android.widget.RelativeLayout.LayoutParams) r1
            if (r1 == 0) goto L55
            r0 = 13
            r1.addRule(r0)
            r1.leftMargin = r2
            r1.rightMargin = r2
            r1.bottomMargin = r2
            r1.topMargin = r2
            r1.width = r3
            r1.height = r3
            r5.setLayoutParams(r1)
            boolean r0 = r5 instanceof android.view.View
            if (r0 == 0) goto L55
            android.view.View r5 = (android.view.View) r5
            if (r5 == 0) goto L55
            r5.requestLayout()
        L55:
            if (r6 == 0) goto L7f
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
            boolean r0 = r1 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L6f
            r4 = r1
            android.widget.FrameLayout$LayoutParams r4 = (android.widget.FrameLayout.LayoutParams) r4
            if (r4 == 0) goto L6f
            r0 = 1
            r4.gravity = r0
            r4.leftMargin = r2
            r4.topMargin = r2
            r4.rightMargin = r2
            r4.bottomMargin = r2
        L6f:
            if (r7 != 0) goto L77
            if (r4 == 0) goto L77
            r4.width = r3
            r4.height = r3
        L77:
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r6.LIZ(r0)
        L7f:
            return
        L80:
            if (r5 != 0) goto L2a
            r1 = r4
            goto L2e
        L84:
            r1 = r4
            goto L13
        L86:
            r1 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670250QAq.LJII(com.bytedance.android.livesdkapi.view.IRenderView, X.0Q8g, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x035b A[PHI: r1 r3
      0x035b: PHI (r1v24 int) = (r1v23 int), (r1v37 int), (r1v37 int), (r1v37 int) binds: [B:174:0x02e5, B:185:0x0364, B:187:0x036c, B:182:0x0342] A[DONT_GENERATE, DONT_INLINE]
      0x035b: PHI (r3v15 int) = (r3v14 int), (r3v14 int), (r3v14 int), (r3v18 int) binds: [B:174:0x02e5, B:185:0x0364, B:187:0x036c, B:182:0x0342] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0167 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIIZZ(com.bytedance.android.livesdkapi.view.IRenderView r22, com.bytedance.android.livesdkapi.util.IInteractPlayView r23, int r24, int r25, org.json.JSONObject r26, int r27, android.content.Context r28, com.bytedance.android.livesdkapi.depend.model.live.IRoom r29, java.util.Map<java.lang.String, ? extends java.lang.Object> r30) {
        /*
            Method dump skipped, instructions count: 1047
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670250QAq.LJIIIIZZ(com.bytedance.android.livesdkapi.view.IRenderView, com.bytedance.android.livesdkapi.util.IInteractPlayView, int, int, org.json.JSONObject, int, android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.IRoom, java.util.Map):void");
    }

    public static final void LJIIIZ(int i, int i2, int i3, int i4, int i5, Context context, IRenderView iRenderView, IInteractPlayView iInteractPlayView, IRoom iRoom, JSONObject canvas, Map<String, ? extends Object> map, ClientUIInfo clientUIInfo) {
        LivePlayerView livePlayerView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LIZIZ = i3;
        if (iRenderView != null) {
            ViewGroup.LayoutParams layoutParams = iRenderView.getLayoutParams();
            if ((layoutParams instanceof FrameLayout.LayoutParams) && layoutParams != null && iInteractPlayView != null) {
                ViewParent parent = iRenderView.getParent();
                if (parent instanceof LivePlayerView) {
                    livePlayerView = (LivePlayerView) parent;
                } else {
                    livePlayerView = null;
                }
                iInteractPlayView.LJ(i4, i5, canvas, livePlayerView, context, iRoom, i3, i, i2, clientUIInfo);
            }
        }
    }
}
