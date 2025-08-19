package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.openentity.permission.DownloadType;

/* renamed from: X.0LCU, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LCU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DownloadType.values().length];
        try {
            iArr[DownloadType.AllowDownload.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.InfiniShareHelperKt$setPublishPermission$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DownloadType.DenyDownload.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.sha.ha.InfiniShareHelperKt$setPublishPermission$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
