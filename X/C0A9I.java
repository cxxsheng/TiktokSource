package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A9I, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A9I {

    @SerializedName("pattern")
    public String LIZ;

    @SerializedName("type")
    public int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A9I)) {
            return false;
        }
        C0A9I c0a9i = (C0A9I) obj;
        return Intrinsics.areEqual(this.LIZ, c0a9i.LIZ) && this.LIZIZ == c0a9i.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntentSchemeInterceptConfig(pattern=");
        sb.append(this.LIZ);
        sb.append(", type=");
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

    public C0A9I() {
        this("", -1);
    }

    public C0A9I(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
