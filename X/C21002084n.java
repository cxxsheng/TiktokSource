package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21002084n {

    @SerializedName("bundle_url")
    public final String LIZ;

    @SerializedName("data")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21002084n)) {
            return false;
        }
        C21002084n c21002084n = (C21002084n) obj;
        return Intrinsics.areEqual(this.LIZ, c21002084n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21002084n.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveGiftDTO(bundleUrl=");
        sb.append(this.LIZ);
        sb.append(", data=");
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

    public C21002084n() {
        this(null, null);
    }

    public C21002084n(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
