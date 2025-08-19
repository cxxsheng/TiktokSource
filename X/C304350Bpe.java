package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304350Bpe {
    public final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(String msgId, String str) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remind_sendMessage_notice");
        sb.append(str);
        sb.append(msgId);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = this.LIZ.get(strRelease);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", "show");
        c1849320y7D.LJJIFFI("conversation_id", str);
        C1866710yZG.LJFF("new_group_hello_message_notice", c1849320y7D.builder());
        this.LIZ.put(strRelease, bool2);
    }
}
