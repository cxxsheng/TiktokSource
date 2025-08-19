package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591040rOd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(AbstractC1587520rIx msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg_type: ");
        sb.append(msg.LIZIZ.getMessageMethod());
        sb.append("，msg_id: ");
        sb.append(msg.LIZIZ.getMessageId());
        C1585590rFq.LIZ("chosen_screen_message_dequeue", StringBuilderCache.release(sb));
    }

    public static void LIZ(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("list message batch clear. clear num: ");
        sb.append(i);
        sb.append(", reason: ");
        sb.append(reason);
        ALogger.i("PSSelectedMessage", StringBuilderCache.release(sb));
    }

    public static void LIZJ(int i, int i2, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh_interval: ");
        sb.append(j);
        sb.append(", refresh_quantity: ");
        sb.append(i);
        sb.append(", scroll_speed: ");
        sb.append(i2);
        C1585590rFq.LIZ("chosen_screen_message_refresh_rate", StringBuilderCache.release(sb));
    }
}
