package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179101A9x {

    @SerializedName("bottom_layer_height")
    public final int LIZ;

    @SerializedName("bottom_layer_color")
    public final String LIZIZ;

    @SerializedName("top_layer_height")
    public final int LIZJ;

    @SerializedName("top_layer_color")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2179101A9x)) {
            return false;
        }
        C2179101A9x c2179101A9x = (C2179101A9x) obj;
        return this.LIZ == c2179101A9x.LIZ && Intrinsics.areEqual(this.LIZIZ, c2179101A9x.LIZIZ) && this.LIZJ == c2179101A9x.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2179101A9x.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShadowConfig(bottomLayerHeight=");
        sb.append(this.LIZ);
        sb.append(", bottomLayerColor=");
        sb.append(this.LIZIZ);
        sb.append(", topLayerHeight=");
        sb.append(this.LIZJ);
        sb.append(", topLayerColor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C2179101A9x() {
        this(64, null, 44, null);
    }

    public C2179101A9x(int i, String str, int i2, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = str2;
    }
}
