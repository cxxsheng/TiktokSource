package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.util.VideoMicroAppAnchorPermissionApi;

/* renamed from: X.0bRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C977650bRI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoMicroAppAnchorPermissionApi.CheckResult.values().length];
        try {
            iArr[VideoMicroAppAnchorPermissionApi.CheckResult.APP_NO_PERMISSION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.MicroAppPublishHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoMicroAppAnchorPermissionApi.CheckResult.USER_NO_PERMISSION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.uti.MicroAppPublishHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
