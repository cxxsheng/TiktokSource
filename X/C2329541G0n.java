package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329541G0n {

    @SerializedName("mp_id")
    public final String LIZ;

    @SerializedName("mp_show_name_type")
    public final String LIZIZ;

    @SerializedName("sub_show_module_type")
    public final String LIZJ;

    @SerializedName("sub_show_reason")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2329541G0n)) {
            return false;
        }
        C2329541G0n c2329541G0n = (C2329541G0n) obj;
        return Intrinsics.areEqual(this.LIZ, c2329541G0n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2329541G0n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2329541G0n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2329541G0n.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppProfileCardLogExtraData(mpId=");
        sb.append(this.LIZ);
        sb.append(", mpShowNameType=");
        sb.append(this.LIZIZ);
        sb.append(", subShowModuleType=");
        sb.append(this.LIZJ);
        sb.append(", subShowReason=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C2329541G0n() {
        this(null, null, null, null);
    }

    public C2329541G0n(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
