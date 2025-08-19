package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ER, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ER {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C18ET LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18ER)) {
            return false;
        }
        C18ER c18er = (C18ER) obj;
        return this.LIZ == c18er.LIZ && Intrinsics.areEqual(this.LIZIZ, c18er.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18er.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C18ET c18et = this.LIZJ;
        return iHashCode + (c18et != null ? c18et.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", couponData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final C18ET LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C18ER() {
        this(-1, null, null);
    }

    public C18ER(int i, String str, C18ET c18et) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c18et;
    }
}
