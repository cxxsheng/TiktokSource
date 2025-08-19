package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.audiocomment.recorder.AudioRecordStatus;

/* renamed from: X.0dgn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1064140dgn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudioRecordStatus.values().length];
        try {
            iArr[AudioRecordStatus.RRCORD_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.ke.AudioCommentRecordingAnimModule2$mAudioRecorderService$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioRecordStatus.RECORD_COMPLETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.aud5.ke.AudioCommentRecordingAnimModule2$mAudioRecorderService$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioRecordStatus.RECORD_CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com4.aud5.ke.AudioCommentRecordingAnimModule2$mAudioRecorderService$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
