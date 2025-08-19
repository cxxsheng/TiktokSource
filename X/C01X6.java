package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X6 {

    @SerializedName("card_type")
    public final Integer LIZ;

    @SerializedName("card_option")
    public final List<Object> LIZIZ;

    @SerializedName("after_feedback_show_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X6)) {
            return false;
        }
        C01X6 c01x6 = (C01X6) obj;
        return Intrinsics.areEqual(this.LIZ, c01x6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01x6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01x6.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Object> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NegativeFeedbackOption(cardType=");
        sb.append(this.LIZ);
        sb.append(", cardOption=");
        sb.append(this.LIZIZ);
        sb.append(", showText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C01X6() {
        this(null, null, null);
    }

    public C01X6(Integer num, List<Object> list, String str) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = str;
    }
}
