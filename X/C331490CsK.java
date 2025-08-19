package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331490CsK {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("start_index")
    public final int LIZIZ;

    @SerializedName("label_list")
    public final List<String> LIZJ;

    @SerializedName("total_count")
    public final int LIZLLL;

    @SerializedName("track_meta")
    public final Map<String, Object> LJ;
    public Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C331490CsK)) {
            return false;
        }
        C331490CsK c331490CsK = (C331490CsK) obj;
        return Intrinsics.areEqual(this.LIZ, c331490CsK.LIZ) && this.LIZIZ == c331490CsK.LIZIZ && Intrinsics.areEqual(this.LIZJ, c331490CsK.LIZJ) && this.LIZLLL == c331490CsK.LIZLLL && Intrinsics.areEqual(this.LJ, c331490CsK.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL) * 31;
        Map<String, Object> map = this.LJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderTab(name=");
        sb.append(this.LIZ);
        sb.append(", startIndex=");
        sb.append(this.LIZIZ);
        sb.append(", labelList=");
        sb.append(this.LIZJ);
        sb.append(", totalCount=");
        sb.append(this.LIZLLL);
        sb.append(", trackMeta=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final Map<String, Object> LJII() {
        return this.LJ;
    }

    public final String LJFF() {
        Object obj;
        Map<String, Object> map = this.LJ;
        if (map != null) {
            obj = map.get("images_tab_name");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public final boolean LIZ(int i) {
        int i2 = this.LIZIZ;
        if (i2 <= i && i < i2 + this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final String LIZIZ(int i) {
        String str;
        List<String> list = this.LIZJ;
        if (list == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i - this.LIZIZ)) == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    public C331490CsK(String str, int i, List<String> list, int i2, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = i2;
        this.LJ = map;
    }
}
