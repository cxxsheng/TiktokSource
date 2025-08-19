package X;

import com.bytedance.android.gamecp.live_impl.utils.ToolbarReasonTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411560FyB {
    public static final HashMap<String, String> LIZ = new HashMap<>();

    public static void LIZ(int i, ToolbarReasonTag tag, String reason) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String id = String.valueOf(i);
        Intrinsics.checkNotNullParameter(id, "id");
        HashMap<String, String> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag.getTag());
        sb.append(reason);
        map.put(id, StringBuilderCache.release(sb));
    }
}
