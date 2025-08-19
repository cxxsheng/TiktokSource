package X;

import com.bytedance.widget.template.AppWidgetKey;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3T, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3T {
    public static final AppWidgetKey LIZ(String str) {
        Object next;
        if (str != null) {
            EnumSet enumSetAllOf = EnumSet.allOf(AppWidgetKey.class);
            Intrinsics.checkNotNullExpressionValue(enumSetAllOf, "allOf(AppWidgetKey::class.java)");
            Iterator it = enumSetAllOf.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((AppWidgetKey) next).getValue(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AppWidgetKey appWidgetKey = (AppWidgetKey) next;
            if (appWidgetKey != null) {
                return appWidgetKey;
            }
        }
        return null;
    }
}
