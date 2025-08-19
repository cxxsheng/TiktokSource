package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIW {

    @SerializedName("lynx_dynamic_url")
    public final String LIZ;

    @SerializedName("h5_dynamic_url")
    public final String LIZIZ;

    @SerializedName("general_title")
    public final String LIZJ;

    @SerializedName("recommend_title")
    public final String LIZLLL;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final Map<String, C0NIV> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NIW)) {
            return false;
        }
        C0NIW c0niw = (C0NIW) obj;
        return Intrinsics.areEqual(this.LIZ, c0niw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0niw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0niw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0niw.LIZLLL) && Intrinsics.areEqual(this.LJ, c0niw.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, C0NIV> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcPreloadDynamicABConfig(lynxCommonDynamicUrl=");
        sb.append(this.LIZ);
        sb.append(", h5CommonDynamicUrl=");
        sb.append(this.LIZIZ);
        sb.append(", generalTitle=");
        sb.append(this.LIZJ);
        sb.append(", recommendTitle=");
        sb.append(this.LIZLLL);
        sb.append(", path=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, C0NIV> LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C0NIW() {
        this(null, null, null, null, null);
    }

    public C0NIW(String str, String str2, String str3, String str4, Map<String, C0NIV> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = map;
    }
}
