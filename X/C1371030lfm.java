package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371030lfm {
    public final List<RecCoverTitleBean> LIZ;
    public final List<Effect> LIZIZ;
    public final C693630R2o<Boolean> LIZJ;
    public final String LIZLLL;
    public final C693630R2o<Integer> LJ;
    public final C693630R2o<TextStickerEditText.FillMode> LJFF;
    public final C693630R2o<Integer> LJI;
    public final C693630R2o<Integer> LJII;
    public final C693630R2o<Boolean> LJIIIIZZ;

    public C1371030lfm() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1371030lfm)) {
            return false;
        }
        C1371030lfm c1371030lfm = (C1371030lfm) obj;
        return Intrinsics.areEqual(this.LIZ, c1371030lfm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1371030lfm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1371030lfm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1371030lfm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1371030lfm.LJ) && Intrinsics.areEqual(this.LJFF, c1371030lfm.LJFF) && Intrinsics.areEqual(this.LJI, c1371030lfm.LJI) && Intrinsics.areEqual(this.LJII, c1371030lfm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1371030lfm.LJIIIIZZ);
    }

    public final int hashCode() {
        List<RecCoverTitleBean> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Effect> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        C693630R2o<TextStickerEditText.FillMode> c693630R2o3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c693630R2o4 == null ? 0 : c693630R2o4.hashCode())) * 31;
        C693630R2o<Integer> c693630R2o5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c693630R2o5 == null ? 0 : c693630R2o5.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o6 = this.LJIIIIZZ;
        return iHashCode8 + (c693630R2o6 != null ? c693630R2o6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverTextRootState(recommendTitleList=");
        sb.append(this.LIZ);
        sb.append(", textTemplateList=");
        sb.append(this.LIZIZ);
        sb.append(", keyboardStatusChange=");
        sb.append(this.LIZJ);
        sb.append(", templateDefaultString=");
        sb.append(this.LIZLLL);
        sb.append(", textTemplatePosition=");
        sb.append(this.LJ);
        sb.append(", textModel=");
        sb.append(this.LJFF);
        sb.append(", textAlign=");
        sb.append(this.LJI);
        sb.append(", textColor=");
        sb.append(this.LJII);
        sb.append(", refreshFontTab=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1371030lfm(int i) {
        this(null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1371030lfm(List<RecCoverTitleBean> list, List<? extends Effect> list2, C693630R2o<Boolean> c693630R2o, String str, C693630R2o<Integer> c693630R2o2, C693630R2o<? extends TextStickerEditText.FillMode> c693630R2o3, C693630R2o<Integer> c693630R2o4, C693630R2o<Integer> c693630R2o5, C693630R2o<Boolean> c693630R2o6) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c693630R2o;
        this.LIZLLL = str;
        this.LJ = c693630R2o2;
        this.LJFF = c693630R2o3;
        this.LJI = c693630R2o4;
        this.LJII = c693630R2o5;
        this.LJIIIIZZ = c693630R2o6;
    }

    public static C1371030lfm LIZ(C1371030lfm c1371030lfm, List list, C693630R2o c693630R2o, C693630R2o c693630R2o2, C693630R2o c693630R2o3, C693630R2o c693630R2o4, C693630R2o c693630R2o5, C693630R2o c693630R2o6, int i) {
        List<RecCoverTitleBean> list2;
        C693630R2o c693630R2o7 = c693630R2o6;
        C693630R2o c693630R2o8 = c693630R2o5;
        C693630R2o c693630R2o9 = c693630R2o2;
        C693630R2o c693630R2o10 = c693630R2o4;
        C693630R2o c693630R2o11 = c693630R2o;
        C693630R2o c693630R2o12 = c693630R2o3;
        List list3 = list;
        String str = null;
        if ((i & 1) != 0) {
            list2 = c1371030lfm.LIZ;
        } else {
            list2 = null;
        }
        if ((i & 2) != 0) {
            list3 = c1371030lfm.LIZIZ;
        }
        if ((i & 4) != 0) {
            c693630R2o11 = c1371030lfm.LIZJ;
        }
        if ((i & 8) != 0) {
            str = c1371030lfm.LIZLLL;
        }
        if ((i & 16) != 0) {
            c693630R2o9 = c1371030lfm.LJ;
        }
        if ((i & 32) != 0) {
            c693630R2o12 = c1371030lfm.LJFF;
        }
        if ((i & 64) != 0) {
            c693630R2o10 = c1371030lfm.LJI;
        }
        if ((i & 128) != 0) {
            c693630R2o8 = c1371030lfm.LJII;
        }
        if ((i & 256) != 0) {
            c693630R2o7 = c1371030lfm.LJIIIIZZ;
        }
        c1371030lfm.getClass();
        return new C1371030lfm(list2, list3, c693630R2o11, str, c693630R2o9, c693630R2o12, c693630R2o10, c693630R2o8, c693630R2o7);
    }
}
