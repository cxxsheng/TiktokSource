package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WDD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WDD {

    @SerializedName("bind_payment_log_key")
    public final String LIZ;

    @SerializedName("open_button_log_key")
    public final String LIZIZ;

    @SerializedName("bottom_text_log_key")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WDD)) {
            return false;
        }
        C0WDD c0wdd = (C0WDD) obj;
        return Intrinsics.areEqual(this.LIZ, c0wdd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wdd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0wdd.LIZJ);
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
        sb.append("LogExtra(bindPaymentLogKey=");
        sb.append(this.LIZ);
        sb.append(", openButtonLogKey=");
        sb.append(this.LIZIZ);
        sb.append(", bottomTextLogKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0WDD() {
        this(null, null, null);
    }

    public C0WDD(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
