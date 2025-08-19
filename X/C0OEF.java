package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.fuctiontrack.audio.AudioWavePainter;

/* renamed from: X.0OEF, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0OEF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudioWavePainter.WaveType.values().length];
        try {
            iArr[AudioWavePainter.WaveType.LINE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.au.AudioWavePainter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioWavePainter.WaveType.SURFACE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.tr.fuc.au.AudioWavePainter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
