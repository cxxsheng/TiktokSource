package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.15Ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20517715Ae {
    public static final C20517715Ae LIZ = new C20517715Ae();

    public static int LIZ() {
        int iRoundToInt = 0;
        int i = 0;
        for (Object obj : C14VX.LIZIZ.LIZJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            iRoundToInt += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.K4(i) + c1fj4.J3(i) + c1fj4.z4(i) + c1fj4.A3(i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iIntValue;
            i = i2;
        }
        return iRoundToInt;
    }

    public static int LIZIZ() {
        int iRoundToInt = 0;
        int i = 0;
        for (Object obj : C14VX.LIZIZ.LIZ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            iRoundToInt += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.L4(i) + c1fj4.F4(i) + c1fj4.C4(i) + c1fj4.I4(i), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iIntValue;
            i = i2;
        }
        return iRoundToInt;
    }
}
