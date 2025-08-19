package X;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859600yNn {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public final Map<String, String> LJIILL;
    public final String LJIILLIIL;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1859600yNn() {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        Object[] objArr7 = 0 == true ? 1 : 0;
        Object[] objArr8 = 0 == true ? 1 : 0;
        Object[] objArr9 = 0 == true ? 1 : 0;
        this((String) null, 0, (int) (0 == true ? 1 : 0), (String) objArr, (String) objArr2, (int) (0 == true ? 1 : 0), (String) objArr3, (boolean) (0 == true ? 1 : 0), (String) objArr4, (String) objArr5, (int) (0 == true ? 1 : 0), (int) (0 == true ? 1 : 0), (String) objArr6, (String) objArr7, (Map) objArr8, (String) objArr9, 131071);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1859600yNn)) {
            return false;
        }
        C1859600yNn c1859600yNn = (C1859600yNn) obj;
        return Intrinsics.areEqual(this.LIZ, c1859600yNn.LIZ) && this.LIZIZ == c1859600yNn.LIZIZ && this.LIZJ == c1859600yNn.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1859600yNn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1859600yNn.LJ) && this.LJFF == c1859600yNn.LJFF && Intrinsics.areEqual(this.LJI, c1859600yNn.LJI) && this.LJII == c1859600yNn.LJII && this.LJIIIIZZ == c1859600yNn.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1859600yNn.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1859600yNn.LJIIJ) && this.LJIIJJI == c1859600yNn.LJIIJJI && this.LJIIL == c1859600yNn.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1859600yNn.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1859600yNn.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1859600yNn.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1859600yNn.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJFF) * 31;
        String str4 = this.LJI;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode6 = (((((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31;
        String str7 = this.LJIILIIL;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILJJIL;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.LJIILL;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        String str9 = this.LJIILLIIL;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        return "ChatCellParams(uid=" + this.LIZ + ", relationTag=" + this.LIZIZ + ", cellOrder=" + this.LIZJ + ", chatType=" + this.LIZLLL + ", conversationId=" + this.LJ + ", showCount=" + this.LJFF + ", cellType=" + this.LJI + ", isFromStrangerBox=" + this.LJII + ", isFoldEver=" + this.LJIIIIZZ + ", toRelationTag=" + this.LJIIIZ + ", fromChatManage=" + this.LJIIJ + ", showType=" + this.LJIIJJI + ", tabName=" + this.LJIIL + ", messagePageFrom=" + this.LJIILIIL + ", dotType=" + this.LJIILJJIL + ", logParams=" + this.LJIILL + ", hintText=" + this.LJIILLIIL + ')';
    }

    public C1859600yNn(String str, int i, int i2, String str2, String str3, int i3, String str4, boolean z, boolean z2, String str5, String str6, int i4, int i5, String str7, String str8, Map<String, String> map, String str9) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = i3;
        this.LJI = str4;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = i4;
        this.LJIIL = i5;
        this.LJIILIIL = str7;
        this.LJIILJJIL = str8;
        this.LJIILL = map;
        this.LJIILLIIL = str9;
    }

    public /* synthetic */ C1859600yNn(String str, int i, int i2, String str2, String str3, int i3, String str4, boolean z, String str5, String str6, int i4, int i5, String str7, String str8, Map map, String str9, int i6) {
        this((i6 & 1) != 0 ? null : str, (i6 & 2) != 0 ? 0 : i, (i6 & 4) != 0 ? 0 : i2, (i6 & 8) != 0 ? null : str2, (i6 & 16) != 0 ? null : str3, (i6 & 32) != 0 ? 0 : i3, (i6 & 64) != 0 ? null : str4, (i6 & 128) != 0 ? false : z, false, (i6 & 512) != 0 ? null : str5, (i6 & 1024) != 0 ? null : str6, (i6 & 2048) != 0 ? 0 : i4, (i6 & 4096) != 0 ? 0 : i5, (i6 & 8192) != 0 ? null : str7, (i6 & 16384) != 0 ? null : str8, (Map<String, String>) ((32768 & i6) != 0 ? null : map), (i6 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0 ? str9 : null);
    }
}
