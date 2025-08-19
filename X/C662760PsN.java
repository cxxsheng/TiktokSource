package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662760PsN {
    public final IBaseUser LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C662760PsN)) {
            return false;
        }
        C662760PsN c662760PsN = (C662760PsN) obj;
        return Intrinsics.areEqual(this.LIZ, c662760PsN.LIZ) && this.LIZIZ == c662760PsN.LIZIZ;
    }

    public final int hashCode() {
        IBaseUser iBaseUser = this.LIZ;
        return ((iBaseUser == null ? 0 : iBaseUser.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendOnlineInviteeInfo(friend=");
        sb.append(this.LIZ);
        sb.append(", isInRoom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C662760PsN(IBaseUser iBaseUser, boolean z) {
        this.LIZ = iBaseUser;
        this.LIZIZ = z;
    }
}
