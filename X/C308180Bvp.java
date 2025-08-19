package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308180Bvp {

    @SerializedName("source")
    public final String LIZ;

    @SerializedName("tab_name")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C308180Bvp)) {
            return false;
        }
        C308180Bvp c308180Bvp = (C308180Bvp) obj;
        return Intrinsics.areEqual(this.LIZ, c308180Bvp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c308180Bvp.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(source=");
        sb.append(this.LIZ);
        sb.append(", tab_name=");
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

    public C308180Bvp(String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = str;
    }
}
