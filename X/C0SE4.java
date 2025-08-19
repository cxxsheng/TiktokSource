package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0SE4, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SE4 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(float f) {
        DecimalFormat decimalFormat = new DecimalFormat("0.#");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String str = decimalFormat.format(Float.valueOf(f));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static void LIZJ(NLEEditor nleEditor) {
        int i;
        NLETrack next;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
        long duration = nLEModelLJIIIZ.getDuration() / 1000;
        HashMap<String, Object> map = C0SO6.LIZ;
        if (duration == ((Number) C0SO6.LIZ(SettingsKey.MAX_EDIT_VIDEO_LIMIT_TIME_MILLIS, Integer.valueOf(UserPublishActiveness.INVALID_VALUE))).intValue()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLEModelLJIIIZ.LJJJLL().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ2.iterator();
            while (it.hasNext()) {
                NLETrackSlot next2 = it.next();
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                if (nLESegmentVideoDynamicCast != null) {
                    next2.LJJIII(next2.LJIIJJI() + nLESegmentVideoDynamicCast.getAVFile().getDuration());
                    nLESegmentVideoDynamicCast.setTimeClipEnd(nLESegmentVideoDynamicCast.getAVFile().getDuration());
                }
            }
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
            while (true) {
                i = 0;
                if (it2.hasNext()) {
                    next = it2.next();
                    NLETrack nLETrack = next;
                    Intrinsics.checkNotNull(nLETrack);
                    if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.AUDIO) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLETrack nLETrack2 = next;
            if (nLETrack2 != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ()) != null) {
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next3 = it3.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NLETrackSlot nLETrackSlot = next3;
                    NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                    if (nLESegmentAudioDynamicCast != null) {
                        nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + nLESegmentAudioDynamicCast.getAVFile().getDuration());
                        nLESegmentAudioDynamicCast.setTimeClipEnd(nLESegmentAudioDynamicCast.getAVFile().getDuration());
                    }
                    i = i2;
                }
            }
            nleEditor.LIZJ();
        }
    }

    public static boolean LIZIZ(NLETrackSlot nLETrackSlot, FragmentActivity activity) {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLEResourceNode resource;
        String strLJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (nLETrackSlot == null || (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) == null || (resource = nLESegmentVideoDynamicCast.getResource()) == null || (strLJ = resource.LJ()) == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.endsWith$default(strLJ, "_frag_v", false, 2, null);
    }
}
