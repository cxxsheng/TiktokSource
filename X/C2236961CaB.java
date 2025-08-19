package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236961CaB {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("rate")
    public int LIZIZ;
    public transient long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2236961CaB)) {
            return false;
        }
        C2236961CaB c2236961CaB = (C2236961CaB) obj;
        return Intrinsics.areEqual(this.LIZ, c2236961CaB.LIZ) && this.LIZIZ == c2236961CaB.LIZIZ;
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

    public C2236961CaB() {
        this(null, 0);
    }

    public C2236961CaB(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
