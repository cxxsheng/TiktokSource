package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j7o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273090j7o {

    @SerializedName("data_from")
    public final int LIZ;

    @SerializedName("feedback_id")
    public final int LIZIZ;

    @SerializedName("feedback_data_type")
    public final int[] LIZJ;

    @SerializedName("probe_data_type")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1273090j7o)) {
            return false;
        }
        C1273090j7o c1273090j7o = (C1273090j7o) obj;
        return this.LIZ == c1273090j7o.LIZ && this.LIZIZ == c1273090j7o.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1273090j7o.LIZJ) && this.LIZLLL == c1273090j7o.LIZLLL;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        int[] iArr = this.LIZJ;
        return ((i + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScalpelRecordDataModel(dataFrom=");
        sb.append(this.LIZ);
        sb.append(", feedbackId=");
        sb.append(this.LIZIZ);
        sb.append(", feedbackDataType=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", probeDataType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int[] LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1273090j7o() {
        this(0, 0, null, 0);
    }

    public C1273090j7o(int i, int i2, int[] iArr, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = iArr;
        this.LIZLLL = i3;
    }
}
