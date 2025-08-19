package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DD1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DD1 {

    @SerializedName("title_search_schema")
    public final String LIZ;

    @SerializedName("image_search_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DD1)) {
            return false;
        }
        C0DD1 c0dd1 = (C0DD1) obj;
        return Intrinsics.areEqual(this.LIZ, c0dd1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dd1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchSchema(titleSearchSchema=");
        sb.append(this.LIZ);
        sb.append(", imageSearchSchema=");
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

    public C0DD1() {
        this(null, null);
    }

    public C0DD1(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
