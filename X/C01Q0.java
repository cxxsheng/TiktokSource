package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Q0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Q0 {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("uri")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01Q0)) {
            return false;
        }
        C01Q0 c01q0 = (C01Q0) obj;
        return Intrinsics.areEqual(this.LIZ, c01q0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01q0.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleImageModel(url=");
        sb.append(this.LIZ);
        sb.append(", uri=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C01Q0() {
        this(null, null);
    }

    public C01Q0(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
