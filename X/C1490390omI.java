package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0omI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490390omI {
    public static final void LIZ(EventMapBuilder eventMapBuilder, JSONObject jSONObject) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilder.appendParam(next, jSONObject.get(next));
            }
        }
    }
}
