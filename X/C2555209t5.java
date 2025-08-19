package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09t5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2555209t5 {

    @SerializedName("is_show")
    public final boolean LIZ;

    @SerializedName("h5_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2555209t5)) {
            return false;
        }
        C2555209t5 c2555209t5 = (C2555209t5) obj;
        return this.LIZ == c2555209t5.LIZ && Intrinsics.areEqual(this.LIZIZ, c2555209t5.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinBetaEntrance(show=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2555209t5(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
