package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b68, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964530b68 {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    @SerializedName("for_node_precreate_count")
    public final int LIZJ;

    @SerializedName("max_preload_count")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964530b68)) {
            return false;
        }
        C964530b68 c964530b68 = (C964530b68) obj;
        return Intrinsics.areEqual(this.LIZ, c964530b68.LIZ) && this.LIZIZ == c964530b68.LIZIZ && this.LIZJ == c964530b68.LIZJ && this.LIZLLL == c964530b68.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(url=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", forNodePrecreateCount=");
        sb.append(this.LIZJ);
        sb.append(", maxPreloadCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C964530b68() {
        this(null, 0, 3, 3);
    }

    public C964530b68(String str, int i, int i2, int i3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
