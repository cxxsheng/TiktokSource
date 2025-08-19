package X;

import com.aweme.im.platform.host.business.push.Scene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C773980UHp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Scene.values().length];
        try {
            iArr[Scene.ChatInputBox.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.pus.AwemePushAbilityImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Scene.VideoReplyInputBox.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.aw.i.pla.hos.bu.pus.AwemePushAbilityImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
