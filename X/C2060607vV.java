package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2060607vV {

    @SerializedName("channel_list")
    public final List<String> LIZ;

    @SerializedName("check_update_after_init")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2060607vV)) {
            return false;
        }
        C2060607vV c2060607vV = (C2060607vV) obj;
        return Intrinsics.areEqual(this.LIZ, c2060607vV.LIZ) && this.LIZIZ == c2060607vV.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoConfig(channelList=");
        sb.append(this.LIZ);
        sb.append(", checkUpdateAfterInit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C2060607vV() {
        this(null, true);
    }

    public C2060607vV(List<String> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
