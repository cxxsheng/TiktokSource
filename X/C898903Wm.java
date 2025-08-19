package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C898903Wm {

    @SerializedName("auto_reset_scroller")
    public final int LIZ;

    @SerializedName("lottie_config")
    public final Map<String, C14PW> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C898903Wm)) {
            return false;
        }
        C898903Wm c898903Wm = (C898903Wm) obj;
        return this.LIZ == c898903Wm.LIZ && Intrinsics.areEqual(this.LIZIZ, c898903Wm.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, C14PW> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnslidableHintResSetting(autoResetScrollerConfig=");
        sb.append(this.LIZ);
        sb.append(", lottieConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Map<String, C14PW> LIZIZ() {
        return this.LIZIZ;
    }

    public C898903Wm() {
        this(0, MapsKt__MapsKt.emptyMap());
    }

    public C898903Wm(int i, Map<String, C14PW> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
