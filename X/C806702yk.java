package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C806702yk {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("live")
    public final Map<Integer, C806802yl> LIZIZ;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Map<Integer, C806802yl> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C806702yk)) {
            return false;
        }
        C806702yk c806702yk = (C806702yk) obj;
        return this.LIZ == c806702yk.LIZ && Intrinsics.areEqual(this.LIZIZ, c806702yk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c806702yk.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<Integer, C806802yl> map = this.LIZIZ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Map<Integer, C806802yl> map2 = this.LIZJ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedContentScoreConfigBean(enable=");
        sb.append(this.LIZ);
        sb.append(", liveMap=");
        sb.append(this.LIZIZ);
        sb.append(", videoMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Map<Integer, C806802yl> LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<Integer, C806802yl> LIZJ() {
        return this.LIZJ;
    }

    public C806702yk() {
        this(0, new LinkedHashMap(), new LinkedHashMap());
    }

    public C806702yk(int i, Map<Integer, C806802yl> map, Map<Integer, C806802yl> map2) {
        this.LIZ = i;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
