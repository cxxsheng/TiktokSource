package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0taq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675490taq {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("switcher_text")
    public final String LIZIZ;

    @SerializedName("play_xs_show")
    public final Integer LIZJ;

    @SerializedName("icon_name")
    public final String LIZLLL;

    @SerializedName("icon_url")
    public final String LJ;

    @SerializedName("share_text")
    public final String LJFF;

    @SerializedName("event_types")
    public final List<String> LJI;

    @SerializedName("default_select")
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1675490taq)) {
            return false;
        }
        C1675490taq c1675490taq = (C1675490taq) obj;
        return this.LIZ == c1675490taq.LIZ && Intrinsics.areEqual(this.LIZIZ, c1675490taq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1675490taq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1675490taq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1675490taq.LJ) && Intrinsics.areEqual(this.LJFF, c1675490taq.LJFF) && Intrinsics.areEqual(this.LJI, c1675490taq.LJI) && this.LJII == c1675490taq.LJII;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.LJI;
        return ((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMShareIconFlipConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", switcherText=");
        sb.append(this.LIZIZ);
        sb.append(", playXSShow=");
        sb.append(this.LIZJ);
        sb.append(", iconName=");
        sb.append(this.LIZLLL);
        sb.append(", iconUrl=");
        sb.append(this.LJ);
        sb.append(", shareText=");
        sb.append(this.LJFF);
        sb.append(", eventTypes=");
        sb.append(this.LJI);
        sb.append(", defaultSelect=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJII;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public C1675490taq() {
        this(false, null, 16, "icon", null, "分享", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "others_homepage", "general_search", "search_result"}), false);
    }

    public C1675490taq(boolean z, String str, Integer num, String str2, String str3, String str4, List<String> list, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = list;
        this.LJII = z2;
    }
}
