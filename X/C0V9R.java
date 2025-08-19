package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9R, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V9R {

    @SerializedName("mobile_is_unusable")
    public final boolean LIZ;

    @SerializedName("unusable_mobile_desc")
    public final String LIZIZ;

    @SerializedName("mobile_status")
    public final int LIZJ;

    @SerializedName("mobile_status_desc_list")
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V9R)) {
            return false;
        }
        C0V9R c0v9r = (C0V9R) obj;
        return this.LIZ == c0v9r.LIZ && Intrinsics.areEqual(this.LIZIZ, c0v9r.LIZIZ) && this.LIZJ == c0v9r.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0v9r.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(isUnusable=");
        sb.append(this.LIZ);
        sb.append(", unusableDesc=");
        sb.append(this.LIZIZ);
        sb.append(", mobileStatus=");
        sb.append(this.LIZJ);
        sb.append(", mobileStatusDescList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C0V9R() {
        this(false, "", -1, null);
    }

    public C0V9R(boolean z, String unusableDesc, int i, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(unusableDesc, "unusableDesc");
        this.LIZ = z;
        this.LIZIZ = unusableDesc;
        this.LIZJ = i;
        this.LIZLLL = map;
    }
}
