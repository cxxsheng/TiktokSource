package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649710svG {
    public final int[] LIZ;
    public final int[] LIZIZ;
    public final IImageModel LIZJ;
    public final String LIZLLL;
    public final IImageModel LJ;
    public final List<Long> LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1649710svG)) {
            return false;
        }
        C1649710svG c1649710svG = (C1649710svG) obj;
        return Intrinsics.areEqual(this.LIZ, c1649710svG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1649710svG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1649710svG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1649710svG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1649710svG.LJ) && Intrinsics.areEqual(this.LJFF, c1649710svG.LJFF) && Intrinsics.areEqual(this.LJI, c1649710svG.LJI) && Intrinsics.areEqual(this.LJII, c1649710svG.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.LIZ) * 31) + Arrays.hashCode(this.LIZIZ)) * 31;
        IImageModel iImageModel = this.LIZJ;
        int iHashCode2 = (((iHashCode + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        IImageModel iImageModel2 = this.LJ;
        return ((((((iHashCode2 + (iImageModel2 != null ? iImageModel2.hashCode() : 0)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionInfo(sectionBgStartColor=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", sectionBgEndColor=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", sectionHeaderImg=");
        sb.append(this.LIZJ);
        sb.append(", entranceText=");
        sb.append(this.LIZLLL);
        sb.append(", entranceIconImg=");
        sb.append(this.LJ);
        sb.append(", gifts=");
        sb.append(this.LJFF);
        sb.append(", sectionName=");
        sb.append(this.LJI);
        sb.append(", entranceSchema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1649710svG(int[] sectionBgStartColor, int[] sectionBgEndColor, IImageModel iImageModel, String entranceText, IImageModel iImageModel2, List<Long> gifts, String sectionName, String entranceSchema) {
        Intrinsics.checkNotNullParameter(sectionBgStartColor, "sectionBgStartColor");
        Intrinsics.checkNotNullParameter(sectionBgEndColor, "sectionBgEndColor");
        Intrinsics.checkNotNullParameter(entranceText, "entranceText");
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(entranceSchema, "entranceSchema");
        this.LIZ = sectionBgStartColor;
        this.LIZIZ = sectionBgEndColor;
        this.LIZJ = iImageModel;
        this.LIZLLL = entranceText;
        this.LJ = iImageModel2;
        this.LJFF = gifts;
        this.LJI = sectionName;
        this.LJII = entranceSchema;
    }
}
