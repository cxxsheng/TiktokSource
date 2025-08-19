package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703330uJk {
    public final SessionInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1703330uJk) && Intrinsics.areEqual(this.LIZ, ((C1703330uJk) obj).LIZ);
    }

    public final int hashCode() {
        SessionInfo sessionInfo = this.LIZ;
        if (sessionInfo == null) {
            return 0;
        }
        return sessionInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteLocalGroupOwnerActiveMessageEvent(sessionInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1703330uJk(SessionInfo sessionInfo) {
        this.LIZ = sessionInfo;
    }
}
