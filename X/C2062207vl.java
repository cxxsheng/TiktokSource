package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2062207vl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("portrait_enter_from_enable_scene")
    public final List<String> LIZIZ;

    @SerializedName("portrait_tab_name_enable_scene")
    public final List<String> LIZJ;

    @SerializedName("landscape_enter_from_enable_scene")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2062207vl)) {
            return false;
        }
        C2062207vl c2062207vl = (C2062207vl) obj;
        return this.LIZ == c2062207vl.LIZ && Intrinsics.areEqual(this.LIZIZ, c2062207vl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2062207vl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2062207vl.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZLLL;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BgPlayAutoPlayConfigData(enable=");
        sb.append(this.LIZ);
        sb.append(", enterFromEnableScene=");
        sb.append(this.LIZIZ);
        sb.append(", tabNameEnableScene=");
        sb.append(this.LIZJ);
        sb.append(", landscapeEnableScene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C2062207vl() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C2062207vl(boolean z, List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
    }
}
