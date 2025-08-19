package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent;

/* renamed from: X.0hOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1206660hOf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayingStatusStopEvent.Code.values().length];
        try {
            iArr[PlayingStatusStopEvent.Code.STOP_NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.tts1.SearchAiTTS$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayingStatusStopEvent.Code.STOP_INTERRUPT_BY_GLOBAL_PLAY_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.tts1.SearchAiTTS$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayingStatusStopEvent.Code.STOP_INTERRUPT_BY_SDK_CHANGE_STATUS_KEY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.tts1.SearchAiTTS$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
