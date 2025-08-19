package X;

import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711920RpT {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(NLETrack track) {
        NLEResType nLEResTypeLJIIIIZZ;
        NLEResourceAV aVFile;
        Intrinsics.checkNotNullParameter(track, "track");
        if (track.LJJLJ() != NLETrackType.AUDIO) {
            return false;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = track.LJJLIIJ();
        if (arrayListLJJLIIJ != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null && (aVFile = nLESegmentAudioDynamicCast.getAVFile()) != null) {
                    nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
                } else {
                    nLEResTypeLJIIIIZZ = null;
                }
                if (nLEResTypeLJIIIIZZ != NLEResType.KARAOKE_USER_AUDIO) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }
}
