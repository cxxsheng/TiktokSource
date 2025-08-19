package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile.SingleImageOptimizedRatioTransformOperation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752870TYk implements InterfaceC756320Tet {
    public final InfiniPackData LIZ;
    public final Float LIZIZ;

    @Override // X.InterfaceC756320Tet
    public final String LIZ() {
        return "FourToThree";
    }

    @Override // X.InterfaceC756320Tet
    public final boolean LIZIZ() {
        return this.LIZ.getSyntheticData().is4To3Mode();
    }

    @Override // X.InterfaceC756320Tet
    public final void LIZJ(C756310Tes nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        SingleImageOptimizedRatioTransformOperation singleImageOptimizedRatioTransformOperation = new SingleImageOptimizedRatioTransformOperation(0.75f, this.LIZIZ);
        NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        singleImageOptimizedRatioTransformOperation.LIZJ(nLEModelLJIIIZ);
        nleEditor.LIZJ();
    }

    public C752870TYk(InfiniPackData packData, Float f) {
        Intrinsics.checkNotNullParameter(packData, "packData");
        this.LIZ = packData;
        this.LIZIZ = f;
    }
}
