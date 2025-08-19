package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHM, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FHM {
    public final C391850FHw LIZ;
    public final C0FI8 LIZIZ;
    public final List<C391860FHx<C0FIF>> LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final InterfaceC371120Ea3 LJI;
    public final LayoutDirection LJII;
    public final InterfaceC376370EiW LJIIIIZZ;
    public final long LJIIIZ;

    public C0FHM() {
        throw null;
    }

    public final int hashCode() {
        int i;
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        if (this.LJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int iHashCode2 = (((((((((iHashCode + i) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        long j = this.LJIIIZ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextLayoutInput(text=");
        sb.append((Object) this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", placeholders=");
        sb.append(this.LIZJ);
        sb.append(", maxLines=");
        sb.append(this.LIZLLL);
        sb.append(", softWrap=");
        sb.append(this.LJ);
        sb.append(", overflow=");
        sb.append((Object) C0FHW.LIZ(this.LJFF));
        sb.append(", density=");
        sb.append(this.LJI);
        sb.append(", layoutDirection=");
        sb.append(this.LJII);
        sb.append(", fontFamilyResolver=");
        sb.append(this.LJIIIIZZ);
        sb.append(", constraints=");
        sb.append((Object) C0F43.LJIIJ(this.LJIIIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FHM)) {
            return false;
        }
        C0FHM c0fhm = (C0FHM) obj;
        if (Intrinsics.areEqual(this.LIZ, c0fhm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fhm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0fhm.LIZJ) && this.LIZLLL == c0fhm.LIZLLL && this.LJ == c0fhm.LJ && this.LJFF == c0fhm.LJFF && Intrinsics.areEqual(this.LJI, c0fhm.LJI) && this.LJII == c0fhm.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0fhm.LJIIIIZZ) && C0F43.LIZIZ(this.LJIIIZ, c0fhm.LJIIIZ)) {
            return true;
        }
        return false;
    }

    public C0FHM(C391850FHw c391850FHw, C0FI8 c0fi8, List list, int i, boolean z, int i2, InterfaceC371120Ea3 interfaceC371120Ea3, LayoutDirection layoutDirection, InterfaceC376370EiW interfaceC376370EiW, long j) {
        this.LIZ = c391850FHw;
        this.LIZIZ = c0fi8;
        this.LIZJ = list;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = i2;
        this.LJI = interfaceC371120Ea3;
        this.LJII = layoutDirection;
        this.LJIIIIZZ = interfaceC376370EiW;
        this.LJIIIZ = j;
    }
}
