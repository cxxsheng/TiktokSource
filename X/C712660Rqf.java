package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712660Rqf extends AbstractC712450RqK {
    public final AudioParams LIZIZ;

    public C712660Rqf(AudioParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        String str = this.LIZIZ.LIZJ;
        Intrinsics.checkNotNull(str);
        NLETrackSlot nLETrackSlotLIZ = C1146840fqB.LIZ(nLEModelLJIIIZ, str);
        if (nLETrackSlotLIZ != null) {
            LJII(nLETrackSlotLIZ, this.LIZIZ);
        }
    }

    public static void LJII(NLETrackSlot slot, AudioParams params) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(params, "params");
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        if (nLESegmentAudioDynamicCast != null) {
            nLESegmentAudioDynamicCast.setTimeClipStart(params.LIZLLL * 1000);
            nLESegmentAudioDynamicCast.setTimeClipEnd(params.LJ * 1000);
            if (params.LJIIIIZZ > 0.0d) {
                int i = (params.LJII > 1.0f ? 1 : (params.LJII == 1.0f ? 0 : -1));
            }
            nLESegmentAudioDynamicCast.setVolume(params.LJII);
            nLESegmentAudioDynamicCast.setSpeed(params.LJIIIZ);
            nLESegmentAudioDynamicCast.setKeepTone(params.LJIIJ);
            List<NLEPoint> list = params.LJIIJJI;
            if (list != null) {
                nLESegmentAudioDynamicCast.clearCurveSpeedPoint();
                Iterator<NLEPoint> it = list.iterator();
                while (it.hasNext()) {
                    nLESegmentAudioDynamicCast.addCurveSpeedPoint(it.next());
                }
            }
        }
        slot.LJJJJIZL();
        List<C712830Rqw> list2 = params.LJIILIIL;
        if (list2 != null) {
            Iterator it2 = ((ArrayList) list2).iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
                if (!Intrinsics.areEqual((Object) null, NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER())) {
                    String strNLEFilterName_getAUDIO_FADE_FILTER = NLEEditorJniJNI.NLEFilterName_getAUDIO_FADE_FILTER();
                    Intrinsics.checkNotNullExpressionValue(strNLEFilterName_getAUDIO_FADE_FILTER, "getAUDIO_FADE_FILTER(...)");
                    Intrinsics.areEqual((Object) null, strNLEFilterName_getAUDIO_FADE_FILTER);
                }
                slot.LJJJI(null);
            }
        }
        slot.LJJIJLIJ(params.LJFF * 1000);
        long j = params.LJI;
        long j2 = -2;
        if (j != -2) {
            j2 = j * 1000;
        }
        slot.LJJIII(j2);
    }
}
