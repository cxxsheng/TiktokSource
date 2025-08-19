package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C810502zM {

    @SerializedName("allowance_amount")
    public final Integer LIZ;

    @SerializedName("allowance_desc")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C810502zM)) {
            return false;
        }
        C810502zM c810502zM = (C810502zM) obj;
        return Intrinsics.areEqual(this.LIZ, c810502zM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c810502zM.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllowanceInfo(allowanceAmount=");
        sb.append(this.LIZ);
        sb.append(", allowanceDesc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public C810502zM() {
        this(0, null);
    }

    public C810502zM(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
