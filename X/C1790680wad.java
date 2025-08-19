package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790680wad {
    public static final /* synthetic */ int LJIIJ = 0;
    public final String LIZ;
    public final List<String> LIZIZ;
    public final boolean LIZJ;
    public final Map<Object, Object> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final List<C1790480waJ> LJI;
    public final boolean LJII;
    public final AbstractC1790870waw LJIIIIZZ;
    public final String LJIIIZ;

    public C1790680wad() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790680wad)) {
            return false;
        }
        C1790680wad c1790680wad = (C1790680wad) obj;
        return Intrinsics.areEqual(this.LIZ, c1790680wad.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1790680wad.LIZIZ) && this.LIZJ == c1790680wad.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1790680wad.LIZLLL) && this.LJ == c1790680wad.LJ && this.LJFF == c1790680wad.LJFF && Intrinsics.areEqual(this.LJI, c1790680wad.LJI) && this.LJII == c1790680wad.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1790680wad.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1790680wad.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Map<Object, Object> map = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<C1790480waJ> list = this.LJI;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        AbstractC1790870waw abstractC1790870waw = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (abstractC1790870waw == null ? 0 : abstractC1790870waw.hashCode())) * 31;
        String str = this.LJIIIZ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzComponentConfig(id=");
        sb.append(this.LIZ);
        sb.append(", locs=");
        sb.append(this.LIZIZ);
        sb.append(", needsRecord=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", onlyVerifyRegister=");
        sb.append(this.LJ);
        sb.append(", noRecordWhenEmptyDbStrategy=");
        sb.append(this.LJFF);
        sb.append(", pzStrategies=");
        sb.append(this.LJI);
        sb.append(", onlyVerify=");
        sb.append(this.LJII);
        sb.append(", callFrom=");
        sb.append(this.LJIIIIZZ);
        sb.append(", type=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1790680wad(String str, List list, boolean z, Map map, boolean z2, boolean z3, List list2, boolean z4, AbstractC1790870waw abstractC1790870waw, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = map;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = list2;
        this.LJII = z4;
        this.LJIIIIZZ = abstractC1790870waw;
        this.LJIIIZ = str2;
    }
}
