package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404230FmM implements InterfaceC404300FmT, InterfaceC404320FmV, InterfaceC404310FmU {

    @SerializedName("contents")
    public final List<C1886420z53> LIZ;

    @SerializedName("target_service_id")
    public final String LIZIZ;

    @SerializedName("target_template")
    public final String LIZJ;

    @SerializedName("custom_params")
    public final List<String> LIZLLL;

    @SerializedName("final_params")
    public final HashMap<String, Object> LJ;

    @SerializedName("matchers_type")
    public final String LJFF;

    @SerializedName("ignore_match")
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404230FmM)) {
            return false;
        }
        C404230FmM c404230FmM = (C404230FmM) obj;
        return Intrinsics.areEqual(this.LIZ, c404230FmM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404230FmM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404230FmM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404230FmM.LIZLLL) && Intrinsics.areEqual(this.LJ, c404230FmM.LJ) && Intrinsics.areEqual(this.LJFF, c404230FmM.LJFF) && Intrinsics.areEqual(this.LJI, c404230FmM.LJI);
    }

    public final int hashCode() {
        List<C1886420z53> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        HashMap<String, Object> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJI;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplaceObjTmplModel(supportMather=");
        sb.append(this.LIZ);
        sb.append(", targetServiceId=");
        sb.append(this.LIZIZ);
        sb.append(", targetTemplateName=");
        sb.append(this.LIZJ);
        sb.append(", customParams=");
        sb.append(this.LIZLLL);
        sb.append(", finalParams=");
        sb.append(this.LJ);
        sb.append(", matchersType=");
        sb.append(this.LJFF);
        sb.append(", ignoreMatch=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC404310FmU
    public final Boolean LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC404320FmV
    public final String LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC404310FmU
    public final List<C1886420z53> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC404300FmT
    public final HashMap<String, Object> LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC404310FmU
    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC404300FmT
    public final List<String> getCustomParams() {
        return this.LIZLLL;
    }

    public C404230FmM(List<C1886420z53> list, String str, String str2, List<String> list2, HashMap<String, Object> map, String str3, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = list2;
        this.LJ = map;
        this.LJFF = str3;
        this.LJI = bool;
    }
}
