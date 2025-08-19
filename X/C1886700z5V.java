package X;

import android.app.Activity;
import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z5V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886700z5V {
    public static final C1212410hXw LIZ = new C1212410hXw("commodity_search_default", "unknown");
    public static final Map<String, Object> LIZIZ = new ConcurrentHashMap();

    public static C1212410hXw LIZ(Context context) {
        Activity activityLIZ;
        if (context != null && (activityLIZ = C1886720z5X.LIZ(context)) != null) {
            String name = activityLIZ.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return new C1212410hXw("commodity_search_default", name);
        }
        return LIZ;
    }
}
