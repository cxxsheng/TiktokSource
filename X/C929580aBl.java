package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929580aBl {

    @SerializedName("action")
    public List<C01PR> LIZ;

    @SerializedName("log_info")
    public Map<String, Object> LIZIZ;

    @SerializedName("request_params")
    public Map<String, Object> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C929580aBl)) {
            return false;
        }
        C929580aBl c929580aBl = (C929580aBl) obj;
        return Intrinsics.areEqual(this.LIZ, c929580aBl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c929580aBl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c929580aBl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c929580aBl.LIZLLL);
    }

    public final int hashCode() {
        List<C01PR> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LIZLLL;
        return iHashCode3 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLifeEnterParams(action=");
        sb.append(this.LIZ);
        sb.append(", logInfo=");
        sb.append(this.LIZIZ);
        sb.append(", requestParams=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01PR> LIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZLLL() {
        return this.LIZJ;
    }

    public C929580aBl() {
        this(null, null, null, null);
    }

    public C929580aBl(List<C01PR> list, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = map3;
    }
}
