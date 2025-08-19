package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616520Nzz {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("btm")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C616520Nzz)) {
            return false;
        }
        C616520Nzz c616520Nzz = (C616520Nzz) obj;
        return Intrinsics.areEqual(this.LIZ, c616520Nzz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c616520Nzz.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenSchemaEventParams(schema=");
        sb.append(this.LIZ);
        sb.append(", btm=");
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

    public C616520Nzz(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
