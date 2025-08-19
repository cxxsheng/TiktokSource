package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722390uoU {

    @SerializedName("start_color")
    public String LIZ;

    @SerializedName("end_color")
    public String LIZIZ;

    @SerializedName("demo_color")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1722390uoU)) {
            return false;
        }
        C1722390uoU c1722390uoU = (C1722390uoU) obj;
        return Intrinsics.areEqual(this.LIZ, c1722390uoU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1722390uoU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1722390uoU.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleColor(startColor=");
        sb.append(this.LIZ);
        sb.append(", endColor=");
        sb.append(this.LIZIZ);
        sb.append(", demoColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1722390uoU() {
        this("FF6675FF", "FF0A8BFF", "FF0A8BFF");
    }

    public C1722390uoU(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
