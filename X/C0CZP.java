package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZP {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZP)) {
            return false;
        }
        C0CZP c0czp = (C0CZP) obj;
        return Intrinsics.areEqual(this.LIZ, c0czp.LIZ) && this.LIZIZ == c0czp.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrerenderConfig(schema=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0CZP() {
        this(null, false);
    }

    public C0CZP(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
