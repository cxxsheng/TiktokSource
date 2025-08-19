package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0axg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959290axg {

    @SerializedName("user_schema")
    public final String LIZ;

    @SerializedName("author_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959290axg)) {
            return false;
        }
        C959290axg c959290axg = (C959290axg) obj;
        return Intrinsics.areEqual(this.LIZ, c959290axg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959290axg.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatImVIPSchema(userSchema=");
        sb.append(this.LIZ);
        sb.append(", authorSchema=");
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

    public C959290axg() {
        this(null, null);
    }

    public C959290axg(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
