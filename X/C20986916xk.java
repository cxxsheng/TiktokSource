package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20986916xk {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public IRoom LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final long LJIIL;
    public final int LJIILIIL;
    public final Integer LJIILJJIL;
    public final int LJIILL;
    public final List<String> LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final int LJIJJ;
    public final int LJIJJLI;
    public final long LJIL;
    public final String LJJ;
    public final String LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final HashMap<String, String> LJJIII;
    public final C20989316y8 LJJIIJ;

    public C20986916xk() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20986916xk)) {
            return false;
        }
        C20986916xk c20986916xk = (C20986916xk) obj;
        return this.LIZ == c20986916xk.LIZ && this.LIZIZ == c20986916xk.LIZIZ && this.LIZJ == c20986916xk.LIZJ && this.LIZLLL == c20986916xk.LIZLLL && this.LJ == c20986916xk.LJ && Intrinsics.areEqual(this.LJFF, c20986916xk.LJFF) && Intrinsics.areEqual(this.LJI, c20986916xk.LJI) && Intrinsics.areEqual(this.LJII, c20986916xk.LJII) && this.LJIIIIZZ == c20986916xk.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c20986916xk.LJIIIZ) && this.LJIIJ == c20986916xk.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c20986916xk.LJIIJJI) && this.LJIIL == c20986916xk.LJIIL && this.LJIILIIL == c20986916xk.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c20986916xk.LJIILJJIL) && this.LJIILL == c20986916xk.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c20986916xk.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c20986916xk.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c20986916xk.LJIJ) && Intrinsics.areEqual(this.LJIJI, c20986916xk.LJIJI) && this.LJIJJ == c20986916xk.LJIJJ && this.LJIJJLI == c20986916xk.LJIJJLI && this.LJIL == c20986916xk.LJIL && Intrinsics.areEqual(this.LJJ, c20986916xk.LJJ) && Intrinsics.areEqual(this.LJJI, c20986916xk.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c20986916xk.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c20986916xk.LJJII) && Intrinsics.areEqual(this.LJJIII, c20986916xk.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c20986916xk.LJJIIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IRoom iRoom = this.LJII;
        int iHashCode3 = (((iHashCode2 + (iRoom == null ? 0 : iRoom.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31;
        long j3 = this.LJIIL;
        int i4 = (((iHashCode4 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJIILIIL) * 31;
        Integer num = this.LJIILJJIL;
        int iHashCode5 = (((i4 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIILL) * 31;
        List<String> list = this.LJIILLIIL;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.LJIIZILJ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIJ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIJI;
        int iHashCode9 = (((((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIJJ) * 31) + this.LJIJJLI) * 31;
        long j4 = this.LJIL;
        int iHashCode10 = (((((((((iHashCode9 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJJ.hashCode()) * 31) + this.LJJI.hashCode()) * 31) + this.LJJIFFI.hashCode()) * 31) + this.LJJII.hashCode()) * 31;
        HashMap<String, String> map = this.LJJIII;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        C20989316y8 c20989316y8 = this.LJJIIJ;
        return iHashCode11 + (c20989316y8 != null ? c20989316y8.hashCode() : 0);
    }

    public final String toString() {
        return "InviteParams(scene=" + this.LIZ + ", roomId=" + this.LIZIZ + ", toRoomId=" + this.LIZJ + ", inviteType=" + this.LIZLLL + ", matchType=" + this.LJ + ", toUserId=" + this.LJFF + ", secToUserId=" + this.LJI + ", targetRoom=" + this.LJII + ", bizType=" + this.LJIIIIZZ + ", theme=" + this.LJIIIZ + ", duration=" + this.LJIIJ + ", activityName=" + this.LJIIJJI + ", matchSubType=" + this.LJIIL + ", inviteSource=" + this.LJIILIIL + ", multiPkMode=" + this.LJIILJJIL + ", inviteeScene=" + this.LJIILL + ", inviteeUserIds=" + this.LJIILLIIL + ", battleConfigSettingStr=" + this.LJIIZILJ + ", panelType=" + this.LJIJ + ", battleAttachedInfo=" + this.LJIJI + ", inviterRoomStatus=" + this.LJIJJ + ", inviteIndex=" + this.LJIJJLI + ", stayDuration=" + this.LJIL + ", requestID=" + this.LJJ + ", clientAttachedInfo=" + this.LJJI + ", openGameAppId=" + this.LJJIFFI + ", serverAttachedInfo=" + this.LJJII + ", logMap=" + this.LJJIII + ", streamInfoParams=" + this.LJJIIJ + ')';
    }

    public final boolean LIZ() {
        if (this.LJIILIIL == 2) {
            return true;
        }
        return false;
    }

    public final C20987016xl LIZIZ(long j) {
        long jLongValue;
        int iIntValue;
        String strJoinToString$default;
        long jIntValue;
        long jIntValue2;
        Long longOrNull;
        C20987016xl c20987016xl = new C20987016xl();
        c20987016xl.LJJJJI(this.LIZIZ);
        c20987016xl.LJJJJL(this.LIZJ);
        String str = this.LJFF;
        long jIntValue3 = 0;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c20987016xl.LJJJJLI(jLongValue);
        c20987016xl.LJJIZ(String.valueOf(this.LJ));
        c20987016xl.LJJIJ(this.LJIIJ);
        String str2 = this.LJIIIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        c20987016xl.LJJJJJL(str2);
        String str4 = this.LJI;
        if (str4 == null) {
            str4 = "";
        }
        c20987016xl.LJJJJJ(str4);
        c20987016xl.LJJIJIL(this.LIZLLL);
        c20987016xl.LJJJJIZL(this.LIZ);
        c20987016xl.LJJIFFI(this.LJIIJJI);
        c20987016xl.LJJIL((int) this.LJIIL);
        c20987016xl.LJJIJIIJI(this.LJIILIIL);
        Integer num = this.LJIILJJIL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c20987016xl.LJJJ(iIntValue);
        c20987016xl.LJJIJLIJ(this.LJIILL);
        String str5 = this.LJIIZILJ;
        if (str5 == null) {
            str5 = "";
        }
        c20987016xl.LJJIII(str5);
        c20987016xl.LJJIJIIJIL(this.LJIJJ);
        String str6 = this.LJIJI;
        if (str6 == null) {
            str6 = "";
        }
        c20987016xl.LJJII(str6);
        c20987016xl.LJJIIZI(this.LJJI);
        c20987016xl.LJJJI(this.LJJIFFI);
        c20987016xl.LJJIIZ(j);
        c20987016xl.LJJIIJZLJL(this.LJIIIIZZ);
        C20989316y8 c20989316y8 = this.LJJIIJ;
        if (c20989316y8 != null) {
            Integer num2 = c20989316y8.LIZ;
            if (num2 != null) {
                jIntValue = num2.intValue();
            } else {
                jIntValue = 0;
            }
            c20987016xl.LJJIIJ(jIntValue);
            Integer num3 = c20989316y8.LIZIZ;
            if (num3 != null) {
                jIntValue2 = num3.intValue();
            } else {
                jIntValue2 = 0;
            }
            c20987016xl.LJJJJ(jIntValue2);
            Integer num4 = c20989316y8.LIZJ;
            if (num4 != null) {
                jIntValue3 = num4.intValue();
            }
            c20987016xl.LJJJIL(jIntValue3);
        }
        List<String> list = this.LJIILLIIL;
        if (list != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
            str3 = strJoinToString$default;
        }
        c20987016xl.LJJIJL(str3);
        return c20987016xl;
    }

    public C20986916xk(int i, long j, long j2, int i2, int i3, String str, String str2, IRoom iRoom, int i4, String str3, int i5, String str4, long j3, int i6, Integer num, int i7, List list, String str5, String str6, String str7, int i8, int i9, long j4, String str8, String str9, String str10, HashMap map, C20989316y8 c20989316y8, int i10) {
        int i11 = i5;
        C20989316y8 c20989316y82 = c20989316y8;
        HashMap map2 = map;
        String clientAttachedInfo = str9;
        String requestID = str8;
        long j5 = j4;
        int i12 = i7;
        int i13 = i8;
        String str11 = str5;
        List list2 = list;
        String openGameAppId = str10;
        String str12 = str7;
        Integer num2 = num;
        int i14 = i6;
        String str13 = str6;
        long j6 = j3;
        int i15 = i9;
        String str14 = str4;
        String str15 = (i10 & 512) != 0 ? "" : str3;
        i11 = (i10 & 1024) != 0 ? 0 : i11;
        str14 = (i10 & 2048) != 0 ? "" : str14;
        j6 = (i10 & 4096) != 0 ? 0L : j6;
        i14 = (i10 & 8192) != 0 ? 0 : i14;
        num2 = (i10 & 16384) != 0 ? null : num2;
        i12 = (32768 & i10) != 0 ? 0 : i12;
        list2 = (65536 & i10) != 0 ? null : list2;
        str11 = (131072 & i10) != 0 ? "" : str11;
        str13 = (262144 & i10) != 0 ? null : str13;
        str12 = (524288 & i10) != 0 ? "" : str12;
        i13 = (1048576 & i10) != 0 ? 0 : i13;
        i15 = (2097152 & i10) != 0 ? 0 : i15;
        j5 = (4194304 & i10) != 0 ? 0L : j5;
        requestID = (8388608 & i10) != 0 ? "" : requestID;
        clientAttachedInfo = (16777216 & i10) != 0 ? "" : clientAttachedInfo;
        openGameAppId = (33554432 & i10) != 0 ? "" : openGameAppId;
        String serverAttachedInfo = (67108864 & i10) == 0 ? null : "";
        map2 = (134217728 & i10) != 0 ? null : map2;
        c20989316y82 = (i10 & 268435456) != 0 ? null : c20989316y82;
        String activityName = str14;
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(requestID, "requestID");
        Intrinsics.checkNotNullParameter(clientAttachedInfo, "clientAttachedInfo");
        Intrinsics.checkNotNullParameter(openGameAppId, "openGameAppId");
        Intrinsics.checkNotNullParameter(serverAttachedInfo, "serverAttachedInfo");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = iRoom;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = str15;
        this.LJIIJ = i11;
        this.LJIIJJI = str14;
        this.LJIIL = j6;
        this.LJIILIIL = i14;
        this.LJIILJJIL = num2;
        this.LJIILL = i12;
        this.LJIILLIIL = list2;
        this.LJIIZILJ = str11;
        this.LJIJ = str13;
        this.LJIJI = str12;
        this.LJIJJ = i13;
        this.LJIJJLI = i15;
        this.LJIL = j5;
        this.LJJ = requestID;
        this.LJJI = clientAttachedInfo;
        this.LJJIFFI = openGameAppId;
        this.LJJII = serverAttachedInfo;
        this.LJJIII = map2;
        this.LJJIIJ = c20989316y82;
    }
}
