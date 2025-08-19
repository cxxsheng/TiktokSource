package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989030bje {

    @SerializedName("query_key")
    public final String LIZ;

    @SerializedName("query_value")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C989030bje)) {
            return false;
        }
        C989030bje c989030bje = (C989030bje) obj;
        return Intrinsics.areEqual(this.LIZ, c989030bje.LIZ) && Intrinsics.areEqual(this.LIZIZ, c989030bje.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaQueryValue(queryKey=");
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

    public C989030bje() {
        this(null, null);
    }

    public C989030bje(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
