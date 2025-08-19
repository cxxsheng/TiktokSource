package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0R, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0R {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("page_name")
    public final String LIZ;

    @SerializedName("action_name")
    public final String LIZIZ;

    @SerializedName("rate_type")
    public final String LIZJ;

    @SerializedName("category")
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D0R)) {
            return false;
        }
        C0D0R c0d0r = (C0D0R) obj;
        return Intrinsics.areEqual(this.LIZ, c0d0r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d0r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d0r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d0r.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpActionRateParams(pageName=");
        sb.append(this.LIZ);
        sb.append(", actionName=");
        sb.append(this.LIZIZ);
        sb.append(", rateType=");
        sb.append(this.LIZJ);
        sb.append(", category=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C0D0R() {
        this(null, null, null, null);
    }

    public C0D0R(String str, String str2, String str3, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
    }
}
