package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919920zx5 {

    @SerializedName("header")
    public String LIZ;

    @SerializedName("texts")
    public List<C01ST> LIZIZ;

    @SerializedName("footer")
    public String LIZJ;

    @SerializedName("number_info")
    public C1919910zx4 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919920zx5)) {
            return false;
        }
        C1919920zx5 c1919920zx5 = (C1919920zx5) obj;
        return Intrinsics.areEqual(this.LIZ, c1919920zx5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919920zx5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919920zx5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1919920zx5.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C01ST> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1919910zx4 c1919910zx4 = this.LIZLLL;
        return iHashCode3 + (c1919910zx4 != null ? c1919910zx4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeContentStruct(header=");
        sb.append(this.LIZ);
        sb.append(", texts=");
        sb.append(this.LIZIZ);
        sb.append(", footer=");
        sb.append(this.LIZJ);
        sb.append(", numberInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1919910zx4 LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C01ST> LIZJ() {
        return this.LIZIZ;
    }

    public C1919920zx5() {
        this("", null, "", null);
    }

    public C1919920zx5(String str, List<C01ST> list, String str2, C1919910zx4 c1919910zx4) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = c1919910zx4;
    }
}
