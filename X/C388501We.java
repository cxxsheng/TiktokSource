package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01We, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C388501We {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("live_card_info_map")
    public final Map<String, C2249371CuC> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C388501We)) {
            return false;
        }
        C388501We c388501We = (C388501We) obj;
        return this.LIZ == c388501We.LIZ && Intrinsics.areEqual(this.LIZIZ, c388501We.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c388501We.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, C2249371CuC> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCardResp(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
        sb.append(this.LIZIZ);
        sb.append(", liveCardInfoMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C2249371CuC> LIZ() {
        return this.LIZJ;
    }

    public C388501We() {
        this(0, null, null);
    }

    public C388501We(int i, String str, Map<String, C2249371CuC> map) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = map;
    }
}
