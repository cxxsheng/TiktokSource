package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361001Lp {

    @SerializedName("third_party_setting")
    public List<C01YD> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C361001Lp) && Intrinsics.areEqual(this.LIZ, ((C361001Lp) obj).LIZ);
    }

    public final int hashCode() {
        List<C01YD> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetAnchorSettings(third_party_setting=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01YD> LIZ() {
        return this.LIZ;
    }

    public C361001Lp() {
        this(null);
    }

    public C361001Lp(List<C01YD> list) {
        this.LIZ = list;
    }
}
