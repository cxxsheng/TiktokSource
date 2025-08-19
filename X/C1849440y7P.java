package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849440y7P {
    public final SessionInfo LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1849440y7P)) {
            return false;
        }
        C1849440y7P c1849440y7P = (C1849440y7P) obj;
        return Intrinsics.areEqual(this.LIZ, c1849440y7P.LIZ) && this.LIZIZ == c1849440y7P.LIZIZ && this.LIZJ == c1849440y7P.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1849440y7P.LIZLLL) && Intrinsics.areEqual(this.LJ, c1849440y7P.LJ) && this.LJFF == c1849440y7P.LJFF && Intrinsics.areEqual(this.LJI, c1849440y7P.LJI) && Intrinsics.areEqual(this.LJII, c1849440y7P.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1849440y7P.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoipParams(sessionInfo=");
        sb.append(this.LIZ);
        sb.append(", enableVideo=");
        sb.append(this.LIZIZ);
        sb.append(", enableAudio=");
        sb.append(this.LIZJ);
        sb.append(", confirmTip=");
        sb.append(this.LIZLLL);
        sb.append(", videoIconUrl=");
        sb.append(this.LJ);
        sb.append(", transparentDialog=");
        sb.append(this.LJFF);
        sb.append(", clickFrom=");
        sb.append(this.LJI);
        sb.append(", enterFrom=");
        sb.append(this.LJII);
        sb.append(", voipType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1849440y7P(SessionInfo sessionInfo, boolean z, boolean z2, String str, String str2, boolean z3, String str3, String str4, String str5, int i) {
        z = (i & 2) != 0 ? true : z;
        z2 = (i & 4) != 0 ? true : z2;
        z3 = (i & 32) != 0 ? false : z3;
        str3 = (i & 64) != 0 ? null : str3;
        str4 = (i & 128) != 0 ? null : str4;
        str5 = (i & 256) != 0 ? null : str5;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = z3;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
    }
}
