package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703280uJf {
    public final SessionInfo LIZ;
    public final Message LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1703280uJf)) {
            return false;
        }
        C1703280uJf c1703280uJf = (C1703280uJf) obj;
        return Intrinsics.areEqual(this.LIZ, c1703280uJf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1703280uJf.LIZIZ);
    }

    public final int hashCode() {
        SessionInfo sessionInfo = this.LIZ;
        return ((sessionInfo == null ? 0 : sessionInfo.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongClickRecallItemClick(sessionInfo=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1703280uJf(Message message, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = sessionInfo;
        this.LIZIZ = message;
    }
}
