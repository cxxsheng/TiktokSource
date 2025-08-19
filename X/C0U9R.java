package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9R, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9R {
    public final C693630R2o<C771720U8x> LIZ;
    public final C693630R2o<Unit> LIZIZ;
    public final C693630R2o<C0U9H> LIZJ;
    public final Integer LIZLLL;
    public final Pair<Integer, Integer> LJ;
    public final C693630R2o<Unit> LJFF;
    public final boolean LJI;
    public final C693630R2o<Integer> LJII;

    public C0U9R() {
        this(false, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U9R)) {
            return false;
        }
        C0U9R c0u9r = (C0U9R) obj;
        return Intrinsics.areEqual(this.LIZ, c0u9r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0u9r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0u9r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0u9r.LIZLLL) && Intrinsics.areEqual(this.LJ, c0u9r.LJ) && Intrinsics.areEqual(this.LJFF, c0u9r.LJFF) && this.LJI == c0u9r.LJI && Intrinsics.areEqual(this.LJII, c0u9r.LJII);
    }

    public final int hashCode() {
        C693630R2o<C771720U8x> c693630R2o = this.LIZ;
        int iHashCode = (c693630R2o == null ? 0 : c693630R2o.hashCode()) * 31;
        C693630R2o<Unit> c693630R2o2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        C693630R2o<C0U9H> c693630R2o3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Pair<Integer, Integer> pair = this.LJ;
        int iHashCode5 = (iHashCode4 + (pair == null ? 0 : pair.hashCode())) * 31;
        C693630R2o<Unit> c693630R2o4 = this.LJFF;
        int iHashCode6 = (((iHashCode5 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C693630R2o<Integer> c693630R2o5 = this.LJII;
        return iHashCode6 + (c693630R2o5 != null ? c693630R2o5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverTemplateState(tabList=");
        sb.append(this.LIZ);
        sb.append(", showErrorUi=");
        sb.append(this.LIZIZ);
        sb.append(", templateListNotify=");
        sb.append(this.LIZJ);
        sb.append(", tabIndex=");
        sb.append(this.LIZLLL);
        sb.append(", selectTemplate=");
        sb.append(this.LJ);
        sb.append(", updateView=");
        sb.append(this.LJFF);
        sb.append(", isVideoType=");
        sb.append(this.LJI);
        sb.append(", defaultIndex=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0U9R(boolean z, int i) {
        this(null, null, null, null, null, null, (i & 64) != 0 ? false : z, null);
    }

    public C0U9R(C693630R2o<C771720U8x> c693630R2o, C693630R2o<Unit> c693630R2o2, C693630R2o<C0U9H> c693630R2o3, Integer num, Pair<Integer, Integer> pair, C693630R2o<Unit> c693630R2o4, boolean z, C693630R2o<Integer> c693630R2o5) {
        this.LIZ = c693630R2o;
        this.LIZIZ = c693630R2o2;
        this.LIZJ = c693630R2o3;
        this.LIZLLL = num;
        this.LJ = pair;
        this.LJFF = c693630R2o4;
        this.LJI = z;
        this.LJII = c693630R2o5;
    }

    public static C0U9R LIZ(C0U9R c0u9r, C693630R2o c693630R2o, C693630R2o c693630R2o2, C693630R2o c693630R2o3, Integer num, Pair pair, C693630R2o c693630R2o4, C693630R2o c693630R2o5, int i) {
        boolean z;
        C693630R2o c693630R2o6 = c693630R2o5;
        C693630R2o c693630R2o7 = c693630R2o4;
        Pair pair2 = pair;
        Integer num2 = num;
        C693630R2o c693630R2o8 = c693630R2o3;
        C693630R2o c693630R2o9 = c693630R2o2;
        C693630R2o c693630R2o10 = c693630R2o;
        if ((i & 1) != 0) {
            c693630R2o10 = c0u9r.LIZ;
        }
        if ((i & 2) != 0) {
            c693630R2o9 = c0u9r.LIZIZ;
        }
        if ((i & 4) != 0) {
            c693630R2o8 = c0u9r.LIZJ;
        }
        if ((i & 8) != 0) {
            num2 = c0u9r.LIZLLL;
        }
        if ((i & 16) != 0) {
            pair2 = c0u9r.LJ;
        }
        if ((i & 32) != 0) {
            c693630R2o7 = c0u9r.LJFF;
        }
        if ((i & 64) != 0) {
            z = c0u9r.LJI;
        } else {
            z = false;
        }
        if ((i & 128) != 0) {
            c693630R2o6 = c0u9r.LJII;
        }
        c0u9r.getClass();
        return new C0U9R(c693630R2o10, c693630R2o9, c693630R2o8, num2, pair2, c693630R2o7, z, c693630R2o6);
    }
}
