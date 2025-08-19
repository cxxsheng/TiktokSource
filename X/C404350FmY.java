package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404350FmY implements InterfaceC404310FmU {

    @SerializedName("target_format")
    public final String LIZ;

    @SerializedName("replace_formats")
    public final HashSet<String> LIZIZ;

    @SerializedName("contents_v2")
    public final List<C1886420z53> LIZJ;

    @SerializedName("matchers_type")
    public final String LIZLLL;

    @SerializedName("ignore_match")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404350FmY)) {
            return false;
        }
        C404350FmY c404350FmY = (C404350FmY) obj;
        return Intrinsics.areEqual(this.LIZ, c404350FmY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404350FmY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404350FmY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404350FmY.LIZLLL) && Intrinsics.areEqual(this.LJ, c404350FmY.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        HashSet<String> hashSet = this.LIZIZ;
        int iHashCode2 = (iHashCode + (hashSet == null ? 0 : hashSet.hashCode())) * 31;
        List<C1886420z53> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatModel(targetFormat=");
        sb.append(this.LIZ);
        sb.append(", replaceFormats=");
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

    @Override // X.InterfaceC404310FmU
    public final List<C1886420z53> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC404310FmU
    public final String LJ() {
        return this.LIZLLL;
    }

    public C404350FmY() {
        this(null, null, null, null, null);
    }

    public final String LIZIZ(String originFormat) {
        String str;
        Intrinsics.checkNotNullParameter(originFormat, "originFormat");
        HashSet<String> hashSet = this.LIZIZ;
        if (hashSet != null && !hashSet.isEmpty() && this.LIZIZ.contains(originFormat) && (str = this.LIZ) != null) {
            return str;
        }
        return originFormat;
    }

    public C404350FmY(String str, HashSet<String> hashSet, List<C1886420z53> list, String str2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = hashSet;
        this.LIZJ = list;
        this.LIZLLL = str2;
        this.LJ = bool;
    }
}
