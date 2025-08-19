package X;

import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0C0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C310970C0u {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoShowMode.values().length];
        try {
            iArr[VideoShowMode.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.em.VideoTalkDynamicEmojiDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoShowMode.DIGIT_AVATAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.vid5.em.VideoTalkDynamicEmojiDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
