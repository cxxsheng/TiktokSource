package X;

import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xP3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1821940xP3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CallerState.values().length];
        try {
            iArr[CallerState.WAIT_ACCEPT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.com26.FeedShareMemberInfoDisplayView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CallerState.ACCEPTED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.gr.com26.FeedShareMemberInfoDisplayView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
