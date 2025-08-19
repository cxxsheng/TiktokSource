package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vU7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748200vU7 {

    @SerializedName("text_color")
    public String LIZ;

    @SerializedName("offset_horizontal")
    public Float LIZIZ;

    @SerializedName("offset_vertical")
    public Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748200vU7)) {
            return false;
        }
        C1748200vU7 c1748200vU7 = (C1748200vU7) obj;
        return Intrinsics.areEqual(this.LIZ, c1748200vU7.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1748200vU7.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1748200vU7.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleResourceConfigStruct(textColor=");
        sb.append(this.LIZ);
        sb.append(", horOff=");
        sb.append(this.LIZIZ);
        sb.append(", verOff=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Float LIZJ() {
        return this.LIZJ;
    }

    public C1748200vU7() {
        this(null, null, null);
    }

    public C1748200vU7(String str, Float f, Float f2) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
