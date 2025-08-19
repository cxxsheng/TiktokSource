package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2131308Gm {
    public static final int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        int iIntValue = number.intValue();
        if (iIntValue >= -2) {
            if (iIntValue >= 0) {
                return (int) TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
            return iIntValue;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutParams not support width_height_value=");
        sb.append(iIntValue);
        sb.append(", need >= -2");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
