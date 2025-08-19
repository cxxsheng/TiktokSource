package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236981CaD {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("rate")
    public int LIZIZ;
    public transient long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2236981CaD)) {
            return false;
        }
        C2236981CaD c2236981CaD = (C2236981CaD) obj;
        return Intrinsics.areEqual(this.LIZ, c2236981CaD.LIZ) && this.LIZIZ == c2236981CaD.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterRule(key=");
        sb.append(this.LIZ);
        sb.append(", rate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C2236981CaD() {
        this(null, 0);
    }

    public C2236981CaD(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
