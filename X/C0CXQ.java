package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXQ {

    @SerializedName("ab_tab_names")
    public final List<String> LIZ;

    @SerializedName("city_change_toast")
    public final String LIZIZ;

    @SerializedName("select_city_title")
    public final String LIZJ;

    @SerializedName("select_city_location_icon_dark_url")
    public final String LIZLLL;

    @SerializedName("select_city_location_icon_light_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXQ)) {
            return false;
        }
        C0CXQ c0cxq = (C0CXQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cxq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cxq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cxq.LIZLLL) && Intrinsics.areEqual(this.LJ, c0cxq.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyTabNameSettingConfig(abTabNames=");
        sb.append(this.LIZ);
        sb.append(", cityChangeToast=");
        sb.append(this.LIZIZ);
        sb.append(", selectCityTitle=");
        sb.append(this.LIZJ);
        sb.append(", selectCityLocationIconDarkUrl=");
        sb.append(this.LIZLLL);
        sb.append(", selectCityLocationIconLightUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C0CXQ() {
        this(CollectionsKt__CollectionsKt.emptyList(), "", null, null, null);
    }

    public C0CXQ(List<String> abTabNames, String cityChangeToast, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(abTabNames, "abTabNames");
        Intrinsics.checkNotNullParameter(cityChangeToast, "cityChangeToast");
        this.LIZ = abTabNames;
        this.LIZIZ = cityChangeToast;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
