package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929540aBh {

    @SerializedName("action")
    public List<Object> LIZ;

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
        if (!(obj instanceof C929540aBh)) {
            return false;
        }
        C929540aBh c929540aBh = (C929540aBh) obj;
        return Intrinsics.areEqual(this.LIZ, c929540aBh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c929540aBh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c929540aBh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c929540aBh.LIZLLL);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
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

    public final List<Object> LIZ() {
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

    public C929540aBh() {
        this(null, null, null, null);
    }

    public final boolean LJ() {
        List<Object> list = this.LIZ;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        Map<String, Object> map = this.LIZIZ;
        if (map != null && !map.isEmpty()) {
            return false;
        }
        Map<String, Object> map2 = this.LIZJ;
        if (map2 != null && !map2.isEmpty()) {
            return false;
        }
        Map<String, Object> map3 = this.LIZLLL;
        if (map3 != null && !map3.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void LJFF(List<Object> list) {
        this.LIZ = list;
    }

    public final void LJI(Map<String, Object> map) {
        this.LIZLLL = map;
    }

    public final void LJII(Map<String, Object> map) {
        this.LIZIZ = map;
    }

    public final void LJIIIIZZ(Map<String, Object> map) {
        this.LIZJ = map;
    }

    public C929540aBh(List<Object> list, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = map3;
    }
}
