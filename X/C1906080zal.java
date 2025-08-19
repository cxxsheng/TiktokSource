package X;

import android.content.Context;
import android.util.TypedValue;
import com.bytedance.locallife.dito.utils.ApplicationUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906080zal {
    public static final int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), ApplicationUtil.LIZ().getResources().getDisplayMetrics());
    }

    public static final int LIZJ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), ApplicationUtil.LIZ().getResources().getDisplayMetrics());
    }

    public static final int LIZLLL(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) ((number.floatValue() / ApplicationUtil.LIZ().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final int LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
