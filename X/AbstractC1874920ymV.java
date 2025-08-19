package X;

import cn.everphoto.core.localmedia.Asset;
import com.ss.android.ttve.model.VEMomentsBimInputImage;
import com.ss.android.ttve.model.VEMomentsBimInputVideo;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.vesdk.VEMomentsAlgorithm;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* renamed from: X.0ymV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1874920ymV {
    public final float[] LIZ = null;
    public final VEMomentsAlgorithm LIZIZ = new VEMomentsAlgorithm();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(1));

    public abstract VEMomentsBimResult LIZIZ(VEMomentsBimInputImage vEMomentsBimInputImage, int i);

    public abstract VEMomentsBimResult LIZLLL(VEMomentsBimInputVideo vEMomentsBimInputVideo, int i, boolean z);

    public abstract int[] LJ(Asset asset);

    public final void release() {
        this.LIZIZ.destroyAlgorithm();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e8 A[Catch: Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:8:0x0026, B:13:0x0047, B:18:0x0087, B:20:0x00c4, B:22:0x00cd, B:24:0x00e8, B:25:0x00fa, B:26:0x0118, B:27:0x0119, B:33:0x0131, B:38:0x013f, B:40:0x014f, B:44:0x01a3, B:46:0x01a7, B:43:0x0195, B:48:0x01bf, B:49:0x01c6, B:37:0x013d, B:34:0x0134, B:35:0x0137, B:36:0x013a), top: B:53:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ttve.model.VEMomentsBimResult LIZJ(cn.everphoto.core.localmedia.Asset r34, final int r35, long r36) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1874920ymV.LIZJ(cn.everphoto.core.localmedia.Asset, int, long):com.ss.android.ttve.model.VEMomentsBimResult");
    }
}
