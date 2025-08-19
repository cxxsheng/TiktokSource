package X;

import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771820U9h {
    public final C693630R2o<Pair<Boolean, Integer>> LIZ;
    public final C693630R2o<C771720U8x> LIZIZ;
    public final C693630R2o<List<C0U87>> LIZJ;
    public final C693630R2o<Boolean> LIZLLL;
    public final C693630R2o<Pair<Integer, Integer>> LJ;
    public final C693630R2o<Integer> LJFF;
    public final C693630R2o<C0U9H> LJI;
    public final C693630R2o<Integer> LJII;
    public final C693630R2o<Triple<Integer, Integer, Integer>> LJIIIIZZ;
    public final C693630R2o<Integer> LJIIIZ;
    public final C693630R2o<AbstractC771870U9m> LJIIJ;
    public final Boolean LJIIJJI;
    public final C693630R2o<Boolean> LJIIL;
    public final C693630R2o<Boolean> LJIILIIL;
    public final C693630R2o<Boolean> LJIILJJIL;

    public C771820U9h() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C771820U9h)) {
            return false;
        }
        C771820U9h c771820U9h = (C771820U9h) obj;
        return Intrinsics.areEqual(this.LIZ, c771820U9h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c771820U9h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c771820U9h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c771820U9h.LIZLLL) && Intrinsics.areEqual(this.LJ, c771820U9h.LJ) && Intrinsics.areEqual(this.LJFF, c771820U9h.LJFF) && Intrinsics.areEqual(this.LJI, c771820U9h.LJI) && Intrinsics.areEqual(this.LJII, c771820U9h.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c771820U9h.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c771820U9h.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c771820U9h.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c771820U9h.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c771820U9h.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c771820U9h.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c771820U9h.LJIILJJIL);
    }

    public final int hashCode() {
        C693630R2o<Pair<Boolean, Integer>> c693630R2o = this.LIZ;
        int iHashCode = (c693630R2o == null ? 0 : c693630R2o.hashCode()) * 31;
        C693630R2o<C771720U8x> c693630R2o2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        C693630R2o<List<C0U87>> c693630R2o3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        C693630R2o<Pair<Integer, Integer>> c693630R2o5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c693630R2o5 == null ? 0 : c693630R2o5.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c693630R2o6 == null ? 0 : c693630R2o6.hashCode())) * 31;
        C693630R2o<C0U9H> c693630R2o7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c693630R2o7 == null ? 0 : c693630R2o7.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c693630R2o8 == null ? 0 : c693630R2o8.hashCode())) * 31;
        C693630R2o<Triple<Integer, Integer, Integer>> c693630R2o9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c693630R2o9 == null ? 0 : c693630R2o9.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c693630R2o10 == null ? 0 : c693630R2o10.hashCode())) * 31;
        C693630R2o<AbstractC771870U9m> c693630R2o11 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c693630R2o11 == null ? 0 : c693630R2o11.hashCode())) * 31;
        Boolean bool = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o12 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (c693630R2o12 == null ? 0 : c693630R2o12.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o13 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (c693630R2o13 == null ? 0 : c693630R2o13.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o14 = this.LJIILJJIL;
        return iHashCode14 + (c693630R2o14 != null ? c693630R2o14.hashCode() : 0);
    }

    public final String toString() {
        return "TemplateListStates(panelShow=" + this.LIZ + ", data=" + this.LIZIZ + ", packImageList=" + this.LIZJ + ", packListNotify=" + this.LIZLLL + ", packListNotifyWithPosition=" + this.LJ + ", templateDownLoadStatus=" + this.LJFF + ", templateListNotify=" + this.LJI + ", templateListWithoutScroll=" + this.LJII + ", templateListNotifyWithPosition=" + this.LJIIIIZZ + ", scrollToPosition=" + this.LJIIIZ + ", uiStatus=" + this.LJIIJ + ", needShowUseAllBtn=" + this.LJIIJJI + ", useAllStatus=" + this.LJIIL + ", saveBtnStatus=" + this.LJIILIIL + ", topLayoutVisibility=" + this.LJIILJJIL + ')';
    }

    public /* synthetic */ C771820U9h(int i) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C771820U9h(C693630R2o<Pair<Boolean, Integer>> c693630R2o, C693630R2o<C771720U8x> c693630R2o2, C693630R2o<? extends List<C0U87>> c693630R2o3, C693630R2o<Boolean> c693630R2o4, C693630R2o<Pair<Integer, Integer>> c693630R2o5, C693630R2o<Integer> c693630R2o6, C693630R2o<C0U9H> c693630R2o7, C693630R2o<Integer> c693630R2o8, C693630R2o<Triple<Integer, Integer, Integer>> c693630R2o9, C693630R2o<Integer> c693630R2o10, C693630R2o<? extends AbstractC771870U9m> c693630R2o11, Boolean bool, C693630R2o<Boolean> c693630R2o12, C693630R2o<Boolean> c693630R2o13, C693630R2o<Boolean> c693630R2o14) {
        this.LIZ = c693630R2o;
        this.LIZIZ = c693630R2o2;
        this.LIZJ = c693630R2o3;
        this.LIZLLL = c693630R2o4;
        this.LJ = c693630R2o5;
        this.LJFF = c693630R2o6;
        this.LJI = c693630R2o7;
        this.LJII = c693630R2o8;
        this.LJIIIIZZ = c693630R2o9;
        this.LJIIIZ = c693630R2o10;
        this.LJIIJ = c693630R2o11;
        this.LJIIJJI = bool;
        this.LJIIL = c693630R2o12;
        this.LJIILIIL = c693630R2o13;
        this.LJIILJJIL = c693630R2o14;
    }

    public static C771820U9h LIZ(C771820U9h c771820U9h, C693630R2o c693630R2o, C693630R2o c693630R2o2, C693630R2o c693630R2o3, C693630R2o c693630R2o4, C693630R2o c693630R2o5, C693630R2o c693630R2o6, C693630R2o c693630R2o7, C693630R2o c693630R2o8, C693630R2o c693630R2o9, Boolean bool, C693630R2o c693630R2o10, C693630R2o c693630R2o11, C693630R2o c693630R2o12, int i) {
        C693630R2o<Boolean> c693630R2o13;
        C693630R2o c693630R2o14 = c693630R2o12;
        C693630R2o c693630R2o15 = c693630R2o11;
        C693630R2o c693630R2o16 = c693630R2o10;
        Boolean bool2 = bool;
        C693630R2o c693630R2o17 = c693630R2o9;
        C693630R2o c693630R2o18 = c693630R2o5;
        C693630R2o c693630R2o19 = c693630R2o8;
        C693630R2o c693630R2o20 = c693630R2o3;
        C693630R2o c693630R2o21 = c693630R2o4;
        C693630R2o c693630R2o22 = c693630R2o7;
        C693630R2o c693630R2o23 = c693630R2o2;
        C693630R2o c693630R2o24 = c693630R2o6;
        C693630R2o c693630R2o25 = c693630R2o;
        if ((i & 1) != 0) {
            c693630R2o25 = c771820U9h.LIZ;
        }
        if ((i & 2) != 0) {
            c693630R2o23 = c771820U9h.LIZIZ;
        }
        if ((i & 4) != 0) {
            c693630R2o20 = c771820U9h.LIZJ;
        }
        C693630R2o<Integer> c693630R2o26 = null;
        if ((i & 8) != 0) {
            c693630R2o13 = c771820U9h.LIZLLL;
        } else {
            c693630R2o13 = null;
        }
        if ((i & 16) != 0) {
            c693630R2o21 = c771820U9h.LJ;
        }
        if ((i & 32) != 0) {
            c693630R2o26 = c771820U9h.LJFF;
        }
        if ((i & 64) != 0) {
            c693630R2o18 = c771820U9h.LJI;
        }
        if ((i & 128) != 0) {
            c693630R2o24 = c771820U9h.LJII;
        }
        if ((i & 256) != 0) {
            c693630R2o22 = c771820U9h.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            c693630R2o19 = c771820U9h.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            c693630R2o17 = c771820U9h.LJIIJ;
        }
        if ((i & 2048) != 0) {
            bool2 = c771820U9h.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            c693630R2o16 = c771820U9h.LJIIL;
        }
        if ((i & 8192) != 0) {
            c693630R2o15 = c771820U9h.LJIILIIL;
        }
        if ((i & 16384) != 0) {
            c693630R2o14 = c771820U9h.LJIILJJIL;
        }
        c771820U9h.getClass();
        return new C771820U9h(c693630R2o25, c693630R2o23, c693630R2o20, c693630R2o13, c693630R2o21, c693630R2o26, c693630R2o18, c693630R2o24, c693630R2o22, c693630R2o19, c693630R2o17, bool2, c693630R2o16, c693630R2o15, c693630R2o14);
    }
}
