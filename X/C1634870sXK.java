package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634870sXK {
    public final List<C1638970sdw> LIZ;
    public final List<C1638980sdx> LIZIZ;
    public final C1634820sXF LIZJ;
    public final C1634860sXJ LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1634870sXK)) {
            return false;
        }
        C1634870sXK c1634870sXK = (C1634870sXK) obj;
        return Intrinsics.areEqual(this.LIZ, c1634870sXK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1634870sXK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1634870sXK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1634870sXK.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C1634820sXF c1634820sXF = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1634820sXF == null ? 0 : c1634820sXF.hashCode())) * 31;
        C1634860sXJ c1634860sXJ = this.LIZLLL;
        return iHashCode2 + (c1634860sXJ != null ? c1634860sXJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetEffectMessageInfo(imageInfoList=");
        sb.append(this.LIZ);
        sb.append(", textInfoList=");
        sb.append(this.LIZIZ);
        sb.append(", textPrivilegeInfo=");
        sb.append(this.LIZJ);
        sb.append(", textPrivilegeDressInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1634870sXK(List<C1638970sdw> imageInfoList, List<C1638980sdx> textInfoList, C1634820sXF c1634820sXF, C1634860sXJ c1634860sXJ) {
        Intrinsics.checkNotNullParameter(imageInfoList, "imageInfoList");
        Intrinsics.checkNotNullParameter(textInfoList, "textInfoList");
        this.LIZ = imageInfoList;
        this.LIZIZ = textInfoList;
        this.LIZJ = c1634820sXF;
        this.LIZLLL = c1634860sXJ;
    }
}
