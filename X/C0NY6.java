package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NY6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NY6 {

    @SerializedName("data")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("module_url")
    public final String LIZJ;

    @SerializedName("container_type")
    public final int LIZLLL;

    @SerializedName("component_type")
    public final int LJ;

    @SerializedName("rules")
    public final List<C0NZL> LJFF;

    @SerializedName("cover_bottom_tab")
    public boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NY6)) {
            return false;
        }
        C0NY6 c0ny6 = (C0NY6) obj;
        return Intrinsics.areEqual(this.LIZ, c0ny6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ny6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ny6.LIZJ) && this.LIZLLL == c0ny6.LIZLLL && this.LJ == c0ny6.LJ && Intrinsics.areEqual(this.LJFF, c0ny6.LJFF) && this.LJI == c0ny6.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        List<C0NZL> list = this.LJFF;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHybridComponentDTO(data=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", moduleUrl=");
        sb.append(this.LIZJ);
        sb.append(", containerType=");
        sb.append(this.LIZLLL);
        sb.append(", componentType=");
        sb.append(this.LJ);
        sb.append(", rules=");
        sb.append(this.LJFF);
        sb.append(", coverBottomTab=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final List<C0NZL> LJFF() {
        return this.LJFF;
    }

    public C0NY6() {
        this("", "", "", 0, 0, null, false);
    }

    public C0NY6(String str, String name, String str2, int i, int i2, List<C0NZL> list, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = str;
        this.LIZIZ = name;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = list;
        this.LJI = z;
    }
}
