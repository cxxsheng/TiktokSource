package X;

import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.vesdk.VEImage;
import kotlin.coroutines.Continuation;

/* renamed from: X.0wFC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777390wFC extends AbstractC972770bJQ {
    @Override // X.AbstractC972770bJQ
    public final Object LIZ(C1777330wF6 c1777330wF6, Continuation continuation) {
        VEImage vEImage;
        TEImageInterface tEImageInterface;
        C1777350wF8 c1777350wF8LIZ = c1777330wF6.LIZ.LIZ();
        C1777180wEr c1777180wEr = c1777350wF8LIZ.LJFF;
        c1777330wF6.LIZIZ.LIZLLL(c1777350wF8LIZ.LJI);
        C1777440wFH c1777440wFHLIZJ = c1777330wF6.LIZIZ.LIZJ(true, false);
        if (c1777440wFHLIZJ == null || (c1777440wFHLIZJ.LJ == 1.0f && c1777440wFHLIZJ.LJFF == 1.0f)) {
            return new C1777240wEx() { // from class: X.0wEw
            };
        }
        float f = 1 / c1777180wEr.LJIIIIZZ;
        C1777550wFS c1777550wFS = c1777330wF6.LIZIZ;
        float f2 = c1777440wFHLIZJ.LIZ;
        float f3 = c1777440wFHLIZJ.LIZIZ;
        C1777560wFT c1777560wFT = c1777550wFS.LIZ;
        if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null && (tEImageInterface = vEImage.LJIIIZ) != null) {
            tEImageInterface.scaleCanvas("canvas_scale", f, f, f2, f3);
        }
        c1777330wF6.LIZIZ.LIZIZ();
        return new C1777240wEx() { // from class: X.0wEw
        };
    }
}
