package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MW9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MW9 {
    public final SessionInfo LIZ;
    public final Message LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MW9)) {
            return false;
        }
        C0MW9 c0mw9 = (C0MW9) obj;
        return Intrinsics.areEqual(this.LIZ, c0mw9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mw9.LIZIZ);
    }

    public final int hashCode() {
        SessionInfo sessionInfo = this.LIZ;
        return ((sessionInfo == null ? 0 : sessionInfo.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongClickCopyItemClick(sessionInfo=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MW9(Message message, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = sessionInfo;
        this.LIZIZ = message;
    }
}
