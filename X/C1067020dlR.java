package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067020dlR {
    public static final void LIZ(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        C1AI0 c1ai0 = C1AI0.LIZIZ;
        String str = c1ai0.getRouteParams().b;
        if (str != null) {
            eventMapBuilder.appendParam("previous_enter_from", str);
        }
        String str2 = c1ai0.getRouteParams().c;
        if (str2 != null) {
            eventMapBuilder.appendParam("previous_enter_method", str2);
        }
        String str3 = c1ai0.getRouteParams().d;
        if (str3 != null) {
            eventMapBuilder.appendParam("from_group_id", str3);
        }
    }
}
