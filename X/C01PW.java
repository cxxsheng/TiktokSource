package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PW {

    @SerializedName("conf_by_duration")
    public final List<C776900USv> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01PW) && Intrinsics.areEqual(this.LIZ, ((C01PW) obj).LIZ);
    }

    public final int hashCode() {
        List<C776900USv> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnhanceConfDuration(enhancePendantRates=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C776900USv> LIZ() {
        return this.LIZ;
    }

    public C01PW() {
        this(null);
    }

    public C01PW(List<C776900USv> list) {
        this.LIZ = list;
    }
}
