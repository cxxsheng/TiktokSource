package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.TTAdblockContext;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19q2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21703519q2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TTAdblockContext.AdblockMode.values().length];
        LIZ = iArr;
        try {
            iArr[TTAdblockContext.AdblockMode.SMART_MODE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTAdblockContext$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TTAdblockContext.AdblockMode.SDK_ADBLOCK_MODE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.TTAdblockContext$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TTAdblockContext.AdblockMode.TTWEBVIEW_ADBLOCK_MODE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.TTAdblockContext$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
