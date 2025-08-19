package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919990zxC {

    @SerializedName("border_colors")
    public final List<String> LIZ;

    @SerializedName("border_locations")
    public final List<Float> LIZIZ;

    @SerializedName("colors")
    public final List<String> LIZJ;

    @SerializedName("locations")
    public final List<Float> LIZLLL;

    @SerializedName("url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919990zxC)) {
            return false;
        }
        C1919990zxC c1919990zxC = (C1919990zxC) obj;
        return Intrinsics.areEqual(this.LIZ, c1919990zxC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919990zxC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919990zxC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1919990zxC.LIZLLL) && Intrinsics.areEqual(this.LJ, c1919990zxC.LJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Float> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Float> list4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtmosphereBackground(borderColors=");
        sb.append(this.LIZ);
        sb.append(", borderLocations=");
        sb.append(this.LIZIZ);
        sb.append(", colors=");
        sb.append(this.LIZJ);
        sb.append(", locations=");
        sb.append(this.LIZLLL);
        sb.append(", url=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<Float> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public C1919990zxC() {
        this(null, null, null, null, "");
    }

    public C1919990zxC(List<String> list, List<Float> list2, List<String> list3, List<Float> list4, String str) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
        this.LJ = str;
    }
}
