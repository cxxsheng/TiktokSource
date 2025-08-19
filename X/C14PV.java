package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PV, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PV {

    @SerializedName("kol_sec_uid")
    public String LIZ;

    @SerializedName("share_type")
    public String LIZIZ;

    @SerializedName("share_sec_uid")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14PV)) {
            return false;
        }
        C14PV c14pv = (C14PV) obj;
        return Intrinsics.areEqual(this.LIZ, c14pv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14pv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14pv.LIZJ);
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
        sb.append("LiveCardReq(roomOwnerSecUid=");
        sb.append(this.LIZ);
        sb.append(", shareType=");
        sb.append(this.LIZIZ);
        sb.append(", shareSecUid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14PV() {
        this("", "", "");
    }

    public final void LIZ(String str) {
        this.LIZ = str;
    }

    public final void LIZIZ(String str) {
        this.LIZJ = str;
    }

    public final void LIZJ(String str) {
        this.LIZIZ = str;
    }

    public C14PV(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
