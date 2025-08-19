package X;

import com.bytedance.android.xr.business.helper.feedsharehelper.XrFeedShareDebugInfoType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.05e6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1443105e6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XrFeedShareDebugInfoType.values().length];
        try {
            iArr[XrFeedShareDebugInfoType.TYPE_SEND_MSG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.h.feedsharehelper.XrFeedShareDebugInfoAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrFeedShareDebugInfoType.TYPE_RECEIVE_MSG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.h.feedsharehelper.XrFeedShareDebugInfoAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrFeedShareDebugInfoType.TYPE_AID_LIST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.h.feedsharehelper.XrFeedShareDebugInfoAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrFeedShareDebugInfoType.TYPE_MIX_MSG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.x.bu.h.feedsharehelper.XrFeedShareDebugInfoAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
