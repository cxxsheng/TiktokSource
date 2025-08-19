package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930010aCS {

    @SerializedName("address_type")
    public int LIZ;

    @SerializedName("address_strategy")
    public String LIZIZ;

    @SerializedName("address_id")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C930010aCS)) {
            return false;
        }
        C930010aCS c930010aCS = (C930010aCS) obj;
        return this.LIZ == c930010aCS.LIZ && Intrinsics.areEqual(this.LIZIZ, c930010aCS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c930010aCS.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddressStruct(addressType=");
        sb.append(this.LIZ);
        sb.append(", addressStrategy=");
        sb.append(this.LIZIZ);
        sb.append(", addressId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C930010aCS() {
        this(0, "", "");
    }

    public final void LIZ(String str) {
        this.LIZJ = str;
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZJ(int i) {
        this.LIZ = i;
    }

    public C930010aCS(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
