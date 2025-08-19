package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404260FmP implements InterfaceC404310FmU {

    @SerializedName("contents")
    public final List<C1886420z53> LIZ;

    @SerializedName("matchers_type")
    public final String LIZIZ;

    @SerializedName("ignore_match")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404260FmP)) {
            return false;
        }
        C404260FmP c404260FmP = (C404260FmP) obj;
        return Intrinsics.areEqual(this.LIZ, c404260FmP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404260FmP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404260FmP.LIZJ);
    }

    public final int hashCode() {
        List<C1886420z53> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalMather(supportMather=");
        sb.append(this.LIZ);
        sb.append(", matchersType=");
        sb.append(this.LIZIZ);
        sb.append(", ignoreMatch=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC404310FmU
    public final Boolean LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC404310FmU
    public final List<C1886420z53> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC404310FmU
    public final String LJ() {
        return this.LIZIZ;
    }

    public C404260FmP() {
        this(null, null, null);
    }

    public C404260FmP(List<C1886420z53> list, String str, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = bool;
    }
}
