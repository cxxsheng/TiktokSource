package X;

import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Boc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C303710Boc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SceneType.values().length];
        try {
            iArr[SceneType.SCENE_VIDEO_TALKROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.playmode.PlayModeConfig$THEMED_COMPETITION$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SceneType.SCENE_AUDIO_TALKROOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.ch.ch.playmode.PlayModeConfig$THEMED_COMPETITION$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
