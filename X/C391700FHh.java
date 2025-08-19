package X;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391700FHh {
    public final C0FHM LIZ;
    public final C391690FHg LIZIZ;
    public final long LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final List<C370530EXw> LJFF;

    public final boolean LIZ() {
        float f = (int) (this.LIZJ >> 32);
        C391690FHg c391690FHg = this.LIZIZ;
        if (f < c391690FHg.LIZLLL || c391690FHg.LIZJ || C0F47.LIZIZ(r3) < this.LIZIZ.LJ) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        return ((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextLayoutResult(layoutInput=");
        sb.append(this.LIZ);
        sb.append(", multiParagraph=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append((Object) C0F47.LIZJ(this.LIZJ));
        sb.append(", firstBaseline=");
        sb.append(this.LIZLLL);
        sb.append(", lastBaseline=");
        sb.append(this.LJ);
        sb.append(", placeholderRects=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZJ(int i) {
        int iLIZ;
        C391690FHg c391690FHg = this.LIZIZ;
        if (i >= c391690FHg.LIZ.LIZ.length()) {
            iLIZ = CollectionsKt__CollectionsKt.getLastIndex(c391690FHg.LJII);
        } else if (i < 0) {
            iLIZ = 0;
        } else {
            iLIZ = C391750FHm.LIZ(i, c391690FHg.LJII);
        }
        C391720FHj c391720FHj = (C391720FHj) ((ArrayList) c391690FHg.LJII).get(iLIZ);
        return c391720FHj.LIZ.LIZJ(c391720FHj.LIZIZ(i)) + c391720FHj.LIZLLL;
    }

    public final int LJ(int i) {
        C391690FHg c391690FHg = this.LIZIZ;
        c391690FHg.LJ(i);
        C391720FHj c391720FHj = (C391720FHj) ((ArrayList) c391690FHg.LJII).get(C391750FHm.LIZIZ(i, c391690FHg.LJII));
        return c391720FHj.LIZ.LIZLLL(i - c391720FHj.LIZLLL) + c391720FHj.LIZIZ;
    }

    public final float LJFF(int i) {
        C391690FHg c391690FHg = this.LIZIZ;
        c391690FHg.LJ(i);
        C391720FHj c391720FHj = (C391720FHj) ((ArrayList) c391690FHg.LJII).get(C391750FHm.LIZIZ(i, c391690FHg.LJII));
        return c391720FHj.LIZ.LIZIZ(i - c391720FHj.LIZLLL) + c391720FHj.LJFF;
    }

    public final ResolvedTextDirection LJI(int i) {
        int iLIZ;
        C391690FHg c391690FHg = this.LIZIZ;
        c391690FHg.LIZLLL(i);
        if (i == c391690FHg.LIZ.LIZ.length()) {
            iLIZ = CollectionsKt__CollectionsKt.getLastIndex(c391690FHg.LJII);
        } else {
            iLIZ = C391750FHm.LIZ(i, c391690FHg.LJII);
        }
        C391720FHj c391720FHj = (C391720FHj) ((ArrayList) c391690FHg.LJII).get(iLIZ);
        return c391720FHj.LIZ.LIZ(c391720FHj.LIZIZ(i));
    }

    public final int LIZLLL(float f) {
        C391690FHg c391690FHg = this.LIZIZ;
        int lastIndex = 0;
        if (f > 0.0f) {
            if (f >= c391690FHg.LJ) {
                lastIndex = CollectionsKt__CollectionsKt.getLastIndex(c391690FHg.LJII);
            } else {
                ArrayList arrayList = (ArrayList) c391690FHg.LJII;
                int size = arrayList.size() - 1;
                int i = 0;
                while (true) {
                    if (i <= size) {
                        lastIndex = (i + size) >>> 1;
                        C391720FHj c391720FHj = (C391720FHj) arrayList.get(lastIndex);
                        if (c391720FHj.LJFF > f) {
                            size = lastIndex - 1;
                        } else {
                            if (c391720FHj.LJI > f) {
                                break;
                            }
                            i = lastIndex + 1;
                        }
                    } else {
                        lastIndex = -(i + 1);
                        break;
                    }
                }
            }
        }
        C391720FHj c391720FHj2 = (C391720FHj) ((ArrayList) c391690FHg.LJII).get(lastIndex);
        if (c391720FHj2.LIZJ - c391720FHj2.LIZIZ == 0) {
            return c391720FHj2.LIZLLL;
        }
        return c391720FHj2.LIZ.LJIIJ(f - c391720FHj2.LJFF) + c391720FHj2.LIZLLL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C391700FHh)) {
            return false;
        }
        C391700FHh c391700FHh = (C391700FHh) obj;
        if (Intrinsics.areEqual(this.LIZ, c391700FHh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c391700FHh.LIZIZ) && C0F47.LIZ(this.LIZJ, c391700FHh.LIZJ) && this.LIZLLL == c391700FHh.LIZLLL && this.LJ == c391700FHh.LJ && Intrinsics.areEqual(this.LJFF, c391700FHh.LJFF)) {
            return true;
        }
        return false;
    }

    public final int LIZIZ(int i, boolean z) {
        C391690FHg c391690FHg = this.LIZIZ;
        c391690FHg.LJ(i);
        C391720FHj c391720FHj = (C391720FHj) ((ArrayList) c391690FHg.LJII).get(C391750FHm.LIZIZ(i, c391690FHg.LJII));
        return c391720FHj.LIZ.LJIIIZ(i - c391720FHj.LIZLLL, z) + c391720FHj.LIZIZ;
    }

    public C391700FHh(C0FHM c0fhm, C391690FHg c391690FHg, long j) {
        float fLJIIIIZZ;
        this.LIZ = c0fhm;
        this.LIZIZ = c391690FHg;
        this.LIZJ = j;
        float fLJFF = 0.0f;
        if (((ArrayList) c391690FHg.LJII).isEmpty()) {
            fLJIIIIZZ = 0.0f;
        } else {
            fLJIIIIZZ = ((C391720FHj) ((ArrayList) c391690FHg.LJII).get(0)).LIZ.LJIIIIZZ();
        }
        this.LIZLLL = fLJIIIIZZ;
        if (!((ArrayList) c391690FHg.LJII).isEmpty()) {
            C391720FHj c391720FHj = (C391720FHj) CollectionsKt___CollectionsKt.last((List) c391690FHg.LJII);
            fLJFF = c391720FHj.LIZ.LJFF() + c391720FHj.LJFF;
        }
        this.LJ = fLJFF;
        this.LJFF = c391690FHg.LJI;
    }
}
