package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964450b60 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("font_size")
    public final int LIZIZ;

    @SerializedName("color")
    public final C964330b5o LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964450b60)) {
            return false;
        }
        C964450b60 c964450b60 = (C964450b60) obj;
        return Intrinsics.areEqual(this.LIZ, c964450b60.LIZ) && this.LIZIZ == c964450b60.LIZIZ && Intrinsics.areEqual(this.LIZJ, c964450b60.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        C964330b5o c964330b5o = this.LIZJ;
        return iHashCode + (c964330b5o != null ? c964330b5o.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextContent(text=");
        sb.append(this.LIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZIZ);
        sb.append(", color=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C964330b5o LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C964450b60() {
        this(null, -1, null);
    }

    public C964450b60(String str, int i, C964330b5o c964330b5o) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = c964330b5o;
    }
}
