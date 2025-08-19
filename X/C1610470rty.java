package X;

import android.animation.ValueAnimator;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610470rty {
    public static boolean LIZ() {
        if (ManyAnimator.animateFallback && LiveInfraSettingKeys.LIVE_VALUE_ANIM_CAN_FALLBACK_TO_FRAME.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static ValueAnimator LIZJ(float... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (LIZ()) {
            return ValueFrameAnimator.Companion.LIZ(Arrays.copyOf(values, values.length));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Arrays.copyOf(values, values.length));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    @JvmStatic
    public static ValueAnimator LIZLLL(int... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (LIZ()) {
            return ValueFrameAnimator.Companion.LIZIZ(Arrays.copyOf(values, values.length));
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(Arrays.copyOf(values, values.length));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0016  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.animation.ValueAnimator LIZIZ(android.view.View r4, java.lang.String r5, float... r6) {
        /*
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "propertyName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "values"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5.hashCode()
            switch(r0) {
                case -1249320806: goto L8e;
                case -1249320805: goto L83;
                case -1225497657: goto L78;
                case -1225497656: goto L6d;
                case -908189618: goto L62;
                case -908189617: goto L57;
                case -40300674: goto L4c;
                case 120: goto L41;
                case 121: goto L36;
                case 92909918: goto L2b;
                default: goto L16;
            }
        L16:
            r3 = 0
        L17:
            int r0 = r6.length
            float[] r0 = java.util.Arrays.copyOf(r6, r0)
            android.animation.ValueAnimator r2 = LIZJ(r0)
            Y.AUListenerS225S0200000_32 r1 = new Y.AUListenerS225S0200000_32
            r0 = 23
            r1.<init>(r3, r4, r0)
            r2.addUpdateListener(r1)
            return r2
        L2b:
            java.lang.String r0 = "alpha"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.ALPHA
            goto L17
        L36:
            java.lang.String r0 = "y"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.Y
            goto L17
        L41:
            java.lang.String r0 = "x"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.X
            goto L17
        L4c:
            java.lang.String r0 = "rotation"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.ROTATION
            goto L17
        L57:
            java.lang.String r0 = "scaleY"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.SCALE_Y
            goto L17
        L62:
            java.lang.String r0 = "scaleX"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.SCALE_X
            goto L17
        L6d:
            java.lang.String r0 = "translationY"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.TRANSLATION_Y
            goto L17
        L78:
            java.lang.String r0 = "translationX"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.TRANSLATION_X
            goto L17
        L83:
            java.lang.String r0 = "rotationY"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.ROTATION_Y
            goto L17
        L8e:
            java.lang.String r0 = "rotationX"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L16
            android.util.Property r3 = android.view.View.ROTATION_X
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1610470rty.LIZIZ(android.view.View, java.lang.String, float[]):android.animation.ValueAnimator");
    }
}
