package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0clj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028760clj {

    @SerializedName("topView")
    public String LIZ;

    @SerializedName("width")
    public int LIZIZ;

    @SerializedName("height")
    public int LIZJ;

    @SerializedName("margins")
    public List<Integer> LIZLLL;

    @SerializedName("hideViews")
    public List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1028760clj)) {
            return false;
        }
        C1028760clj c1028760clj = (C1028760clj) obj;
        return Intrinsics.areEqual(this.LIZ, c1028760clj.LIZ) && this.LIZIZ == c1028760clj.LIZIZ && this.LIZJ == c1028760clj.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1028760clj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1028760clj.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<Integer> list = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingPageDataEntity(topView=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", margins=");
        sb.append(this.LIZLLL);
        sb.append(", hideViews=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1028760clj() {
        this(null, 0, 0, null, null);
    }

    public C1028760clj(String str, int i, int i2, List<Integer> list, List<String> list2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = list;
        this.LJ = list2;
    }
}
