package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20990216yH {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final Room LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final long LJIIJJI;
    public final int LJIIL;
    public final Integer LJIILIIL;
    public final int LJIILJJIL;
    public final List<String> LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public final long LJIJJLI;
    public final String LJIL;

    public C20990216yH() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20990216yH)) {
            return false;
        }
        C20990216yH c20990216yH = (C20990216yH) obj;
        return this.LIZ == c20990216yH.LIZ && this.LIZIZ == c20990216yH.LIZIZ && this.LIZJ == c20990216yH.LIZJ && this.LIZLLL == c20990216yH.LIZLLL && this.LJ == c20990216yH.LJ && Intrinsics.areEqual(this.LJFF, c20990216yH.LJFF) && Intrinsics.areEqual(this.LJI, c20990216yH.LJI) && Intrinsics.areEqual(this.LJII, c20990216yH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20990216yH.LJIIIIZZ) && this.LJIIIZ == c20990216yH.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c20990216yH.LJIIJ) && this.LJIIJJI == c20990216yH.LJIIJJI && this.LJIIL == c20990216yH.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c20990216yH.LJIILIIL) && this.LJIILJJIL == c20990216yH.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c20990216yH.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c20990216yH.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c20990216yH.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c20990216yH.LJIJ) && this.LJIJI == c20990216yH.LJIJI && this.LJIJJ == c20990216yH.LJIJJ && this.LJIJJLI == c20990216yH.LJIJJLI && Intrinsics.areEqual(this.LJIL, c20990216yH.LJIL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int iHashCode = (((((((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31;
        long j3 = this.LJIIJJI;
        int i3 = (((iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJIIL) * 31;
        Integer num = this.LJIILIIL;
        int iHashCode3 = (((i3 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIILJJIL) * 31;
        List<String> list = this.LJIILL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LJIILLIIL;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIZILJ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIJ;
        int iHashCode7 = (((((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJIJI) * 31) + this.LJIJJ) * 31;
        long j4 = this.LJIJJLI;
        return ((iHashCode7 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJIL.hashCode();
    }

    public final String toString() {
        return "InviteParams(scene=" + this.LIZ + ", roomId=" + this.LIZIZ + ", toRoomId=" + this.LIZJ + ", inviteType=" + this.LIZLLL + ", matchType=" + this.LJ + ", toUserId=" + this.LJFF + ", secToUserId=" + this.LJI + ", targetRoom=" + this.LJII + ", theme=" + this.LJIIIIZZ + ", duration=" + this.LJIIIZ + ", activityName=" + this.LJIIJ + ", matchSubType=" + this.LJIIJJI + ", inviteSource=" + this.LJIIL + ", multiPkMode=" + this.LJIILIIL + ", inviteeScene=" + this.LJIILJJIL + ", inviteeUserIds=" + this.LJIILL + ", battleConfigSettingStr=" + this.LJIILLIIL + ", panelType=" + this.LJIIZILJ + ", battleAttachedInfo=" + this.LJIJ + ", inviterRoomStatus=" + this.LJIJI + ", inviteIndex=" + this.LJIJJ + ", stayDuration=" + this.LJIJJLI + ", clientAttachedInfo=" + this.LJIL + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C20990216yH(int i, long j, long j2, int i2, String toUserId, String secToUserId, Room targetRoom, long j3) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        int i3 = 0;
        this(i, j, j2, i2, i3, toUserId, secToUserId, targetRoom, "", "", j3, i3, null, "", 0 == true ? 1 : 0, 0 == true ? 1 : 0, "", 917504);
    }

    public /* synthetic */ C20990216yH(int i, long j, long j2, int i2, int i3, String str, String str2, Room room, String str3, String str4, long j3, int i4, List list, String str5, String str6, String str7, String str8, int i5) {
        this(i, j, j2, i2, i3, str, str2, room, (i5 & 256) != 0 ? "" : str3, 0, (i5 & 1024) != 0 ? "" : str4, (i5 & 2048) != 0 ? 0L : j3, (i5 & 4096) != 0 ? 0 : i4, null, 0, (32768 & i5) != 0 ? null : list, (65536 & i5) != 0 ? "" : str5, (131072 & i5) != 0 ? null : str6, (262144 & i5) != 0 ? "" : str7, 0, 0, 0L, (i5 & 4194304) == 0 ? str8 : "");
    }

    public C20990216yH(int i, long j, long j2, int i2, int i3, String toUserId, String secToUserId, Room targetRoom, String str, int i4, String activityName, long j3, int i5, Integer num, int i6, List<String> list, String str2, String str3, String str4, int i7, int i8, long j4, String clientAttachedInfo) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = toUserId;
        this.LJI = secToUserId;
        this.LJII = targetRoom;
        this.LJIIIIZZ = str;
        this.LJIIIZ = i4;
        this.LJIIJ = activityName;
        this.LJIIJJI = j3;
        this.LJIIL = i5;
        this.LJIILIIL = num;
        this.LJIILJJIL = i6;
        this.LJIILL = list;
        this.LJIILLIIL = str2;
        this.LJIIZILJ = str3;
        this.LJIJ = str4;
        this.LJIJI = i7;
        this.LJIJJ = i8;
        this.LJIJJLI = j4;
        this.LJIL = clientAttachedInfo;
    }
}
