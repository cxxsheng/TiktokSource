package X;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: X.04AB, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04AB {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float LIZIZ(Context context, float f) {
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }
}
