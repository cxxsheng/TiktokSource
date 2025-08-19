package X;

import com.ss.android.ugc.aweme.story.reply.FeedStoryReplyExtension;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032L, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C032L {
    public static void LIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        FeedStoryReplyExtension.LIZ.put(eventName, map);
    }
}
