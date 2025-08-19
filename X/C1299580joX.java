package X;

import android.content.Context;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0joX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299580joX {
    public static int LIZ = -1;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;

    public static int LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }
}
