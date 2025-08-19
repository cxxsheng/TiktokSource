package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780750UdC {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("cold_boot_opt_num")
    public final int LIZIZ;

    @SerializedName("disable_bottom_bar")
    public final boolean LIZJ;

    @SerializedName("disable_bottom_button")
    public final boolean LIZLLL;

    @SerializedName("disable_music_title")
    public final boolean LJ;

    @SerializedName("avoid_bottom_bar_list")
    public final List<String> LJFF;

    @SerializedName("avoid_bottom_button_list")
    public final List<String> LJI;

    @SerializedName("config_ext_id_list")
    public final List<String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780750UdC)) {
            return false;
        }
        C780750UdC c780750UdC = (C780750UdC) obj;
        return this.LIZ == c780750UdC.LIZ && this.LIZIZ == c780750UdC.LIZIZ && this.LIZJ == c780750UdC.LIZJ && this.LIZLLL == c780750UdC.LIZLLL && this.LJ == c780750UdC.LJ && Intrinsics.areEqual(this.LJFF, c780750UdC.LJFF) && Intrinsics.areEqual(this.LJI, c780750UdC.LJI) && Intrinsics.areEqual(this.LJII, c780750UdC.LJII);
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        List<String> list = this.LJFF;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJI;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedColdBootBarAndModuleConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", coldBootOptNum=");
        sb.append(this.LIZIZ);
        sb.append(", disableBottomBar=");
        sb.append(this.LIZJ);
        sb.append(", disableBottomButton=");
        sb.append(this.LIZLLL);
        sb.append(", disableMusicTitle=");
        sb.append(this.LJ);
        sb.append(", avoidBottomBarList=");
        sb.append(this.LJFF);
        sb.append(", avoidBottomButtonList=");
        sb.append(this.LJI);
        sb.append(", configExtIds=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJFF;
    }

    public final List<String> LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LJII;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public final boolean LJII() {
        return this.LIZ;
    }

    public C780750UdC(boolean z, int i, boolean z2, boolean z3, boolean z4, List<String> list, List<String> list2, List<String> configExtIds) {
        Intrinsics.checkNotNullParameter(configExtIds, "configExtIds");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = list;
        this.LJI = list2;
        this.LJII = configExtIds;
    }

    public C780750UdC() {
        this(false, 0, false, false, false, null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C780750UdC(boolean z) {
        this(z, 0, false, false, false, null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C780750UdC(boolean z, int i) {
        this(z, i, false, false, false, null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C780750UdC(boolean z, int i, boolean z2) {
        this(z, i, z2, false, false, null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C780750UdC(boolean z, int i, boolean z2, boolean z3) {
        this(z, i, z2, z3, false, null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C780750UdC(boolean z, int i, boolean z2, boolean z3, boolean z4) {
        this(z, i, z2, z3, z4, null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C780750UdC(boolean z, int i, boolean z2, boolean z3, boolean z4, List<String> list) {
        this(z, i, z2, z3, z4, list, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C780750UdC(boolean z, int i, boolean z2, boolean z3, boolean z4, List<String> list, List<String> list2) {
        this(z, i, z2, z3, z4, list, list2, CollectionsKt__CollectionsKt.emptyList());
    }
}
