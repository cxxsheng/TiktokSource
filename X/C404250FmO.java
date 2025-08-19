package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404250FmO implements InterfaceC404310FmU {

    @SerializedName("support_mather")
    public final List<C1886420z53> LIZ;

    @SerializedName("target_quality")
    public final Integer LIZIZ;

    @SerializedName("matchers_type")
    public final String LIZJ;

    @SerializedName("ignore_match")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404250FmO)) {
            return false;
        }
        C404250FmO c404250FmO = (C404250FmO) obj;
        return Intrinsics.areEqual(this.LIZ, c404250FmO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404250FmO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404250FmO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404250FmO.LIZLLL);
    }

    public final int hashCode() {
        List<C1886420z53> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECImageCustomDecodeRGBConfig(supportMather=");
        sb.append(this.LIZ);
        sb.append(", targetQuality=");
        sb.append(this.LIZIZ);
        sb.append(", matchersType=");
        sb.append(this.LIZJ);
        sb.append(", ignoreMatch=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC404310FmU
    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC404310FmU
    public final List<C1886420z53> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC404310FmU
    public final String LJ() {
        return this.LIZJ;
    }

    public C404250FmO() {
        this(null, null, null, null);
    }

    public C404250FmO(List<C1886420z53> list, Integer num, String str, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = bool;
    }
}
