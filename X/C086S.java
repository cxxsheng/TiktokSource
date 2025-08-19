package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086S, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086S {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C086S)) {
            return false;
        }
        C086S c086s = (C086S) obj;
        return Intrinsics.areEqual(this.LIZ, c086s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c086s.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecallAwemeData(id=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C086S() {
        this(null, null);
    }

    public C086S(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
