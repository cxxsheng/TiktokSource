package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961610b1Q {

    @SerializedName("desc_string")
    public final String LIZ;

    @SerializedName("should_add_quotation")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961610b1Q)) {
            return false;
        }
        C961610b1Q c961610b1Q = (C961610b1Q) obj;
        return Intrinsics.areEqual(this.LIZ, c961610b1Q.LIZ) && this.LIZIZ == c961610b1Q.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DescStringObject(content=");
        sb.append(this.LIZ);
        sb.append(", should=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C961610b1Q() {
        this(null, false);
    }

    public C961610b1Q(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
