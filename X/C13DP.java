package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13DP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13DP {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("business_name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13DP)) {
            return false;
        }
        C13DP c13dp = (C13DP) obj;
        return this.LIZ == c13dp.LIZ && Intrinsics.areEqual(this.LIZIZ, c13dp.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceModelStrategy(enable=");
        sb.append(this.LIZ);
        sb.append(", businessName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C13DP() {
        this(false, null);
    }

    public C13DP(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
