package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C434401fn {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C434401fn)) {
            return false;
        }
        C434401fn c434401fn = (C434401fn) obj;
        return Intrinsics.areEqual(this.LIZ, c434401fn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c434401fn.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Parameter(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C434401fn() {
        this(null, null);
    }

    public C434401fn(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
