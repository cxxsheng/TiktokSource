package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837750Wmw {

    @SerializedName("enable_brand_list")
    public final List<String> LIZ;

    @SerializedName("xiaomi")
    public final C837710Wms LIZIZ;

    @SerializedName("oppo")
    public final C2051107ty LIZJ;

    @SerializedName("vivo")
    public final C2051207tz LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C837750Wmw)) {
            return false;
        }
        C837750Wmw c837750Wmw = (C837750Wmw) obj;
        return Intrinsics.areEqual(this.LIZ, c837750Wmw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c837750Wmw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c837750Wmw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c837750Wmw.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C837710Wms c837710Wms = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c837710Wms == null ? 0 : c837710Wms.hashCode())) * 31;
        C2051107ty c2051107ty = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2051107ty == null ? 0 : c2051107ty.hashCode())) * 31;
        C2051207tz c2051207tz = this.LIZLLL;
        return iHashCode3 + (c2051207tz != null ? c2051207tz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiBurnRemoveManufacturerConfig(enableBrandList=");
        sb.append(this.LIZ);
        sb.append(", removeXiaomiConfig=");
        sb.append(this.LIZIZ);
        sb.append(", removeOppoConfig=");
        sb.append(this.LIZJ);
        sb.append(", removeVivoConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final C2051107ty LIZIZ() {
        return this.LIZJ;
    }

    public final C2051207tz LIZJ() {
        return this.LIZLLL;
    }

    public final C837710Wms LIZLLL() {
        return this.LIZIZ;
    }

    public C837750Wmw() {
        this(null, null, null, null);
    }

    public C837750Wmw(List<String> list, C837710Wms c837710Wms, C2051107ty c2051107ty, C2051207tz c2051207tz) {
        this.LIZ = list;
        this.LIZIZ = c837710Wms;
        this.LIZJ = c2051107ty;
        this.LIZLLL = c2051207tz;
    }
}
