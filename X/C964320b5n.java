package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964320b5n {

    @SerializedName("dark")
    public final String LIZ;

    @SerializedName("light")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964320b5n)) {
            return false;
        }
        C964320b5n c964320b5n = (C964320b5n) obj;
        return Intrinsics.areEqual(this.LIZ, c964320b5n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964320b5n.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Url(dark=");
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

    public C964320b5n() {
        this(null, null);
    }

    public C964320b5n(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
