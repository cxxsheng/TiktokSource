package X;

import Y.AObjectS287S0000000_16;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765320vvj implements InterfaceC1758550vko {
    public final Pair<Integer, Integer> LIZ;
    public final VESize.Ratio LIZIZ;
    public final int LIZJ;
    public final Function3<VESize, List<? extends VESize>, Integer, VESize> LIZLLL;
    public InterfaceC1758550vko LJ;

    @Override // X.InterfaceC1758550vko
    public final VESize LIZ(List<VESize> list, List<VESize> list2) {
        float f;
        InterfaceC1758550vko interfaceC1758550vko = this.LJ;
        if (interfaceC1758550vko != null) {
            Intrinsics.checkNotNull(interfaceC1758550vko);
            VESize vESizeLIZ = interfaceC1758550vko.LIZ(list, list2);
            Intrinsics.checkNotNullExpressionValue(vESizeLIZ, "setPictureSize(...)");
            return vESizeLIZ;
        }
        VESize vESize = new VESize(this.LIZ.getSecond().intValue(), this.LIZ.getFirst().intValue());
        VESize.Ratio ratio = this.LIZIZ;
        if (ratio == VESize.Ratio.RATIO_1_1) {
            f = 1.0f;
        } else if (ratio == VESize.Ratio.RATIO_4_3) {
            f = 0.75f;
        } else {
            f = 0.5625f;
        }
        int i = vESize.width;
        VESize vESize2 = new VESize((int) (i / f), i);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (VESize vESize3 : list) {
            arrayList.add(new TEFrameSizei(vESize3.width, vESize3.height));
        }
        VESize vESizeSelectBestSize = VEUtils.selectBestSize(arrayList, vESize2, ratio);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoShoot selectBestSize: ratio:");
        sb.append(ratio);
        sb.append(", inSize:");
        sb.append(vESize);
        sb.append(", reqSize:");
        sb.append(vESize2);
        sb.append(", support:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        sb.append(",  ret:");
        sb.append(vESizeSelectBestSize);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        Function3<VESize, List<? extends VESize>, Integer, VESize> function3 = this.LIZLLL;
        if (function3 != null) {
            Intrinsics.checkNotNull(vESizeSelectBestSize);
            VESize vESizeInvoke = function3.invoke(vESizeSelectBestSize, list, Integer.valueOf(this.LIZJ));
            if (vESizeInvoke != null) {
                return vESizeInvoke;
            }
        }
        Intrinsics.checkNotNull(vESizeSelectBestSize);
        return vESizeSelectBestSize;
    }

    public C1765320vvj(Pair takeHDPhotoResolution, VESize.Ratio takeHDPhotoRatio, int i, AObjectS287S0000000_16 aObjectS287S0000000_16) {
        Intrinsics.checkNotNullParameter(takeHDPhotoResolution, "takeHDPhotoResolution");
        Intrinsics.checkNotNullParameter(takeHDPhotoRatio, "takeHDPhotoRatio");
        this.LIZ = takeHDPhotoResolution;
        this.LIZIZ = takeHDPhotoRatio;
        this.LIZJ = i;
        this.LIZLLL = aObjectS287S0000000_16;
    }
}
