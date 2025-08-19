package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W3X, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3X {

    @SerializedName("live_overall_rank_lynx_schema")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0W3X) && Intrinsics.areEqual(this.LIZ, ((C0W3X) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OverallRankSettingsValue(scheme=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0W3X() {
        this("");
    }

    public C0W3X(String str) {
        this.LIZ = str;
    }
}
