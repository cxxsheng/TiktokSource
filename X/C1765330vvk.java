package X;

import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiCameraController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765330vvk implements InterfaceC1758550vko {
    public final /* synthetic */ BizApiCameraController LIZ;

    public C1765330vvk(BizApiCameraController bizApiCameraController) {
        this.LIZ = bizApiCameraController;
    }

    @Override // X.InterfaceC1758550vko
    public final VESize LIZ(List<VESize> list, List<VESize> list2) {
        VESize.Ratio ratioInvoke;
        float f;
        Function0<VESize.Ratio> function0LJIILL = this.LIZ.c.LJIILL();
        if (function0LJIILL == null || (ratioInvoke = function0LJIILL.invoke()) == null) {
            ratioInvoke = VESize.Ratio.RATIO_16_9;
        }
        if (ratioInvoke == VESize.Ratio.RATIO_1_1) {
            f = 1.0f;
        } else if (ratioInvoke == VESize.Ratio.RATIO_4_3) {
            f = 0.75f;
        } else {
            f = 0.5625f;
        }
        VESize vESizeLJJIJIIJIL = this.LIZ.c.LJJIJIIJIL();
        if (vESizeLJJIJIIJIL == null) {
            vESizeLJJIJIIJIL = new VESize(1440, 1920);
        }
        int i = vESizeLJJIJIIJIL.width;
        VESize vESize = new VESize((int) (i / f), i);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (VESize vESize2 : list) {
            arrayList.add(new TEFrameSizei(vESize2.width, vESize2.height));
        }
        VESize vESizeSelectBestSize = VEUtils.selectBestSize(arrayList, vESize, ratioInvoke);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoShoot selectBestSize: ratio:");
        sb.append(ratioInvoke);
        sb.append(", inSize:");
        sb.append(vESizeLJJIJIIJIL);
        sb.append(", reqSize:");
        sb.append(vESize);
        sb.append(", support:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        sb.append(",  ret:");
        sb.append(vESizeSelectBestSize);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        Function3<VESize, List<? extends VESize>, Integer, VESize> function3LJJIIZI = this.LIZ.c.LJJIIZI();
        if (function3LJJIIZI != null) {
            Intrinsics.checkNotNull(vESizeSelectBestSize);
            Intrinsics.checkNotNull(list);
            VESize vESizeInvoke = function3LJJIIZI.invoke(vESizeSelectBestSize, list, Integer.valueOf(this.LIZ.getCameraPosition()));
            if (vESizeInvoke != null) {
                return vESizeInvoke;
            }
        }
        return vESizeSelectBestSize;
    }
}
