package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779600UbL {

    @SerializedName("FilterType")
    public final int LIZ;

    @SerializedName("FilterReason")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779600UbL)) {
            return false;
        }
        C779600UbL c779600UbL = (C779600UbL) obj;
        return this.LIZ == c779600UbL.LIZ && Intrinsics.areEqual(this.LIZIZ, c779600UbL.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterReason(filterType=");
        sb.append(this.LIZ);
        sb.append(", filterMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C779600UbL() {
        this(0, null);
    }

    public C779600UbL(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
