package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0clG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028470clG {
    public static final void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme, String eventKey, String str, boolean z) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        for (Map.Entry entry : ((HashMap) C0YR2.LIZLLL(aweme, eventKey, str)).entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (z || !eventMapBuilder.containsKey(str2)) {
                eventMapBuilder.appendParam(str2, str3);
            }
        }
    }
}
