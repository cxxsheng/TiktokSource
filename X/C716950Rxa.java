package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716950Rxa extends AbstractC712450RqK {
    public final C717020Rxh LIZIZ;

    public C716950Rxa(C717020Rxh params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
    }

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        NLETrack nLETrackLJJJLL;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
        if (nLEModelLJIIIZ != null) {
            nLETrackLJJJLL = nLEModelLJIIIZ.LJJJLL();
        } else {
            nLETrackLJJJLL = null;
        }
        LJII(nLETrackLJJJLL);
    }

    public final void LJII(NLETrack nLETrack) {
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        if (nLETrack != null && (arrayListLJJLIIJ = nLETrack.LJJLIIJ()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                Iterator<C717040Rxj> it2 = this.LIZIZ.LIZ.iterator();
                while (it2.hasNext()) {
                    C717040Rxj next2 = it2.next();
                    C716960Rxb c716960Rxb = next2.LJIILJJIL;
                    if (c716960Rxb != null) {
                        if (!Intrinsics.areEqual(next.getName(), next2.LIZ)) {
                            Intrinsics.checkNotNull(next);
                            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                            if (nLESegmentVideoDynamicCast == null || !nLESegmentVideoDynamicCast.getAVFile().LJ().equals(next2.LJIIL)) {
                            }
                        }
                        NLEVideoAnimation nLEVideoAnimation = new NLEVideoAnimation();
                        nLEVideoAnimation.LJJIJLIJ(c716960Rxb.LIZ * 1000);
                        nLEVideoAnimation.LJJIII(c716960Rxb.LIZIZ * 1000);
                        NLESegmentImageVideoAnimation nLESegmentImageVideoAnimation = new NLESegmentImageVideoAnimation();
                        nLESegmentImageVideoAnimation.LJIIL(c716960Rxb.LIZJ);
                        nLESegmentImageVideoAnimation.LJIILIIL(c716960Rxb.LIZLLL);
                        nLEVideoAnimation.LJJJJ(nLESegmentImageVideoAnimation);
                        next.LJJJJI(nLEVideoAnimation);
                    }
                }
            }
        }
    }
}
