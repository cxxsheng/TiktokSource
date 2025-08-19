package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.RecognitionStage;

/* renamed from: X.0lh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1371850lh6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecognitionStage.values().length];
        try {
            iArr[RecognitionStage.SUBTITLE_RECOGNITION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecognitionStage.AUDIO_EXTRACT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleViewComponent$recognizeSubtitleWithSlots$2$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
