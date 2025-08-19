package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ejg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104370ejg {

    @SerializedName("host")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("params")
    public final Map<Object, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104370ejg)) {
            return false;
        }
        C1104370ejg c1104370ejg = (C1104370ejg) obj;
        return Intrinsics.areEqual(this.LIZ, c1104370ejg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104370ejg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104370ejg.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<Object, Object> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskSubmitBean(host=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<Object, Object> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1104370ejg() {
        this("https://activity-ag.awemeughun.com", "/aweme/ug/task/do_action", null);
    }

    public C1104370ejg(String str, String str2, Map<Object, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
