package X;

import android.content.Context;

/* renamed from: X.0ZPE, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPE {
    public static int LIZ(Context context, float f) {
        if (context != null) {
            return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }
}
