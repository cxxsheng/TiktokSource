package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioAddOperation;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VERecordData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717390RyI {
    @JvmStatic
    public static void LIZ(VERecordData data, NLEEditor nleEditor) {
        NLEResType nLEResType;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        String str2 = data.concatVideo;
        if (str2 == null) {
            str2 = "";
        }
        nLEResourceAV.LJIILJJIL(str2);
        if (FileUtils.LJIILJJIL(data.concatVideo)) {
            nLEResType = NLEResType.IMAGE;
        } else {
            nLEResType = NLEResType.VIDEO;
        }
        nLEResourceAV.LJIJ(nLEResType);
        nLESegmentVideo.setAVFile(nLEResourceAV);
        nLETrackSlot.LJLIIL(nLESegmentVideo);
        NLETrack nLETrack = new NLETrack();
        C711440Roh.LIZJ(nLETrack);
        nLETrack.LJLIL(true);
        nLETrack.LJJJJ(nLETrackSlot);
        nleEditor.LJIIIZ().LJJJI(nLETrack);
        if (!data.isUseMusic() && (str = data.concatAudio) != null && str.length() != 0) {
            AudioParams audioParams = new AudioParams(AudioParams.Type.ORIGIN);
            audioParams.LIZIZ = data.concatAudio;
            new AudioAddOperation(audioParams, false).LIZJ(nleEditor);
            NLETrack nLETrackLJJJJI = nleEditor.LJIIIZ().LJJJJI("AudioTrackType", "ORIGIN");
            if (nLETrackLJJJJI != null) {
                C711440Roh.LIZJ(nLETrackLJJJJI);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0139  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.InterfaceC714950RuM r26, com.ss.android.vesdk.VERecordData r27, java.util.Map r28, com.bytedance.ies.nle.editor_jni.NLEEditor r29) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C717390RyI.LIZIZ(X.0RuM, com.ss.android.vesdk.VERecordData, java.util.Map, com.bytedance.ies.nle.editor_jni.NLEEditor):void");
    }
}
