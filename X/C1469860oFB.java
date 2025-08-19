package X;

import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oFB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1469860oFB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MountedMiniAppSource.values().length];
        try {
            iArr[MountedMiniAppSource.ConnectionPanel.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.app1.AudienceMiniAppAppLogContextService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MountedMiniAppSource.ExplainCard.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min8.app1.AudienceMiniAppAppLogContextService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MountedMiniAppSource.ExplainCardButton.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.o.im.min8.app1.AudienceMiniAppAppLogContextService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MountedMiniAppSource.ToolbarDirectMicroApp.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.o.im.min8.app1.AudienceMiniAppAppLogContextService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
