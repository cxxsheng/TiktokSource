package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964330b5o {

    @SerializedName("dark")
    public final String LIZ;

    @SerializedName("light")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964330b5o)) {
            return false;
        }
        C964330b5o c964330b5o = (C964330b5o) obj;
        return Intrinsics.areEqual(this.LIZ, c964330b5o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964330b5o.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Color(dark=");
        sb.append(this.LIZ);
        sb.append(", light=");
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

    public C964330b5o() {
        this(null, null);
    }

    public C964330b5o(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
