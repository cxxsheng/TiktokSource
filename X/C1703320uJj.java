package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703320uJj {
    public final SessionInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1703320uJj) && Intrinsics.areEqual(this.LIZ, ((C1703320uJj) obj).LIZ);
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
        sb.append("DeleteFansGroupOnlineGreetEmojiEvent(sessionInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1703320uJj(SessionInfo sessionInfo) {
        this.LIZ = sessionInfo;
    }
}
