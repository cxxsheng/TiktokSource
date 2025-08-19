package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.025W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025W {

    @SerializedName("take_cash_type")
    public final Integer LIZ;

    @SerializedName("method")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C025W)) {
            return false;
        }
        C025W c025w = (C025W) obj;
        return Intrinsics.areEqual(this.LIZ, c025w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c025w.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoWithDrawBean(take_cash_type=");
        sb.append(this.LIZ);
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C025W() {
        this(-1, null);
    }

    public C025W(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
