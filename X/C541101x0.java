package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C541101x0 {
    public static final void LIZ(Map map, EventMapBuilder eventMapBuilder) {
        Set<Map.Entry> setEntrySet;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue().toString());
            }
        }
    }
}
