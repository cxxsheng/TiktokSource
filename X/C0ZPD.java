package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPD, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPD {
    public static final int LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }
}
