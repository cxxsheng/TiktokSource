package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2121608Ct {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("data")
    public final C2121508Cs LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2121608Ct)) {
            return false;
        }
        C2121608Ct c2121608Ct = (C2121608Ct) obj;
        return this.LIZ == c2121608Ct.LIZ && Intrinsics.areEqual(this.LIZIZ, c2121608Ct.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C2121508Cs c2121508Cs = this.LIZIZ;
        return i + (c2121508Cs == null ? 0 : c2121508Cs.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HideCoinResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", hideCoinData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2121508Cs LIZ() {
        return this.LIZIZ;
    }

    public C2121608Ct() {
        this(0, null);
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C2121608Ct(int i, C2121508Cs c2121508Cs) {
        this.LIZ = i;
        this.LIZIZ = c2121508Cs;
    }
}
