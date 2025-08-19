package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20924716ni {
    public final long LIZ;
    public final String LIZIZ;
    public final IBaseUser LIZJ;
    public final IRoom LIZLLL;
    public final String LJ;
    public final IUserVersionInfo LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20924716ni)) {
            return false;
        }
        C20924716ni c20924716ni = (C20924716ni) obj;
        return this.LIZ == c20924716ni.LIZ && Intrinsics.areEqual(this.LIZIZ, c20924716ni.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20924716ni.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20924716ni.LIZLLL) && Intrinsics.areEqual(this.LJ, c20924716ni.LJ) && Intrinsics.areEqual(this.LJFF, c20924716ni.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        IBaseUser iBaseUser = this.LIZJ;
        int iHashCode2 = (iHashCode + (iBaseUser == null ? 0 : iBaseUser.hashCode())) * 31;
        IRoom iRoom = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (iRoom == null ? 0 : iRoom.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IUserVersionInfo iUserVersionInfo = this.LJFF;
        return iHashCode4 + (iUserVersionInfo != null ? iUserVersionInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestInfo(guestRoomId=");
        sb.append(this.LIZ);
        sb.append(", guestUserId=");
        sb.append(this.LIZIZ);
        sb.append(", guestUser=");
        sb.append(this.LIZJ);
        sb.append(", guestRoom=");
        sb.append(this.LIZLLL);
        sb.append(", inviteeID=");
        sb.append(this.LJ);
        sb.append(", guestVersionInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20924716ni() {
        this(0L, null, null, null, null, null);
    }

    public C20924716ni(long j, String str, IBaseUser iBaseUser, IRoom iRoom, String str2, IUserVersionInfo iUserVersionInfo) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = iBaseUser;
        this.LIZLLL = iRoom;
        this.LJ = str2;
        this.LJFF = iUserVersionInfo;
    }
}
