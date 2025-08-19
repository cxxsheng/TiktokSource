package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ek4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104610ek4 {

    @SerializedName("feedback_type")
    public final Integer LIZ;

    @SerializedName("feedback_popup")
    public final C1143450fki LIZIZ;

    @SerializedName("feedback_toast")
    public final C555801zN LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104610ek4)) {
            return false;
        }
        C1104610ek4 c1104610ek4 = (C1104610ek4) obj;
        return Intrinsics.areEqual(this.LIZ, c1104610ek4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104610ek4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104610ek4.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C1143450fki c1143450fki = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1143450fki == null ? 0 : c1143450fki.hashCode())) * 31;
        C555801zN c555801zN = this.LIZJ;
        return iHashCode2 + (c555801zN != null ? c555801zN.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackSchema(feedback_type=");
        sb.append(this.LIZ);
        sb.append(", feedback_popup=");
        sb.append(this.LIZIZ);
        sb.append(", feedback_toast=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1104610ek4() {
        this(null, null, null);
    }

    public C1104610ek4(Integer num, C1143450fki c1143450fki, C555801zN c555801zN) {
        this.LIZ = num;
        this.LIZIZ = c1143450fki;
        this.LIZJ = c555801zN;
    }
}
