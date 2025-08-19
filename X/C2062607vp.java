package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2062607vp {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("token_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2062607vp)) {
            return false;
        }
        C2062607vp c2062607vp = (C2062607vp) obj;
        return this.LIZ == c2062607vp.LIZ && Intrinsics.areEqual(this.LIZIZ, c2062607vp.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraPureColorFakeFrameConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", tokenList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C2062607vp() {
        this(false, null);
    }

    public C2062607vp(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
