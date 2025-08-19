package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.C2BottomTabStyleConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xaa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855570Xaa {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("style_config")
    public final C2BottomTabStyleConfig LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C855570Xaa)) {
            return false;
        }
        C855570Xaa c855570Xaa = (C855570Xaa) obj;
        return Intrinsics.areEqual(this.LIZ, c855570Xaa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c855570Xaa.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        C2BottomTabStyleConfig c2BottomTabStyleConfig = this.LIZIZ;
        return iHashCode + (c2BottomTabStyleConfig != null ? c2BottomTabStyleConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2BottomTabEntranceConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", styleConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final C2BottomTabStyleConfig LIZIZ() {
        return this.LIZIZ;
    }

    public C855570Xaa() {
        this(null, null);
    }

    public C855570Xaa(Boolean bool, C2BottomTabStyleConfig c2BottomTabStyleConfig) {
        this.LIZ = bool;
        this.LIZIZ = c2BottomTabStyleConfig;
    }
}
