package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.livepublish.PublishType;

/* renamed from: X.0LDU, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LDU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublishType.values().length];
        try {
            iArr[PublishType.SINGLE_LOCAL_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv136.LivePublishUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishType.SINGLE_LOCAL_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv136.LivePublishUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishType.SINGLE_SERVER_IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.l.liv136.LivePublishUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublishType.SINGLE_SERVER_VIDEO.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.l.liv136.LivePublishUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
