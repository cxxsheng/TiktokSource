package X;

import com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1812730xAC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XrBaseFeedShareEventCallback.PendingOperation.values().length];
        try {
            iArr[XrBaseFeedShareEventCallback.PendingOperation.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.XrBaseFeedShareEventCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrBaseFeedShareEventCallback.PendingOperation.DESTROY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.XrBaseFeedShareEventCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
