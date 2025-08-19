package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.NewGroupMemberInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0srI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647250srI {
    public final List<IBaseUser> LIZ;
    public final C266510APu LIZIZ;
    public final List<NewGroupMemberInfo> LIZJ;

    public /* synthetic */ C1647250srI() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1647250srI)) {
            return false;
        }
        C1647250srI c1647250srI = (C1647250srI) obj;
        return Intrinsics.areEqual(this.LIZ, c1647250srI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1647250srI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1647250srI.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C266510APu c266510APu = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c266510APu == null ? 0 : c266510APu.hashCode())) * 31;
        List<NewGroupMemberInfo> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftReceiverListData(userList=");
        sb.append(this.LIZ);
        sb.append(", groupShowInfo=");
        sb.append(this.LIZIZ);
        sb.append(", newGroupUserInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1647250srI(List<? extends IBaseUser> userList, C266510APu c266510APu, List<NewGroupMemberInfo> list) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        this.LIZ = userList;
        this.LIZIZ = c266510APu;
        this.LIZJ = list;
    }
}
