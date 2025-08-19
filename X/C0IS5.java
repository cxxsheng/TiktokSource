package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IS5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IS5 {

    @SerializedName("scene_list")
    public final List<String> LIZ;

    @SerializedName("position_list")
    public final List<String> LIZIZ;

    @SerializedName("location_list")
    public final List<String> LIZJ;

    @SerializedName("used_day")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0IS5)) {
            return false;
        }
        C0IS5 c0is5 = (C0IS5) obj;
        return Intrinsics.areEqual(this.LIZ, c0is5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0is5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0is5.LIZJ) && this.LIZLLL == c0is5.LIZLLL;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        return ((iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(sceneList=");
        sb.append(this.LIZ);
        sb.append(", positionList=");
        sb.append(this.LIZIZ);
        sb.append(", locationList=");
        sb.append(this.LIZJ);
        sb.append(", usedDay=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C0IS5() {
        this(null, null, null, 7);
    }

    public C0IS5(List<String> list, List<String> list2, List<String> list3, int i) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = i;
    }
}
