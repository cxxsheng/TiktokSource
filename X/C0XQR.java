package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQR {

    @SerializedName("light")
    public final String LIZ;

    @SerializedName("dark")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XQR)) {
            return false;
        }
        C0XQR c0xqr = (C0XQR) obj;
        return Intrinsics.areEqual(this.LIZ, c0xqr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xqr.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrengthenIcon(light=");
        sb.append(this.LIZ);
        sb.append(", dark=");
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

    public C0XQR() {
        this(null, null);
    }

    public C0XQR(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
