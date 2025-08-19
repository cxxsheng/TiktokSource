package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18F2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18F2 {

    @SerializedName("dialog_show_time")
    public final Integer LIZ;

    @SerializedName("dialog_show_count")
    public final Integer LIZIZ;

    @SerializedName("next_request_timestamp")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18F2)) {
            return false;
        }
        C18F2 c18f2 = (C18F2) obj;
        return Intrinsics.areEqual(this.LIZ, c18f2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18f2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18f2.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyBagPopupFrequency(dialogShowTime=");
        sb.append(this.LIZ);
        sb.append(", dialogShowCount=");
        sb.append(this.LIZIZ);
        sb.append(", nextRequestTimestamp=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public C18F2() {
        this(null, null, null);
    }

    public C18F2(Integer num, Integer num2, Long l) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = l;
    }
}
