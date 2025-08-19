package X;

import cn.everphoto.model.EpTemplate;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757000Tfz {
    public final boolean LIZ;
    public final EpTemplate LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C757000Tfz)) {
            return false;
        }
        C757000Tfz c757000Tfz = (C757000Tfz) obj;
        return this.LIZ == c757000Tfz.LIZ && Intrinsics.areEqual(this.LIZIZ, c757000Tfz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c757000Tfz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c757000Tfz.LIZLLL) && this.LJ == c757000Tfz.LJ && this.LJFF == c757000Tfz.LJFF && Intrinsics.areEqual(this.LJI, c757000Tfz.LJI);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        EpTemplate epTemplate = this.LIZIZ;
        int iHashCode = (i + (epTemplate == null ? 0 : epTemplate.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateDataWrapper(isNoneTemplate=");
        sb.append(this.LIZ);
        sb.append(", epTemplate=");
        sb.append(this.LIZIZ);
        sb.append(", originTextList=");
        sb.append(this.LIZJ);
        sb.append(", lastTextList=");
        sb.append(this.LIZLLL);
        sb.append(", templateWidth=");
        sb.append(this.LJ);
        sb.append(", templateHeight=");
        sb.append(this.LJFF);
        sb.append(", templateAspectRatio=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C757000Tfz(boolean z, EpTemplate epTemplate, List<String> list, List<String> list2, int i, int i2, String str) {
        this.LIZ = z;
        this.LIZIZ = epTemplate;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = str;
    }
}
