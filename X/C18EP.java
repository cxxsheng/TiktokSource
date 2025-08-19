package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18EP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EP {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C18ES LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18EP)) {
            return false;
        }
        C18EP c18ep = (C18EP) obj;
        return this.LIZ == c18ep.LIZ && Intrinsics.areEqual(this.LIZIZ, c18ep.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18ep.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C18ES c18es = this.LIZJ;
        return iHashCode + (c18es != null ? c18es.hashCode() : 0);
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

    public final C18ES LIZIZ() {
        return this.LIZJ;
    }

    public C18EP() {
        this(-1, null, null);
    }

    public C18EP(int i, String str, C18ES c18es) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c18es;
    }
}
