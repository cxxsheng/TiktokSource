package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807510VfG {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("link")
    public final String LIZIZ;

    @SerializedName("high_light")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C807510VfG)) {
            return false;
        }
        C807510VfG c807510VfG = (C807510VfG) obj;
        return Intrinsics.areEqual(this.LIZ, c807510VfG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c807510VfG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c807510VfG.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Button(text=");
        sb.append(this.LIZ);
        sb.append(", link=");
        sb.append(this.LIZIZ);
        sb.append(", highlight=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C807510VfG() {
        this(null, null, null);
    }

    public C807510VfG(String str, String str2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
    }
}
