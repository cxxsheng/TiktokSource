package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BPL {
    public static float LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().density * i;
    }
}
