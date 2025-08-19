package X;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: X.04Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1102804Cx {
    public static int LIZ(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static int LIZIZ(Context context, int i) {
        return Math.round((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
