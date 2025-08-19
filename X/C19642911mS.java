package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11mS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19642911mS implements InterfaceC19626311jm {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Boolean LJI;
    public final String LJII;
    public final Boolean LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19642911mS() {
        this((String) null, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19642911mS)) {
            return false;
        }
        C19642911mS c19642911mS = (C19642911mS) obj;
        return Intrinsics.areEqual(this.LIZ, c19642911mS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19642911mS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19642911mS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19642911mS.LIZLLL) && Intrinsics.areEqual(this.LJ, c19642911mS.LJ) && Intrinsics.areEqual(this.LJFF, c19642911mS.LJFF) && Intrinsics.areEqual(this.LJI, c19642911mS.LJI) && Intrinsics.areEqual(this.LJII, c19642911mS.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19642911mS.LJIIIIZZ);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool2 = this.LJIIIIZZ;
        return iHashCode8 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamPlayEntranceState(icon=");
        sb.append(this.LIZ);
        sb.append(", subIcon=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", buttonText=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", layerVisible=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(", needRepeatExposure=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19642911mS(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, Boolean bool2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = bool;
        this.LJII = str7;
        this.LJIIIIZZ = bool2;
    }

    public /* synthetic */ C19642911mS(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? Boolean.TRUE : bool, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? Boolean.FALSE : null);
    }
}
