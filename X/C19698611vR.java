package X;

import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOptV2;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11vR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19698611vR {
    public static PromoteCardLoadOptV2 LIZ(String roomId, String uniqueKey, String source) {
        String strRelease;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(source, "PREVIEW")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uniqueKey);
            sb.append('-');
            sb.append(source);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(roomId);
            sb2.append('-');
            sb2.append(source);
            strRelease = StringBuilderCache.release(sb2);
        }
        ConcurrentHashMap<String, PromoteCardLoadOptV2> concurrentHashMap = PromoteCardLoadOptV2.LJI;
        PromoteCardLoadOptV2 promoteCardLoadOptV2 = concurrentHashMap.get(strRelease);
        if (promoteCardLoadOptV2 == null) {
            PromoteCardLoadOptV2 promoteCardLoadOptV22 = new PromoteCardLoadOptV2(roomId, uniqueKey, source);
            concurrentHashMap.put(strRelease, promoteCardLoadOptV22);
            return promoteCardLoadOptV22;
        }
        return promoteCardLoadOptV2;
    }
}
