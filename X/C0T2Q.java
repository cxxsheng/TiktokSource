package X;

import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T2Q, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T2Q {
    public final List<C740630Sug> LIZ;
    public final C693630R2o<C740630Sug> LIZIZ;
    public final C693630R2o<TextStickerEditText.FillMode> LIZJ;
    public final C693630R2o<Integer> LIZLLL;
    public final C693630R2o<Integer> LJ;
    public final C693630R2o<Pair<Integer, Integer>> LJFF;
    public final Integer LJI;
    public final C693630R2o<Boolean> LJII;
    public final C693630R2o<Boolean> LJIIIIZZ;
    public final C693630R2o<Integer> LJIIIZ;
    public final Boolean LJIIJ;
    public final C693630R2o<Boolean> LJIIJJI;
    public final C693630R2o<Boolean> LJIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0T2Q() {
        this(null, 0 == true ? 1 : 0, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0T2Q)) {
            return false;
        }
        C0T2Q c0t2q = (C0T2Q) obj;
        return Intrinsics.areEqual(this.LIZ, c0t2q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0t2q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0t2q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0t2q.LIZLLL) && Intrinsics.areEqual(this.LJ, c0t2q.LJ) && Intrinsics.areEqual(this.LJFF, c0t2q.LJFF) && Intrinsics.areEqual(this.LJI, c0t2q.LJI) && Intrinsics.areEqual(this.LJII, c0t2q.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0t2q.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0t2q.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0t2q.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0t2q.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0t2q.LJIIL);
    }

    public final int hashCode() {
        List<C740630Sug> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C693630R2o<C740630Sug> c693630R2o = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<TextStickerEditText.FillMode> c693630R2o2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        C693630R2o<Pair<Integer, Integer>> c693630R2o5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c693630R2o5 == null ? 0 : c693630R2o5.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c693630R2o6 == null ? 0 : c693630R2o6.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c693630R2o7 == null ? 0 : c693630R2o7.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c693630R2o8 == null ? 0 : c693630R2o8.hashCode())) * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o9 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c693630R2o9 == null ? 0 : c693630R2o9.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o10 = this.LJIIL;
        return iHashCode12 + (c693630R2o10 != null ? c693630R2o10.hashCode() : 0);
    }

    public final String toString() {
        return "EditTextPanelBottomAreaState(textTemplateTabList=" + this.LIZ + ", textTemplateTabNotifyEvent=" + this.LIZIZ + ", textModel=" + this.LIZJ + ", textAlign=" + this.LIZLLL + ", textColor=" + this.LJ + ", textTemplatePosition=" + this.LJFF + ", textPanelAreaHeight=" + this.LJI + ", onKeyBoardStatusChange=" + this.LJII + ", refreshFontTab=" + this.LJIIIIZZ + ", switchTab=" + this.LJIIIZ + ", showTextScalePreviewInput=" + this.LJIIJ + ", hideAllTab=" + this.LJIIJJI + ", videoTemplateTextInit=" + this.LJIIL + ')';
    }

    public final C693630R2o<Boolean> LIZIZ() {
        return this.LJIIJJI;
    }

    public /* synthetic */ C0T2Q(Integer num, Boolean bool, int i) {
        this(null, null, null, null, null, null, (i & 64) != 0 ? null : num, null, null, null, (i & 1024) != 0 ? null : bool, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0T2Q(List<C740630Sug> list, C693630R2o<C740630Sug> c693630R2o, C693630R2o<? extends TextStickerEditText.FillMode> c693630R2o2, C693630R2o<Integer> c693630R2o3, C693630R2o<Integer> c693630R2o4, C693630R2o<Pair<Integer, Integer>> c693630R2o5, Integer num, C693630R2o<Boolean> c693630R2o6, C693630R2o<Boolean> c693630R2o7, C693630R2o<Integer> c693630R2o8, Boolean bool, C693630R2o<Boolean> c693630R2o9, C693630R2o<Boolean> c693630R2o10) {
        this.LIZ = list;
        this.LIZIZ = c693630R2o;
        this.LIZJ = c693630R2o2;
        this.LIZLLL = c693630R2o3;
        this.LJ = c693630R2o4;
        this.LJFF = c693630R2o5;
        this.LJI = num;
        this.LJII = c693630R2o6;
        this.LJIIIIZZ = c693630R2o7;
        this.LJIIIZ = c693630R2o8;
        this.LJIIJ = bool;
        this.LJIIJJI = c693630R2o9;
        this.LJIIL = c693630R2o10;
    }

    public static C0T2Q LIZ(C0T2Q c0t2q, List list, C693630R2o c693630R2o, C693630R2o c693630R2o2, C693630R2o c693630R2o3, C693630R2o c693630R2o4, C693630R2o c693630R2o5, Integer num, C693630R2o c693630R2o6, C693630R2o c693630R2o7, C693630R2o c693630R2o8, Boolean bool, C693630R2o c693630R2o9, C693630R2o c693630R2o10, int i) {
        C693630R2o c693630R2o11 = c693630R2o10;
        C693630R2o c693630R2o12 = c693630R2o9;
        Boolean bool2 = bool;
        C693630R2o c693630R2o13 = c693630R2o8;
        C693630R2o c693630R2o14 = c693630R2o7;
        C693630R2o c693630R2o15 = c693630R2o6;
        Integer num2 = num;
        C693630R2o c693630R2o16 = c693630R2o5;
        C693630R2o c693630R2o17 = c693630R2o4;
        C693630R2o c693630R2o18 = c693630R2o3;
        C693630R2o c693630R2o19 = c693630R2o2;
        C693630R2o c693630R2o20 = c693630R2o;
        List list2 = list;
        if ((i & 1) != 0) {
            list2 = c0t2q.LIZ;
        }
        if ((i & 2) != 0) {
            c693630R2o20 = c0t2q.LIZIZ;
        }
        if ((i & 4) != 0) {
            c693630R2o19 = c0t2q.LIZJ;
        }
        if ((i & 8) != 0) {
            c693630R2o18 = c0t2q.LIZLLL;
        }
        if ((i & 16) != 0) {
            c693630R2o17 = c0t2q.LJ;
        }
        if ((i & 32) != 0) {
            c693630R2o16 = c0t2q.LJFF;
        }
        if ((i & 64) != 0) {
            num2 = c0t2q.LJI;
        }
        if ((i & 128) != 0) {
            c693630R2o15 = c0t2q.LJII;
        }
        if ((i & 256) != 0) {
            c693630R2o14 = c0t2q.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            c693630R2o13 = c0t2q.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            bool2 = c0t2q.LJIIJ;
        }
        if ((i & 2048) != 0) {
            c693630R2o12 = c0t2q.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            c693630R2o11 = c0t2q.LJIIL;
        }
        c0t2q.getClass();
        return new C0T2Q(list2, c693630R2o20, c693630R2o19, c693630R2o18, c693630R2o17, c693630R2o16, num2, c693630R2o15, c693630R2o14, c693630R2o13, bool2, c693630R2o12, c693630R2o11);
    }
}
