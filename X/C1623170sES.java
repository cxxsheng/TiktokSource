package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623170sES {
    public static boolean LIZIZ;
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static int LIZJ = -1;

    public static void LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        int i = LIZJ;
        if (i != -1) {
            HashMap<String, String> map = LIZ;
            String strValueOf = String.valueOf(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ToolbarReasonTag.COMPONENT.getTag());
            sb.append(reason);
            map.put(strValueOf, StringBuilderCache.release(sb));
        }
    }

    public static String LIZJ(int i) {
        String str = LIZ.get(String.valueOf(i));
        if (str == null) {
            str = "UnKnown";
        }
        if (LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" after unload");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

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
