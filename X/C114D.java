package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.114D, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114D {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("type", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("errorMsg", str);
        ApmAgent.monitorStatusAndEvent(event, 1, eventJsonBuilderNewBuilder.build(), null, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                type: ");
        sb.append(i);
        sb.append("\n                errorCode:");
        sb.append(i2);
        sb.append("\n                errMsg: ");
        sb.append(str);
        sb.append("\n            ");
        CrashlyticsWrapper.log("privacyMap", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
    }
}
