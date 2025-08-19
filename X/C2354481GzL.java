package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.EdgeTransparentView;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354481GzL {
    public static final void LIZ(View alphaView, float f, float f2, DataSource.ScaleType scaleType) {
        int i;
        float f3;
        Intrinsics.checkNotNullParameter(alphaView, "alphaView");
        if (alphaView.getParent() != null && (alphaView.getParent() instanceof FrameLayout)) {
            ViewParent parent = alphaView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) parent;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int iLJJI = C1621630sBy.LJJI();
            int iLJIL = C1621630sBy.LJIL();
            float f4 = f2 / f;
            if (scaleType == null) {
                i = -1;
            } else {
                i = C2354671Gze.LIZ[scaleType.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                layoutParams2.width = -1;
                                layoutParams2.height = -1;
                                layoutParams2.gravity = 17;
                            } else {
                                layoutParams2.height = iLJIL;
                                layoutParams2.width = (int) (iLJIL / f4);
                                layoutParams2.gravity = 8388613;
                            }
                        } else {
                            layoutParams2.height = iLJIL;
                            layoutParams2.width = (int) (iLJIL / f4);
                            layoutParams2.gravity = 8388611;
                        }
                    } else {
                        layoutParams2.width = iLJJI;
                        layoutParams2.height = (int) (iLJJI * f4);
                        layoutParams2.gravity = 80;
                    }
                } else {
                    layoutParams2.width = iLJJI;
                    layoutParams2.height = (int) (iLJJI * f4);
                    layoutParams2.gravity = 48;
                }
            } else {
                float f5 = iLJIL;
                float f6 = iLJJI * f4;
                if (f5 > f6) {
                    layoutParams2.width = iLJJI;
                    layoutParams2.height = (int) f6;
                } else {
                    layoutParams2.height = iLJIL;
                    layoutParams2.width = (int) (f5 / f4);
                }
                layoutParams2.gravity = 17;
            }
            if (((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getCurrentActivity() != null && (frameLayout instanceof EdgeTransparentView) && PadConfigUtils.LIZJ()) {
                float f7 = iLJJI;
                if (iLJJI > iLJIL) {
                    f3 = 0.3f;
                } else {
                    f3 = 0.5f;
                }
                float f8 = (int) (f7 * f3);
                float f9 = f8 * 0.12f;
                int i2 = (int) ((2 * f9) + f8);
                float f10 = f8 * f4;
                ((EdgeTransparentView) frameLayout).LIZ(f9, 15);
                layoutParams2.width = i2;
                layoutParams2.height = (int) (f10 + (0.12f * f10));
                layoutParams2.gravity = 81;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004e, code lost:
    
        if (r6 > r9) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0053, code lost:
    
        if (r6 > r9) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0072, code lost:
    
        if (r6 > r9) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(float r7, float r8, float r9, float r10, com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.ScaleType r11, X.InterfaceC1606650rno r12) {
        /*
            float r6 = r7 / r8
            float r9 = r9 / r10
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$ScaleType r0 = com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.ScaleType.ScaleAspectFill
            if (r11 == r0) goto L84
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$ScaleType r0 = com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.ScaleType.TopFill
            if (r11 == r0) goto L84
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$ScaleType r0 = com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.ScaleType.BottomFill
            if (r11 == r0) goto L84
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$ScaleType r0 = com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.ScaleType.RightFill
            if (r11 == r0) goto L84
            com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$ScaleType r0 = com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.ScaleType.LeftFill
            if (r11 == r0) goto L84
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r0 <= 0) goto L88
        L1b:
            float r0 = r8 * r9
            r5 = r8
        L1e:
            if (r11 != 0) goto L7b
            r1 = -1
        L21:
            r4 = 2
            r3 = 0
            switch(r1) {
                case 1: goto L2f;
                case 2: goto L3a;
                case 3: goto L3d;
                case 4: goto L43;
                case 5: goto L46;
                case 6: goto L28;
                case 7: goto L4c;
                case 8: goto L51;
                case 9: goto L56;
                case 10: goto L70;
                case 11: goto L64;
                default: goto L26;
            }
        L26:
            r8 = r5
            r7 = r0
        L28:
            r2 = 0
        L29:
            if (r12 == 0) goto L2e
            r12.LIZJ(r7, r8, r3, r2)
        L2e:
            return
        L2f:
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 <= 0) goto L35
            float r7 = r7 - r0
            goto L61
        L35:
            float r8 = r8 - r5
            float r1 = (float) r4
            float r8 = r8 / r1
            r2 = r8
            goto L79
        L3a:
            float r8 = r7 / r9
            goto L28
        L3d:
            float r0 = r7 / r9
            float r8 = r8 - r0
            r2 = r8
            r8 = r0
            goto L29
        L43:
            float r7 = r8 * r9
            goto L28
        L46:
            float r9 = r9 * r8
            float r7 = r7 - r9
            r3 = r7
            r7 = r9
            r2 = 0
            goto L29
        L4c:
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 <= 0) goto L5e
            goto L74
        L51:
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 <= 0) goto L5e
            goto L26
        L56:
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 <= 0) goto L5e
            float r1 = r5 - r8
            float r2 = -r1
            goto L79
        L5e:
            float r1 = r0 - r7
            float r7 = -r1
        L61:
            float r1 = (float) r4
            float r7 = r7 / r1
            goto L6b
        L64:
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 > 0) goto L74
            float r1 = r0 - r7
            float r7 = -r1
        L6b:
            r8 = r5
            r2 = 0
            r3 = r7
        L6e:
            r7 = r0
            goto L29
        L70:
            int r1 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r1 <= 0) goto L26
        L74:
            float r1 = r5 - r8
            float r2 = -r1
            float r1 = (float) r4
            float r2 = r2 / r1
        L79:
            r8 = r5
            goto L6e
        L7b:
            int[] r2 = X.C2354671Gze.LIZ
            int r1 = r11.ordinal()
            r1 = r2[r1]
            goto L21
        L84:
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r0 <= 0) goto L1b
        L88:
            float r5 = r7 / r9
            r0 = r7
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2354481GzL.LIZIZ(float, float, float, float, com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$ScaleType, X.0rno):void");
    }
}
