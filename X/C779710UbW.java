package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779710UbW {

    @SerializedName("tiny_title")
    public Map<String, String> LIZ;

    @SerializedName("main_title")
    public Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779710UbW)) {
            return false;
        }
        C779710UbW c779710UbW = (C779710UbW) obj;
        return Intrinsics.areEqual(this.LIZ, c779710UbW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c779710UbW.LIZIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.LIZIZ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(tinyTitle=");
        sb.append(this.LIZ);
        sb.append(", mainTitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZ;
    }

    public C779710UbW() {
        this(MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_follow", "看作者更多更新"), TuplesKt.to("homepage_hot", "相关推荐")), MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_follow", "看作者更多更新"), TuplesKt.to("homepage_hot", "相关推荐")));
    }

    public C779710UbW(Map<String, String> map, Map<String, String> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
