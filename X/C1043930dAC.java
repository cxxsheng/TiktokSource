package X;

import android.app.Activity;
import android.util.TypedValue;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.experiment.CommentMediumShrinkCompareExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentSRMediumShrinkRatioExp;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043930dAC {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 166, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 124, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 92, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 135, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static String LIZIZ() {
        float f;
        float f2 = AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density;
        float f3 = 2.0f;
        if (f2 > 0.0f) {
            f = f2;
        } else {
            f = 2.0f;
        }
        if (AnonymousClass0116.LIZ) {
            double d = f2;
            if (d >= 3.0d) {
                f3 = 3.0f;
            } else if (d >= 2.5d && AnonymousClass0116.LIZIZ) {
                f3 = 2.5f;
            }
            f = f3;
        }
        float fFloatValue = f * ((Number) CommentSRMediumShrinkRatioExp.LIZ.getValue()).floatValue() * ((Number) CommentMediumShrinkCompareExp.LIZ.getValue()).floatValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MathKt__MathJVMKt.roundToInt(124 * fFloatValue));
        sb.append('_');
        sb.append(MathKt__MathJVMKt.roundToInt(166 * fFloatValue));
        return StringBuilderCache.release(sb);
    }

    public static int LIZ(int i) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(currentActivity, i);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), i);
    }

    public static void LIZJ(FragmentActivity fragmentActivity, CommentRoot commentRoot) {
        if (fragmentActivity != null && commentRoot != null) {
            if (C1052020dNF.LJIILJJIL(commentRoot)) {
                C1048150dH0.LIZ(commentRoot, new C1048100dGv(), 0L, 4);
            } else {
                CommentRoot.LIZ(commentRoot);
            }
            C1043940dAD c1043940dAD = new C1043940dAD(0);
            c1043940dAD.LIZJ = fragmentActivity.hashCode();
            String str = commentRoot.LIZ;
            C1052020dNF.LJIILJJIL(commentRoot);
            c1043940dAD.LIZIZ = str;
            EventBusWrapper.post(c1043940dAD);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJ(android.widget.TextView r3, com.ss.android.ugc.aweme.comment.constants.CommentColorMode r4) {
        /*
            if (r3 != 0) goto L3
            return
        L3:
            android.content.Context r2 = r3.getContext()
            if (r4 == 0) goto L26
            int[] r1 = X.C846510X2o.LIZ
            int r0 = r4.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L22
            r0 = 2
            if (r1 != r0) goto L26
            r0 = 2131099800(0x7f060098, float:1.7811963E38)
        L1a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r0)
            r3.setTextColor(r0)
            return
        L22:
            r0 = 2131100039(0x7f060187, float:1.7812448E38)
            goto L1a
        L26:
            r0 = 2131100050(0x7f060192, float:1.781247E38)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1043930dAC.LJ(android.widget.TextView, com.ss.android.ugc.aweme.comment.constants.CommentColorMode):void");
    }

    public static void LIZLLL(ConstraintLayout constraintLayout, Integer num, Integer num2) {
        if (constraintLayout != null && num != null && num2 != null) {
            int i = LIZ;
            Pair pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i));
            int i2 = LIZIZ;
            Pair pair2 = TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i));
            Pair pair3 = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
            if (num.intValue() < num2.intValue()) {
                C1044620dBJ.LJJJLZIJ(((Number) pair2.getFirst()).intValue(), ((Number) pair2.getSecond()).intValue(), constraintLayout);
            } else if (num.intValue() > num2.intValue()) {
                C1044620dBJ.LJJJLZIJ(((Number) pair3.getFirst()).intValue(), ((Number) pair3.getSecond()).intValue(), constraintLayout);
            } else {
                if (!Intrinsics.areEqual(num, num2)) {
                    return;
                }
                C1044620dBJ.LJJJLZIJ(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), constraintLayout);
            }
        }
    }
}
