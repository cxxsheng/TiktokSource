package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;

/* renamed from: X.0vYU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1750910vYU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudioPlayStatus.values().length];
        try {
            iArr[AudioPlayStatus.PLAY_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.PLAY_PROGRESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.PLAY_PAUSE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.DOWN_START.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.DOWN_PROGRESS.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.DOWN_COMPLETE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.PLAY_PREPARE_START.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.PLAY_PREPARE_SUCCESS.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.DOWN_ERROR.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.PLAY_ON_ERROR.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.PLAY_ON_COMPLETE.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioPlayStatus.PLAY_STOP.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.sir.ce.AudioSireCell$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
