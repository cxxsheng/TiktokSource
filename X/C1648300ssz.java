package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ssz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648300ssz {
    public final List<IBaseUser> LIZ;
    public final C266510APu LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1648300ssz)) {
            return false;
        }
        C1648300ssz c1648300ssz = (C1648300ssz) obj;
        return Intrinsics.areEqual(this.LIZ, c1648300ssz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1648300ssz.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C266510APu c266510APu = this.LIZIZ;
        return iHashCode + (c266510APu == null ? 0 : c266510APu.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftReceiverListData(userList=");
        sb.append(this.LIZ);
        sb.append(", groupShowInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1648300ssz(C266510APu c266510APu, List userList) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        this.LIZ = userList;
        this.LIZIZ = c266510APu;
    }
}
