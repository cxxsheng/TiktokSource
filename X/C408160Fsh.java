package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408160Fsh {

    @SerializedName("to_identity_id")
    public final String LIZ;

    @SerializedName("conv_id")
    public final String LIZIZ;

    @SerializedName("conv_short_id")
    public final String LIZJ;

    @SerializedName("relation_cycle_day")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408160Fsh)) {
            return false;
        }
        C408160Fsh c408160Fsh = (C408160Fsh) obj;
        return Intrinsics.areEqual(this.LIZ, c408160Fsh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408160Fsh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408160Fsh.LIZJ) && this.LIZLLL == c408160Fsh.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TicketInfo(toIdentityId=");
        sb.append(this.LIZ);
        sb.append(", convId=");
        sb.append(this.LIZIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZJ);
        sb.append(", relationCycleDay=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C408160Fsh() {
        this(null, null, null, 0);
    }

    public C408160Fsh(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }
}
