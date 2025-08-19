package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;

/* renamed from: X.01xJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C543001xJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map, EventMapBuilder eventMapBuilder) {
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
