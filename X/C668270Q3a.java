package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668270Q3a {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String step, String content) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!C668970Q5s.LJJJJ().LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiLinkEnterRoom, printKeyLog: step = ");
            sb.append(step);
            sb.append(", content = ");
            sb.append(content);
            ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        }
    }
}
