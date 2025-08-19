package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929590aBm {

    @SerializedName("action")
    public List<C01PT> LIZ;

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
        if (!(obj instanceof C929590aBm)) {
            return false;
        }
        C929590aBm c929590aBm = (C929590aBm) obj;
        return Intrinsics.areEqual(this.LIZ, c929590aBm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c929590aBm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c929590aBm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c929590aBm.LIZLLL);
    }

    public final int hashCode() {
        List<C01PT> list = this.LIZ;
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

    public final List<C01PT> LIZ() {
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

    public C929590aBm() {
        this(null, null, null, null);
    }

    public C929590aBm(List<C01PT> list, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = map3;
    }
}
