package X;

import com.bytedance.android.live.base.model.user.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579350r5m {
    public boolean LIZ;
    public final C0ATI LIZIZ;
    public final long LIZJ;
    public List<? extends User> LIZLLL;
    public User LJ;
    public String LJFF;
    public long LJI;
    public int LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public C1579350r5m() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1579350r5m)) {
            return false;
        }
        C1579350r5m c1579350r5m = (C1579350r5m) obj;
        return this.LIZ == c1579350r5m.LIZ && Intrinsics.areEqual(this.LIZIZ, c1579350r5m.LIZIZ) && this.LIZJ == c1579350r5m.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1579350r5m.LIZLLL) && Intrinsics.areEqual(this.LJ, c1579350r5m.LJ) && Intrinsics.areEqual(this.LJFF, c1579350r5m.LJFF) && this.LJI == c1579350r5m.LJI && this.LJII == c1579350r5m.LJII && this.LJIIIIZZ == c1579350r5m.LJIIIIZZ && this.LJIIIZ == c1579350r5m.LJIIIZ && this.LJIIJ == c1579350r5m.LJIIJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C0ATI c0ati = this.LIZIZ;
        int iHashCode = c0ati == null ? 0 : c0ati.hashCode();
        long j = this.LIZJ;
        int iHashCode2 = (((((((((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        long j2 = this.LJI;
        int i2 = (((iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJII) * 31;
        long j3 = this.LJIIIIZZ;
        return ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "ChatChannelTrayInfo(isp2pStatus=" + this.LIZ + ", secretChatInfo=" + this.LIZIZ + ", channelId=" + this.LIZJ + ", topUserList=" + this.LIZLLL + ", owner=" + this.LJ + ", channelName=" + this.LJFF + ", memberCount=" + this.LJI + ", unreadCount=" + this.LJII + ", lastChangeTimestamp=" + this.LJIIIIZZ + ", isSelected=" + this.LJIIIZ + ", isShowingReddot=" + this.LJIIJ + ')';
    }

    public C1579350r5m(boolean z, C0ATI c0ati, long j, List topUserList, User owner, String channelName, long j2, long j3, boolean z2) {
        Intrinsics.checkNotNullParameter(topUserList, "topUserList");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        this.LIZ = z;
        this.LIZIZ = c0ati;
        this.LIZJ = j;
        this.LIZLLL = topUserList;
        this.LJ = owner;
        this.LJFF = channelName;
        this.LJI = j2;
        this.LJII = 0;
        this.LJIIIIZZ = j3;
        this.LJIIIZ = z2;
        this.LJIIJ = false;
    }
}
