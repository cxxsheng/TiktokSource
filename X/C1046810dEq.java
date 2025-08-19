package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;

/* renamed from: X.0dEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046810dEq {
    public static void LIZ(String str) {
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("comment_not_show_message", str);
        TerminalMonitor.monitorCommonLog("comment_not_show", eventJsonBuilder.build());
    }

    public static void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NOTICE:");
        sb.append(str);
        LIZ(StringBuilderCache.release(sb));
    }
}
