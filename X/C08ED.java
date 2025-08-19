package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ED, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08ED {
    public static final HashSet<String> LIZ = new HashSet<>();

    public static void LIZ(int i, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HashSet<String> hashSet = LIZ;
        if (!hashSet.contains(url) && hashSet.add(url)) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("uri", url);
            TerminalMonitor.monitorStatusRate("danmaku_resource_load_result", i, eventJsonBuilderNewBuilder.build());
        }
    }
}
