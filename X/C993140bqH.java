package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993140bqH {

    @SerializedName("query_key")
    public final String LIZ;

    @SerializedName("query_value")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C993140bqH)) {
            return false;
        }
        C993140bqH c993140bqH = (C993140bqH) obj;
        return Intrinsics.areEqual(this.LIZ, c993140bqH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c993140bqH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponSchemaQueryValue(queryKey=");
        sb.append(this.LIZ);
        sb.append(", queryValue=");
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

    public C993140bqH() {
        this(null, null);
    }

    public C993140bqH(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
