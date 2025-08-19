package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135710fYE {
    public final C1135880fYV LIZ;
    public final List<C952703hC> LIZIZ;
    public final long LIZJ;
    public InterfaceC1136220fZ3 LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public final String LJI;
    public final List<C1135880fYV> LJII;
    public final C1134380fW5 LJIIIIZZ;

    public C1135710fYE() {
        this(null, null, null, false, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135710fYE)) {
            return false;
        }
        C1135710fYE c1135710fYE = (C1135710fYE) obj;
        return Intrinsics.areEqual(this.LIZ, c1135710fYE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1135710fYE.LIZIZ) && this.LIZJ == c1135710fYE.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1135710fYE.LIZLLL) && this.LJ == c1135710fYE.LJ && this.LJFF == c1135710fYE.LJFF && Intrinsics.areEqual(this.LJI, c1135710fYE.LJI) && Intrinsics.areEqual(this.LJII, c1135710fYE.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1135710fYE.LJIIIIZZ);
    }

    public final int hashCode() {
        C1135880fYV c1135880fYV = this.LIZ;
        int iHashCode = (c1135880fYV == null ? 0 : c1135880fYV.hashCode()) * 31;
        List<C952703hC> list = this.LIZIZ;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        InterfaceC1136220fZ3 interfaceC1136220fZ3 = this.LIZLLL;
        int iHashCode3 = (((((i + (interfaceC1136220fZ3 == null ? 0 : interfaceC1136220fZ3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<C1135880fYV> list2 = this.LJII;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C1134380fW5 c1134380fW5 = this.LJIIIIZZ;
        return iHashCode5 + (c1134380fW5 != null ? c1134380fW5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationData(lottieAnimation=");
        sb.append(this.LIZ);
        sb.append(", nativeAnimation=");
        sb.append(this.LIZIZ);
        sb.append(", customAnimation=");
        sb.append(this.LIZLLL);
        sb.append(", needPlayCompletedAnimation=");
        sb.append(this.LJ);
        sb.append(", needDismissAnimation=");
        sb.append(this.LJFF);
        sb.append(", extraData=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1135710fYE(C1135880fYV c1135880fYV, List list, InterfaceC1136220fZ3 interfaceC1136220fZ3, boolean z, String str, List list2, C1134380fW5 c1134380fW5, int i) {
        boolean z2;
        c1135880fYV = (i & 1) != 0 ? null : c1135880fYV;
        list = (i & 2) != 0 ? null : list;
        interfaceC1136220fZ3 = (i & 8) != 0 ? null : interfaceC1136220fZ3;
        if ((i & 16) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 32) != 0 ? true : z;
        str = (i & 64) != 0 ? null : str;
        list2 = (i & 128) != 0 ? null : list2;
        c1134380fW5 = (i & 256) != 0 ? null : c1134380fW5;
        this.LIZ = c1135880fYV;
        this.LIZIZ = list;
        this.LIZJ = 0L;
        this.LIZLLL = interfaceC1136220fZ3;
        this.LJ = z2;
        this.LJFF = z;
        this.LJI = str;
        this.LJII = list2;
        this.LJIIIIZZ = c1134380fW5;
    }
}
