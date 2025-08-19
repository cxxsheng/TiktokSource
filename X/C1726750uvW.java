package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;

/* renamed from: X.0uvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1726750uvW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudioRecordStatus.values().length];
        try {
            iArr[AudioRecordStatus.RECORD_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.spr.w.RedPacketAudioHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioRecordStatus.RECORD_COMPLETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fun.red.spr.w.RedPacketAudioHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioRecordStatus.RECORD_CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fun.red.spr.w.RedPacketAudioHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioRecordStatus.RRCORD_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fun.red.spr.w.RedPacketAudioHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioRecordStatus.RECORD_INIT_ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.fun.red.spr.w.RedPacketAudioHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
