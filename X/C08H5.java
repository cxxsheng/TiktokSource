package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08H5, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08H5 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(long j) {
        StringBuilder sb = new StringBuilder();
        if (0 <= j && j < 10) {
            sb.append("0");
            sb.append(j);
        } else {
            sb.append(j);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static float LIZ(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().density * f;
    }
}
