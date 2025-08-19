package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRF {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final C754640TcB LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TRF)) {
            return false;
        }
        C0TRF c0trf = (C0TRF) obj;
        return Intrinsics.areEqual(this.LIZ, c0trf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0trf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0trf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0trf.LIZLLL) && this.LJ == c0trf.LJ && Intrinsics.areEqual(this.LJFF, c0trf.LJFF) && Intrinsics.areEqual(this.LJI, c0trf.LJI) && Intrinsics.areEqual(this.LJII, c0trf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0trf.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C754640TcB c754640TcB = this.LJIIIIZZ;
        return iHashCode3 + (c754640TcB != null ? c754640TcB.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoQualityEditKeyParams(materialType=");
        sb.append(this.LIZ);
        sb.append(", materialIdList=");
        sb.append(this.LIZIZ);
        sb.append(", editPreviewResolution=");
        sb.append(this.LIZJ);
        sb.append(", editSurfaceResolution=");
        sb.append(this.LIZLLL);
        sb.append(", isEdit=");
        sb.append(this.LJ);
        sb.append(", packUuid=");
        sb.append(this.LJFF);
        sb.append(", renderChangeBuz=");
        sb.append(this.LJI);
        sb.append(", renderChangeOp=");
        sb.append(this.LJII);
        sb.append(", wyswygSize=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public C0TRF(String materialType, List<String> materialIdList, String editPreviewResolution, String editSurfaceResolution, boolean z, String packUuid, String str, String str2, C754640TcB c754640TcB) {
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        Intrinsics.checkNotNullParameter(materialIdList, "materialIdList");
        Intrinsics.checkNotNullParameter(editPreviewResolution, "editPreviewResolution");
        Intrinsics.checkNotNullParameter(editSurfaceResolution, "editSurfaceResolution");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        this.LIZ = materialType;
        this.LIZIZ = materialIdList;
        this.LIZJ = editPreviewResolution;
        this.LIZLLL = editSurfaceResolution;
        this.LJ = z;
        this.LJFF = packUuid;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = c754640TcB;
    }
}
