package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920000zxD {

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
        if (!(obj instanceof C1920000zxD)) {
            return false;
        }
        C1920000zxD c1920000zxD = (C1920000zxD) obj;
        return Intrinsics.areEqual(this.LIZ, c1920000zxD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1920000zxD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1920000zxD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1920000zxD.LIZLLL) && Intrinsics.areEqual(this.LJ, c1920000zxD.LJ);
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

    public C1920000zxD() {
        this(null, null, null, null, "");
    }

    public C1920000zxD(List<String> list, List<Float> list2, List<String> list3, List<Float> list4, String str) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
        this.LJ = str;
    }
}
