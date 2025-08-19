package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.085o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21029085o {

    @SerializedName("err_no")
    public final Integer LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21029085o)) {
            return false;
        }
        C21029085o c21029085o = (C21029085o) obj;
        return Intrinsics.areEqual(this.LIZ, c21029085o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21029085o.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoWithDraw(errNo=");
        sb.append(this.LIZ);
        sb.append(", errTips=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C21029085o() {
        this(-1, null);
    }

    public final boolean LIZJ() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public C21029085o(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
