package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21238817xH {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("data")
    public Object LIZIZ;

    @SerializedName("ui_config")
    public Object LIZJ;

    @SerializedName("layout_info")
    public final Object LIZLLL;

    @SerializedName("is_default_view")
    public final Boolean LJ;

    @SerializedName("is_root_view")
    public final Boolean LJFF;

    @SerializedName("task_config")
    public final Object LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21238817xH)) {
            return false;
        }
        C21238817xH c21238817xH = (C21238817xH) obj;
        return Intrinsics.areEqual(this.LIZ, c21238817xH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21238817xH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21238817xH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21238817xH.LIZLLL) && Intrinsics.areEqual(this.LJ, c21238817xH.LJ) && Intrinsics.areEqual(this.LJFF, c21238817xH.LJFF) && Intrinsics.areEqual(this.LJI, c21238817xH.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.LIZIZ;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Object obj4 = this.LJI;
        return iHashCode6 + (obj4 != null ? obj4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompData(schema=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", uiConfig=");
        sb.append(this.LIZJ);
        sb.append(", layoutInfo=");
        sb.append(this.LIZLLL);
        sb.append(", isDefaultView=");
        sb.append(this.LJ);
        sb.append(", isRootView=");
        sb.append(this.LJFF);
        sb.append(", taskConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Object LIZJ() {
        return this.LJI;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final Boolean LJ() {
        return this.LJFF;
    }

    public final Map<String, Object> LJFF() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", this.LIZ), TuplesKt.to("data", this.LIZIZ), TuplesKt.to("ui_config", this.LIZJ), TuplesKt.to("taskConfig", this.LJI), TuplesKt.to("layoutInfo", this.LIZLLL), TuplesKt.to("isRootView", this.LJFF), TuplesKt.to("isDefaultView", this.LJ));
    }

    public C21238817xH(String str, Object obj, Object obj2, Object obj3, Boolean bool, Boolean bool2, Object obj4) {
        this.LIZ = str;
        this.LIZIZ = obj;
        this.LIZJ = obj2;
        this.LIZLLL = obj3;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = obj4;
    }
}
