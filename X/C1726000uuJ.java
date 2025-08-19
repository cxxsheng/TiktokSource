package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726000uuJ {
    public final SessionInfo LIZ;
    public final IMUser LIZIZ;

    public C1726000uuJ() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1726000uuJ)) {
            return false;
        }
        C1726000uuJ c1726000uuJ = (C1726000uuJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1726000uuJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1726000uuJ.LIZIZ);
    }

    public final int hashCode() {
        SessionInfo sessionInfo = this.LIZ;
        int iHashCode = (sessionInfo == null ? 0 : sessionInfo.hashCode()) * 31;
        IMUser iMUser = this.LIZIZ;
        return iHashCode + (iMUser != null ? iMUser.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SupportCheckParams(sessionInfo=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1726000uuJ(SessionInfo sessionInfo, IMUser iMUser, int i) {
        sessionInfo = (i & 1) != 0 ? null : sessionInfo;
        iMUser = (i & 2) != 0 ? null : iMUser;
        this.LIZ = sessionInfo;
        this.LIZIZ = iMUser;
    }
}
