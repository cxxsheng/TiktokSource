package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037X, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037X {

    @SerializedName("enable_activate_gecko")
    public final boolean LIZ;

    @SerializedName("activate_paths")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037X)) {
            return false;
        }
        C037X c037x = (C037X) obj;
        return this.LIZ == c037x.LIZ && Intrinsics.areEqual(this.LIZIZ, c037x.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameGeckoActivateConfig(enableActivateGecko=");
        sb.append(this.LIZ);
        sb.append(", activatePaths=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C037X() {
        this(false, null);
    }

    public C037X(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
