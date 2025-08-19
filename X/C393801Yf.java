package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393801Yf {

    @SerializedName("scenes")
    public List<C393901Yg> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C393801Yf) && Intrinsics.areEqual(this.LIZ, ((C393801Yf) obj).LIZ);
    }

    public final int hashCode() {
        List<C393901Yg> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdBackLandingConfig(scenes=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C393901Yg> LIZ() {
        return this.LIZ;
    }

    public C393801Yf() {
        this(null);
    }

    public C393801Yf(List<C393901Yg> list) {
        this.LIZ = list;
    }
}
