package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.NewGroupMemberInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0srJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647260srJ {
    public final IBaseUser LIZ;
    public final NewGroupMemberInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1647260srJ)) {
            return false;
        }
        C1647260srJ c1647260srJ = (C1647260srJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1647260srJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1647260srJ.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        NewGroupMemberInfo newGroupMemberInfo = this.LIZIZ;
        return iHashCode + (newGroupMemberInfo == null ? 0 : newGroupMemberInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftPanelUserInfo(user=");
        sb.append(this.LIZ);
        sb.append(", groupMemberInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1647260srJ(IBaseUser user, NewGroupMemberInfo newGroupMemberInfo) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LIZIZ = newGroupMemberInfo;
    }
}
