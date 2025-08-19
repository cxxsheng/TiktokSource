package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412120Fz5 {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("checksum")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412120Fz5)) {
            return false;
        }
        C412120Fz5 c412120Fz5 = (C412120Fz5) obj;
        return Intrinsics.areEqual(this.LIZ, c412120Fz5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412120Fz5.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DictUrl(url=");
        sb.append(this.LIZ);
        sb.append(", checksum=");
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

    public C412120Fz5() {
        this(null, null);
    }

    public C412120Fz5(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
