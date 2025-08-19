package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1960, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1960 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final double LJIIIIZZ;
    public final Map<String, Integer> LJIIIZ;
    public final Aweme LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1960)) {
            return false;
        }
        AnonymousClass1960 anonymousClass1960 = (AnonymousClass1960) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1960.LIZ) && this.LIZIZ == anonymousClass1960.LIZIZ && this.LIZJ == anonymousClass1960.LIZJ && this.LIZLLL == anonymousClass1960.LIZLLL && this.LJ == anonymousClass1960.LJ && this.LJFF == anonymousClass1960.LJFF && this.LJI == anonymousClass1960.LJI && this.LJII == anonymousClass1960.LJII && Double.compare(this.LJIIIIZZ, anonymousClass1960.LJIIIIZZ) == 0 && Intrinsics.areEqual(this.LJIIIZ, anonymousClass1960.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, anonymousClass1960.LJIIJ) && this.LJIIJJI == anonymousClass1960.LJIIJJI && this.LJIIL == anonymousClass1960.LJIIL;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJIIIIZZ);
        int iHashCode2 = (((iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.LJIIIZ.hashCode()) * 31;
        Aweme aweme = this.LJIIJ;
        return ((((iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LJIIJJI) * 31) + this.LJIIL;
    }

    public final String toString() {
        return "ComponentBlockModel(componentName=" + this.LIZ + ", componentWidth=" + this.LIZIZ + ", componentHeight=" + this.LIZJ + ", componentLeft=" + this.LIZLLL + ", componentTop=" + this.LJ + ", leftItemTop=" + this.LJFF + ", bottomItemTop=" + this.LJI + ", minTop=" + this.LJII + ", blockRate=" + this.LJIIIIZZ + ", awemeIntroLayoutHeightMaps=" + this.LJIIIZ + ", aweme=" + this.LJIIJ + ", quickRootHeight=" + this.LJIIJJI + ", quickRootY=" + this.LJIIL + ')';
    }

    public AnonymousClass1960(String componentName, int i, int i2, int i3, int i4, int i5, int i6, int i7, double d, Map<String, Integer> awemeIntroLayoutHeightMaps, Aweme aweme, int i8, int i9) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(awemeIntroLayoutHeightMaps, "awemeIntroLayoutHeightMaps");
        this.LIZ = componentName;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = d;
        this.LJIIIZ = awemeIntroLayoutHeightMaps;
        this.LJIIJ = aweme;
        this.LJIIJJI = i8;
        this.LJIIL = i9;
    }
}
