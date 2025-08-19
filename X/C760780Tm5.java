package X;

import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;

/* renamed from: X.0Tm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760780Tm5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(InterfaceC741680SwN interfaceC741680SwN, Pair pair, Pair pair2, InterfaceC762500Tor interfaceC762500Tor, String str) {
        boolean z;
        if (((Number) pair.getFirst()).intValue() / ((Number) pair.getSecond()).intValue() == 0.5625f) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC761140Tmf.LIZ.getClass();
        float fLIZ = C761130Tme.LIZ(pair, pair2, z);
        InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ();
        ClipTransformDecoration clipTransformDecorationLJIL = interfaceC732090SguLJJLIIIIJ.LJIL();
        if (clipTransformDecorationLJIL.getFitScale() != fLIZ) {
            interfaceC732090SguLJJLIIIIJ.LIZ(clipTransformDecorationLJIL.getScale() * (fLIZ / clipTransformDecorationLJIL.getFitScale()), fLIZ);
        }
        C762070ToA c762070ToA = C761400Tn5.LIZ;
        PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi(str, C761230Tmo.LIZ(RenderBuz.NOTE, RenderOp.UPDATE), new C762170ToK(pair, pair2, 4), false, 24), interfaceC762500Tor);
        InterfaceC762350Toc interfaceC762350TocLJJIII = interfaceC741680SwN.getEditor().LJIIJ().LJJIII();
        PreviewRenderInfo previewInfo = interfaceC762350TocLJJIII.getPreviewInfo();
        if (previewInfo.getCanvasWidthOnSurface() != previewRenderInfoLIZ.getCanvasWidthOnSurface() || previewInfo.getCanvasHeightOnSurface() != previewRenderInfoLIZ.getCanvasHeightOnSurface() || previewInfo.getOriginWidthOnSurface() != previewRenderInfoLIZ.getOriginWidthOnSurface() || previewInfo.getOriginalHeightOnSurface() != previewRenderInfoLIZ.getOriginalHeightOnSurface()) {
            interfaceC762350TocLJJIII.LIZIZ(previewRenderInfoLIZ, false, false);
        }
    }
}
