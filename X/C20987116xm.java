package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20987116xm {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final Integer LJIIIIZZ;
    public final C20941516qQ LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final C20989316y8 LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20987116xm)) {
            return false;
        }
        C20987116xm c20987116xm = (C20987116xm) obj;
        return this.LIZ == c20987116xm.LIZ && this.LIZIZ == c20987116xm.LIZIZ && this.LIZJ == c20987116xm.LIZJ && this.LIZLLL == c20987116xm.LIZLLL && this.LJ == c20987116xm.LJ && Intrinsics.areEqual(this.LJFF, c20987116xm.LJFF) && Intrinsics.areEqual(this.LJI, c20987116xm.LJI) && Intrinsics.areEqual(this.LJII, c20987116xm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20987116xm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20987116xm.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20987116xm.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20987116xm.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c20987116xm.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c20987116xm.LJIILIIL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i3 = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        String str3 = this.LJIIJ;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIIJJI.hashCode()) * 31;
        String str4 = this.LJIIL;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C20989316y8 c20989316y8 = this.LJIILIIL;
        return iHashCode6 + (c20989316y8 != null ? c20989316y8.hashCode() : 0);
    }

    public final String toString() {
        return "ReplyParams(scene=" + this.LIZ + ", bizType=" + this.LIZIZ + ", channelId=" + this.LIZJ + ", roomId=" + this.LIZLLL + ", replyStats=" + this.LJ + ", inviteUserId=" + this.LJFF + ", secInviteUserId=" + this.LJI + ", auto=" + this.LJII + ", multiPkMode=" + this.LJIIIIZZ + ", anchorParams=" + this.LJIIIZ + ", clientAttachInfoStr=" + this.LJIIJ + ", gameAppId=" + this.LJIIJJI + ", battleAttachedInfoStr=" + this.LJIIL + ", streamInfoParams=" + this.LJIILIIL + ')';
    }

    public final C20987216xn LIZ() {
        long jLongValue;
        int iIntValue;
        long jIntValue;
        long jIntValue2;
        Integer num;
        Integer num2;
        Integer num3;
        Long longOrNull;
        C20987216xn c20987216xn = new C20987216xn();
        c20987216xn.LJIIZILJ(this.LIZJ);
        c20987216xn.LJJ(this.LJ);
        c20987216xn.LJJII(this.LIZLLL);
        c20987216xn.LJIILLIIL(this.LIZIZ);
        String str = this.LJFF;
        long jIntValue3 = 0;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c20987216xn.LJIJI(jLongValue);
        String str2 = this.LJI;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        c20987216xn.LJJIIJ(str2);
        c20987216xn.LJJIII(this.LIZ);
        Integer num4 = this.LJIIIIZZ;
        if (num4 != null) {
            iIntValue = num4.intValue();
        } else {
            iIntValue = 0;
        }
        c20987216xn.LJIJJLI(iIntValue);
        c20987216xn.LJJIIJZLJL(this.LJIIIZ.LJIIIIZZ);
        c20987216xn.LJIJJ(this.LJIIIZ.LIZ);
        String str4 = this.LJIIJ;
        if (str4 != null) {
            str3 = str4;
        }
        c20987216xn.LJIJ(str3);
        c20987216xn.LJIL(this.LJIIJJI);
        C20989316y8 c20989316y8 = this.LJIILIIL;
        if (c20989316y8 != null && (num3 = c20989316y8.LIZ) != null) {
            jIntValue = num3.intValue();
        } else {
            jIntValue = 0;
        }
        c20987216xn.LJIILL(jIntValue);
        C20989316y8 c20989316y82 = this.LJIILIIL;
        if (c20989316y82 != null && (num2 = c20989316y82.LIZIZ) != null) {
            jIntValue2 = num2.intValue();
        } else {
            jIntValue2 = 0;
        }
        c20987216xn.LJJIFFI(jIntValue2);
        C20989316y8 c20989316y83 = this.LJIILIIL;
        if (c20989316y83 != null && (num = c20989316y83.LIZJ) != null) {
            jIntValue3 = num.intValue();
        }
        c20987216xn.LJJI(jIntValue3);
        return c20987216xn;
    }

    public C20987116xm(int i, int i2, long j, long j2, int i3, String str, String str2, Boolean bool, Integer num, C20941516qQ anchorParams, String str3, String gameAppId, String str4, C20989316y8 c20989316y8) {
        Intrinsics.checkNotNullParameter(anchorParams, "anchorParams");
        Intrinsics.checkNotNullParameter(gameAppId, "gameAppId");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = i3;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = bool;
        this.LJIIIIZZ = num;
        this.LJIIIZ = anchorParams;
        this.LJIIJ = str3;
        this.LJIIJJI = gameAppId;
        this.LJIIL = str4;
        this.LJIILIIL = c20989316y8;
    }

    public /* synthetic */ C20987116xm(int i, int i2, long j, long j2, int i3, String str, String str2, Boolean bool, Integer num, C20941516qQ c20941516qQ, String str3, String str4, String str5, C20989316y8 c20989316y8, int i4) {
        this(i, i2, j, j2, i3, str, str2, (i4 & 128) != 0 ? null : bool, (i4 & 256) != 0 ? null : num, (i4 & 512) != 0 ? new C20941516qQ(0, 0, 0, null, false, false, false, null, 0, null, null, null, 4095) : c20941516qQ, (i4 & 1024) != 0 ? null : str3, (i4 & 2048) != 0 ? "" : str4, (i4 & 4096) != 0 ? null : str5, (i4 & 8192) == 0 ? c20989316y8 : null);
    }
}
