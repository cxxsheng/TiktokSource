package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404240FmN implements InterfaceC404310FmU, InterfaceC404320FmV {

    @SerializedName("target_template")
    public final String LIZ;

    @SerializedName("target_service_id")
    public final String LIZIZ;

    @SerializedName("contents")
    public final List<C1886420z53> LIZJ;

    @SerializedName("matchers_type")
    public final String LIZLLL;

    @SerializedName("ignore_match")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404240FmN)) {
            return false;
        }
        C404240FmN c404240FmN = (C404240FmN) obj;
        return Intrinsics.areEqual(this.LIZ, c404240FmN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404240FmN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404240FmN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404240FmN.LIZLLL) && Intrinsics.areEqual(this.LJ, c404240FmN.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1886420z53> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OldTargetTemplate(targetTemplateName=");
        sb.append(this.LIZ);
        sb.append(", targetServiceId=");
        sb.append(this.LIZIZ);
        sb.append(", supportMather=");
        sb.append(this.LIZJ);
        sb.append(", matchersType=");
        sb.append(this.LIZLLL);
        sb.append(", ignoreMatch=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC404310FmU
    public final Boolean LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC404320FmV
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC404310FmU
    public final List<C1886420z53> LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC404310FmU
    public final String LJ() {
        return this.LIZLLL;
    }

    public C404240FmN(String str, String str2, List<C1886420z53> list, String str3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = str3;
        this.LJ = bool;
    }
}
