package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404270FmQ implements InterfaceC404310FmU {

    @SerializedName("templates")
    public final HashMap<String, C404180FmH> LIZ;

    @SerializedName("support_mather")
    public final List<C1886420z53> LIZIZ;

    @SerializedName("matchers_type")
    public final String LIZJ;

    @SerializedName("ignore_match")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404270FmQ)) {
            return false;
        }
        C404270FmQ c404270FmQ = (C404270FmQ) obj;
        return Intrinsics.areEqual(this.LIZ, c404270FmQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404270FmQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404270FmQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404270FmQ.LIZLLL);
    }

    public final int hashCode() {
        HashMap<String, C404180FmH> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<C1886420z53> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginTemplates(templates=");
        sb.append(this.LIZ);
        sb.append(", supportMather=");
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

    public final HashMap<String, C404180FmH> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC404310FmU
    public final List<C1886420z53> LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC404310FmU
    public final String LJ() {
        return this.LIZJ;
    }

    public C404270FmQ() {
        this(null, null, null, null);
    }

    public C404270FmQ(HashMap<String, C404180FmH> map, List<C1886420z53> list, String str, Boolean bool) {
        this.LIZ = map;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = bool;
    }
}
