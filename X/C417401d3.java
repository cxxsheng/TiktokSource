package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01d3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C417401d3 {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417401d3)) {
            return false;
        }
        C417401d3 c417401d3 = (C417401d3) obj;
        return Intrinsics.areEqual(this.LIZ, c417401d3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c417401d3.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubButton(desc=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417401d3() {
        this(null, null);
    }

    public C417401d3(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
