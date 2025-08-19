package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C710090RmW {
    public static final void LIZ(NLEModel nLEModel, Boolean bool) {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLETrack nLETrackLJJJLL = nLEModel.LJJJLL();
        if (nLETrackLJJJLL.LJJLIIIJLLLLLLLZ() != null && bool != null && nLETrackLJJJLL.LJJLIIIJLLLLLLLZ().size() > 0 && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackLJJJLL.LJJLIIIJL(0).LJJLIIIJILLIZJL())) != null) {
            if (nLESegmentVideoDynamicCast.getCanvasStyle() == null) {
                nLESegmentVideoDynamicCast.setCanvasStyle(new NLEStyCanvas());
                return;
            }
            NLEStyCanvas nLEStyCanvasLIZ = NLEStyCanvas.LIZ(nLESegmentVideoDynamicCast.getCanvasStyle());
            Intrinsics.checkNotNullExpressionValue(nLEStyCanvasLIZ, "dynamicCast(...)");
            C712030Rpe.LJJIIJ(nLEStyCanvasLIZ, bool.booleanValue());
        }
    }
}
