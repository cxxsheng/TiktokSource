package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPC, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPC {
    public static float LIZ = -1.0f;

    public static int LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ < 0.0f) {
            LIZ = context.getResources().getDisplayMetrics().density;
        }
        return (int) ((i * LIZ) + 0.5f);
    }
}
