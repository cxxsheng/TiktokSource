package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409840FvP {

    @SerializedName("height")
    public final float LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("width")
    public final float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409840FvP)) {
            return false;
        }
        C409840FvP c409840FvP = (C409840FvP) obj;
        return Float.compare(this.LIZ, c409840FvP.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c409840FvP.LIZIZ) && Float.compare(this.LIZJ, c409840FvP.LIZJ) == 0;
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.LIZ) * 31;
        String str = this.LIZIZ;
        return ((iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageStruct(height=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public C409840FvP() {
        this(0.0f, "", 0.0f);
    }

    public C409840FvP(float f, String str, float f2) {
        this.LIZ = f;
        this.LIZIZ = str;
        this.LIZJ = f2;
    }
}
