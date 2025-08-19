package X;

import com.bytedance.alligator.tools.now.camera.recorder.NowAudioPageEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0mbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1406850mbY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NowAudioPageEvent.values().length];
        try {
            iArr[NowAudioPageEvent.PUBLISH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.not8.NotesMomentAudioComponent$initObserver$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NowAudioPageEvent.RECORD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.all1.t.now.cam1.not8.NotesMomentAudioComponent$initObserver$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
