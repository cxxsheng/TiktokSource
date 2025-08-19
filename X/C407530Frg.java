package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407530Frg {

    @SerializedName("info")
    public final C19589311do LIZ;

    @SerializedName("status_code")
    public final int LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407530Frg)) {
            return false;
        }
        C407530Frg c407530Frg = (C407530Frg) obj;
        return Intrinsics.areEqual(this.LIZ, c407530Frg.LIZ) && this.LIZIZ == c407530Frg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c407530Frg.LIZJ);
    }

    public final int hashCode() {
        C19589311do c19589311do = this.LIZ;
        int iHashCode = (((c19589311do == null ? 0 : c19589311do.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseAppInfoResponse(info=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19589311do LIZ() {
        return this.LIZ;
    }

    public C407530Frg(C19589311do c19589311do, int i, String str) {
        this.LIZ = c19589311do;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
