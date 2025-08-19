package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.core.audio.AudioMode;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P2Z, reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class C0P2Z {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudioMode.values().length];
        try {
            iArr[AudioMode.MODE_MIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.au.AudioManager_live_link_kmp_implKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioMode.MODE_VOICE_COMMUNICATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.im.co.au.AudioManager_live_link_kmp_implKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudioMode.MODE_VOICE_CALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.l.liv92.km.im.co.au.AudioManager_live_link_kmp_implKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
