package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07y5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2076607y5 {
    public static Drawable LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<Integer, Integer> map = C2076507y4.LIZ;
        if (map.containsKey(Integer.valueOf(i))) {
            Resources resources = context.getResources();
            Integer num = map.get(Integer.valueOf(i));
            Intrinsics.checkNotNull(num);
            return resources.getDrawable(num.intValue());
        }
        return null;
    }

    public static float LIZIZ(int i, boolean z, boolean z2) {
        if (ArraysKt___ArraysKt.contains(new Integer[]{5, 7, 8}, Integer.valueOf(i))) {
            if (z2) {
                return 25.0f;
            }
            return 27.0f;
        }
        if (z) {
            return 16.0f;
        }
        return 13.0f;
    }
}
