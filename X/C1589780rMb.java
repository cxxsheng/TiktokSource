package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.publicscreen.utils.PSFirstMessageType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589780rMb {
    public int LIZ;

    public final boolean LIZ(PSFirstMessageType messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        if ((messageType.getStatusCode() & this.LIZ) > 0) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(PSFirstMessageType messageType) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        if (this.LIZ == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first message type: ");
            sb.append(messageType.name());
            ALogger.i("PS_FIRST_MESSAGE", StringBuilderCache.release(sb));
        }
        this.LIZ = messageType.getStatusCode() | this.LIZ;
    }
}
