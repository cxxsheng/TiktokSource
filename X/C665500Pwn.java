package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665500Pwn extends C0PWU {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final IImageModel LJIIIZ;
    public final List<Integer> LJIIJ;
    public final ILinkmicPlayModeStarWishConfig LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C665500Pwn)) {
            return false;
        }
        C665500Pwn c665500Pwn = (C665500Pwn) obj;
        return Intrinsics.areEqual(this.LIZ, c665500Pwn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c665500Pwn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c665500Pwn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c665500Pwn.LIZLLL) && Intrinsics.areEqual(this.LJ, c665500Pwn.LJ) && this.LJFF == c665500Pwn.LJFF && Intrinsics.areEqual(this.LJI, c665500Pwn.LJI) && Intrinsics.areEqual(this.LJII, c665500Pwn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c665500Pwn.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c665500Pwn.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c665500Pwn.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c665500Pwn.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        IImageModel iImageModel = this.LJIIIZ;
        int iHashCode9 = (((iHashCode8 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + this.LJIIJ.hashCode()) * 31;
        ILinkmicPlayModeStarWishConfig iLinkmicPlayModeStarWishConfig = this.LJIIJJI;
        return iHashCode9 + (iLinkmicPlayModeStarWishConfig != null ? iLinkmicPlayModeStarWishConfig.hashCode() : 0);
    }

    public final String toString() {
        return "LinkmicDecoration(name=" + this.LIZ + ", playValueIcon=" + this.LIZIZ + ", linkmicDynamicEffect=" + this.LIZJ + ", beautyEffectId=" + this.LIZLLL + ", linkmicStaticEffect=" + this.LJ + ", showFlymicEffect=" + this.LJFF + ", valueBgColor=" + this.LJI + ", valueNumberColor=" + this.LJII + ", sponsorBgColor=" + this.LJIIIIZZ + ", honorIcon=" + this.LJIIIZ + ", playMode=" + this.LJIIJ + ", starWishConfig=" + this.LJIIJJI + ')';
    }

    public C665500Pwn(String str, String str2, String str3, String str4, String str5, boolean z, String str6, String str7, String str8, IImageModel iImageModel, List<Integer> playMode, ILinkmicPlayModeStarWishConfig iLinkmicPlayModeStarWishConfig) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = z;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = iImageModel;
        this.LJIIJ = playMode;
        this.LJIIJJI = iLinkmicPlayModeStarWishConfig;
    }
}
