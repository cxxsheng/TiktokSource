package X;

import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WrZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840620WrZ {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i, int i2, C840630Wra context) {
        float dimension;
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true) && typedValue.type == 5) {
            dimension = typedValue.getDimension(context.getResources().getDisplayMetrics());
        } else {
            dimension = context.getResources().getDimension(i2);
        }
        return (int) dimension;
    }
}
