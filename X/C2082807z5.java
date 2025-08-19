package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07z5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2082807z5 {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2082807z5)) {
            return false;
        }
        C2082807z5 c2082807z5 = (C2082807z5) obj;
        return Intrinsics.areEqual(this.LIZ, c2082807z5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2082807z5.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECImageUrlQueryMatcher(key=");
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

    public C2082807z5() {
        this(null, null);
    }

    public C2082807z5(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
