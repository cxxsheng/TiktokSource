package X;

import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackAlgorithm;
import com.bytedance.ies.nle.editor_jni.NLETrackMV;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nlemediajava.Scene;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095120eUl {
    public static final Scene LIZ(NLEModel nleModel) {
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLETrack next;
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "nleModel.tracks");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            nLESegmentLJJLIIIJILLIZJL = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                if (nLETrack.LJJLIIIJ() && nLETrack.getEnable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (NLETrackMV.LJLJJLL(nLETrack2) != null) {
            return Scene.MV;
        }
        long jNLETrackAlgorithm_dynamicCast = NLEEditorJniJNI.NLETrackAlgorithm_dynamicCast(NLENode.getCPtr(nLETrack2), nLETrack2);
        if (jNLETrackAlgorithm_dynamicCast == 0) {
            if (nLETrack2 != null && (nLETrackSlotLJJLIIIJL = nLETrack2.LJJLIIIJL(0)) != null) {
                nLESegmentLJJLIIIJILLIZJL = nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL();
            }
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
            if (nLESegmentVideoDynamicCast != null && nLESegmentVideoDynamicCast.getCanvasStyle() != null) {
                return Scene.CANVAS;
            }
            return Scene.DEFAULT;
        }
        new NLETrackAlgorithm(jNLETrackAlgorithm_dynamicCast, true);
        return Scene.ALGORITHM;
    }

    public static final boolean LIZIZ(NLEModel nleModel) {
        String extra;
        NLETrack next;
        String extra2;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "nleModel.tracks");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            extra = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                if (nLETrack.LJJLIIIJ() && nLETrack.getEnable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 == null) {
            extra2 = null;
        } else {
            extra2 = nLETrack2.getExtra("business");
        }
        if (Intrinsics.areEqual(extra2, "smartmovie")) {
            return true;
        }
        if (nLETrack2 != null) {
            extra = nLETrack2.getExtra("business");
        }
        if (Intrinsics.areEqual(extra, "cutsame")) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(NLEModel nleModel) {
        String extra;
        NLETrack next;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "nleModel.tracks");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            extra = null;
            if (it.hasNext()) {
                next = it.next();
                NLETrack nLETrack = next;
                if (nLETrack.LJJLIIIJ() && nLETrack.getEnable()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack2 = next;
        if (nLETrack2 != null && (nLETrackSlotLJJLIIIJL = nLETrack2.LJJLIIIJL(0)) != null) {
            nLESegmentLJJLIIIJILLIZJL = nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL();
        } else {
            nLESegmentLJJLIIIJILLIZJL = null;
        }
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLESegmentLJJLIIIJILLIZJL);
        if (nLESegmentVideoDynamicCast == null) {
            return false;
        }
        NLEStyCanvas canvasStyle = nLESegmentVideoDynamicCast.getCanvasStyle();
        if (canvasStyle != null) {
            extra = canvasStyle.getExtra("IS_SCENE_CANVAS_DMT");
        }
        return Intrinsics.areEqual(extra, "true");
    }
}
