package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MGQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MGQ {
    public final int LIZ;
    public final SessionInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MGQ)) {
            return false;
        }
        C0MGQ c0mgq = (C0MGQ) obj;
        return this.LIZ == c0mgq.LIZ && Intrinsics.areEqual(this.LIZIZ, c0mgq.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        SessionInfo sessionInfo = this.LIZIZ;
        return i + (sessionInfo == null ? 0 : sessionInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollRvEvent(position=");
        sb.append(this.LIZ);
        sb.append(", sessionInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MGQ(int i, SessionInfo sessionInfo) {
        this.LIZ = i;
        this.LIZIZ = sessionInfo;
    }
}
