package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2048207tV {

    @SerializedName("config_list")
    public final List<C426701eY> LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2048207tV)) {
            return false;
        }
        C2048207tV c2048207tV = (C2048207tV) obj;
        return Intrinsics.areEqual(this.LIZ, c2048207tV.LIZ) && this.LIZIZ == c2048207tV.LIZIZ;
    }

    public final int hashCode() {
        List<C426701eY> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedLongPressHapticConfigList(configList=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C426701eY> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C2048207tV() {
        this(null, false);
    }

    public C2048207tV(List<C426701eY> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
