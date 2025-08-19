package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20626715gk {
    public static final void LIZ(EventMapBuilder eventMapBuilder, String str, Integer num) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (num != null) {
            if (num.intValue() != 3 && num.intValue() != 4) {
                if (num.intValue() == 5) {
                    eventMapBuilder.appendParam("tag_id", str);
                    return;
                }
            } else {
                eventMapBuilder.appendParam("groupon_id", str);
                return;
            }
        }
        eventMapBuilder.appendParam("product_id", str);
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, Boolean bool, Integer num, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (num != null) {
            if (num.intValue() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        }
        if (bool != null && !z) {
            eventMapBuilder.appendParam("is_vaild", bool.booleanValue() ? 1 : 0);
        }
    }
}
