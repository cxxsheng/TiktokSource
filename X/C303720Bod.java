package X;

import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Bod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C303720Bod {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SceneType.values().length];
        try {
            iArr[SceneType.SCENE_VIDEO_TALKROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.playmode.PlayModeConfig$PAID_LINK$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SceneType.SCENE_AUDIO_TALKROOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.ch.ch.playmode.PlayModeConfig$PAID_LINK$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SceneType.SCENE_INTERACT_AUDIENCE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.ch.ch.playmode.PlayModeConfig$PAID_LINK$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
