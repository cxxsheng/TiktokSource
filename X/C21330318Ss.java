package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21330318Ss {

    @SerializedName("default_config")
    public final C2307651FEi LIZ;

    @SerializedName("tab_config")
    public final Map<String, C2307651FEi> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21330318Ss)) {
            return false;
        }
        C21330318Ss c21330318Ss = (C21330318Ss) obj;
        return Intrinsics.areEqual(this.LIZ, c21330318Ss.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21330318Ss.LIZIZ);
    }

    public final int hashCode() {
        C2307651FEi c2307651FEi = this.LIZ;
        int iHashCode = (c2307651FEi == null ? 0 : c2307651FEi.hashCode()) * 31;
        Map<String, C2307651FEi> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieRepeatConfig(defaultConfig=");
        sb.append(this.LIZ);
        sb.append(", tabConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2307651FEi LIZ() {
        return this.LIZ;
    }

    public final Map<String, C2307651FEi> LIZIZ() {
        return this.LIZIZ;
    }

    public C21330318Ss() {
        this(null, null);
    }

    public C21330318Ss(C2307651FEi c2307651FEi, Map<String, C2307651FEi> map) {
        this.LIZ = c2307651FEi;
        this.LIZIZ = map;
    }
}
