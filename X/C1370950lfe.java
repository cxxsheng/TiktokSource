package X;

import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370950lfe {
    public final C693630R2o<Pair<Integer, Integer>> LIZ;
    public final List<Effect> LIZIZ;
    public final List<Effect> LIZJ;
    public final List<RecCoverTitleBean> LIZLLL;
    public final C693630R2o<TextStickerEditText.FillMode> LJ;
    public final C693630R2o<Integer> LJFF;
    public final C693630R2o<Integer> LJI;
    public final C693630R2o<C1371380lgL> LJII;
    public final C693630R2o<Boolean> LJIIIIZZ;
    public final C693630R2o<Boolean> LJIIIZ;
    public final C693630R2o<Integer> LJIIJ;
    public final C693630R2o<Boolean> LJIIJJI;

    public C1370950lfe() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1370950lfe)) {
            return false;
        }
        C1370950lfe c1370950lfe = (C1370950lfe) obj;
        return Intrinsics.areEqual(this.LIZ, c1370950lfe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1370950lfe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1370950lfe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1370950lfe.LIZLLL) && Intrinsics.areEqual(this.LJ, c1370950lfe.LJ) && Intrinsics.areEqual(this.LJFF, c1370950lfe.LJFF) && Intrinsics.areEqual(this.LJI, c1370950lfe.LJI) && Intrinsics.areEqual(this.LJII, c1370950lfe.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1370950lfe.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1370950lfe.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1370950lfe.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1370950lfe.LJIIJJI);
    }

    public final int hashCode() {
        C693630R2o<Pair<Integer, Integer>> c693630R2o = this.LIZ;
        int iHashCode = (c693630R2o == null ? 0 : c693630R2o.hashCode()) * 31;
        List<Effect> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Effect> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<RecCoverTitleBean> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C693630R2o<TextStickerEditText.FillMode> c693630R2o2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        C693630R2o<C1371380lgL> c693630R2o5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c693630R2o5 == null ? 0 : c693630R2o5.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c693630R2o6 == null ? 0 : c693630R2o6.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c693630R2o7 == null ? 0 : c693630R2o7.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c693630R2o8 == null ? 0 : c693630R2o8.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o9 = this.LJIIJJI;
        return iHashCode11 + (c693630R2o9 != null ? c693630R2o9.hashCode() : 0);
    }

    public final String toString() {
        return "NewCoverTextRootState(selectTextTemplate=" + this.LIZ + ", historyTextTemplateList=" + this.LIZIZ + ", textTemplateList=" + this.LIZJ + ", recommendTitleList=" + this.LIZLLL + ", textModel=" + this.LJ + ", textAlign=" + this.LJFF + ", textColor=" + this.LJI + ", textFont=" + this.LJII + ", refreshFont=" + this.LJIIIIZZ + ", forbidFont=" + this.LJIIIZ + ", textTemplatePosition=" + this.LJIIJ + ", keyboardStatusChange=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C1370950lfe(int i) {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1370950lfe(C693630R2o<Pair<Integer, Integer>> c693630R2o, List<Effect> list, List<Effect> list2, List<RecCoverTitleBean> list3, C693630R2o<? extends TextStickerEditText.FillMode> c693630R2o2, C693630R2o<Integer> c693630R2o3, C693630R2o<Integer> c693630R2o4, C693630R2o<? extends C1371380lgL> c693630R2o5, C693630R2o<Boolean> c693630R2o6, C693630R2o<Boolean> c693630R2o7, C693630R2o<Integer> c693630R2o8, C693630R2o<Boolean> c693630R2o9) {
        this.LIZ = c693630R2o;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = c693630R2o2;
        this.LJFF = c693630R2o3;
        this.LJI = c693630R2o4;
        this.LJII = c693630R2o5;
        this.LJIIIIZZ = c693630R2o6;
        this.LJIIIZ = c693630R2o7;
        this.LJIIJ = c693630R2o8;
        this.LJIIJJI = c693630R2o9;
    }

    public static C1370950lfe LIZ(C1370950lfe c1370950lfe, C693630R2o c693630R2o, List list, List list2, List list3, C693630R2o c693630R2o2, C693630R2o c693630R2o3, C693630R2o c693630R2o4, C693630R2o c693630R2o5, C693630R2o c693630R2o6, C693630R2o c693630R2o7, int i) {
        C693630R2o<C1371380lgL> c693630R2o8;
        C693630R2o c693630R2o9 = c693630R2o4;
        C693630R2o c693630R2o10 = c693630R2o3;
        C693630R2o c693630R2o11 = c693630R2o2;
        C693630R2o c693630R2o12 = c693630R2o7;
        List list4 = list3;
        C693630R2o c693630R2o13 = c693630R2o6;
        List list5 = list2;
        C693630R2o c693630R2o14 = c693630R2o5;
        List list6 = list;
        C693630R2o c693630R2o15 = c693630R2o;
        if ((i & 1) != 0) {
            c693630R2o15 = c1370950lfe.LIZ;
        }
        if ((i & 2) != 0) {
            list6 = c1370950lfe.LIZIZ;
        }
        if ((i & 4) != 0) {
            list5 = c1370950lfe.LIZJ;
        }
        if ((i & 8) != 0) {
            list4 = c1370950lfe.LIZLLL;
        }
        if ((i & 16) != 0) {
            c693630R2o11 = c1370950lfe.LJ;
        }
        if ((i & 32) != 0) {
            c693630R2o10 = c1370950lfe.LJFF;
        }
        if ((i & 64) != 0) {
            c693630R2o9 = c1370950lfe.LJI;
        }
        C693630R2o<Boolean> c693630R2o16 = null;
        if ((i & 128) != 0) {
            c693630R2o8 = c1370950lfe.LJII;
        } else {
            c693630R2o8 = null;
        }
        if ((i & 256) != 0) {
            c693630R2o14 = c1370950lfe.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            c693630R2o13 = c1370950lfe.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            c693630R2o12 = c1370950lfe.LJIIJ;
        }
        if ((i & 2048) != 0) {
            c693630R2o16 = c1370950lfe.LJIIJJI;
        }
        c1370950lfe.getClass();
        return new C1370950lfe(c693630R2o15, list6, list5, list4, c693630R2o11, c693630R2o10, c693630R2o9, c693630R2o8, c693630R2o14, c693630R2o13, c693630R2o12, c693630R2o16);
    }
}
