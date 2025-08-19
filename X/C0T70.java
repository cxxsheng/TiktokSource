package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T70, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T70 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(String value, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!eventMapBuilder.builder().containsKey("enter_from")) {
            eventMapBuilder.appendParam("enter_from", value, EventMapBuilder.ParamRule.DEFAULT);
            Intrinsics.checkNotNull(eventMapBuilder);
        }
    }

    @JvmStatic
    public static final void LIZLLL(EventJsonBuilder eventJsonBuilder, EventJsonBuilder eventJsonBuilder2) {
        Intrinsics.checkNotNullParameter(eventJsonBuilder, "<this>");
        Intrinsics.checkNotNullParameter(eventJsonBuilder2, "eventJsonBuilder");
        eventJsonBuilder.getHasMap().putAll(eventJsonBuilder2.getHasMap());
    }

    @JvmStatic
    public static final EventMapBuilder LIZ(int i, EventMapBuilder eventMapBuilder, String str, boolean z) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (z) {
            eventMapBuilder.appendParam(str, i);
            Intrinsics.checkNotNull(eventMapBuilder);
        }
        return eventMapBuilder;
    }

    @JvmStatic
    public static final EventMapBuilder LIZIZ(EventMapBuilder eventMapBuilder, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (z) {
            eventMapBuilder.appendParam(str, str2);
            Intrinsics.checkNotNull(eventMapBuilder);
        }
        return eventMapBuilder;
    }
}
