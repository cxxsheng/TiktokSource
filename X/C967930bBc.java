package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967930bBc {

    @SerializedName("http_code")
    public final String LIZ;

    @SerializedName("cronet_internal_error_code")
    public final String LIZIZ;

    @SerializedName("body")
    public final String LIZJ;

    @SerializedName("headers")
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967930bBc)) {
            return false;
        }
        C967930bBc c967930bBc = (C967930bBc) obj;
        return Intrinsics.areEqual(this.LIZ, c967930bBc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967930bBc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967930bBc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c967930bBc.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response(httpCode=");
        sb.append(this.LIZ);
        sb.append(", cronetInternalErrorCode=");
        sb.append(this.LIZIZ);
        sb.append(", body=");
        sb.append(this.LIZJ);
        sb.append(", headers=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967930bBc() {
        this(GeckoXAdapter.INVALID_BUCKET_ID, "0", null, null);
    }

    public static C967930bBc LIZ(C967930bBc c967930bBc, String str, String str2) {
        return new C967930bBc(str, str2, c967930bBc.LIZJ, c967930bBc.LIZLLL);
    }

    public C967930bBc(String str, String str2, String str3, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
    }
}
