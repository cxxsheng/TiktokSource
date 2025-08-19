package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18EV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EV {

    @SerializedName("data")
    public C18EX LIZ;

    @SerializedName("code")
    public int LIZIZ;

    @SerializedName("msg")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18EV)) {
            return false;
        }
        C18EV c18ev = (C18EV) obj;
        return Intrinsics.areEqual(this.LIZ, c18ev.LIZ) && this.LIZIZ == c18ev.LIZIZ && Intrinsics.areEqual(this.LIZJ, c18ev.LIZJ);
    }

    public final int hashCode() {
        C18EX c18ex = this.LIZ;
        int iHashCode = (((c18ex == null ? 0 : c18ex.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponResponse(couponData=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", msg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final C18EX LIZIZ() {
        return this.LIZ;
    }

    public C18EV() {
        this(null, 100, null);
    }

    public C18EV(C18EX c18ex, int i, String str) {
        this.LIZ = c18ex;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
