package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.sdk.webview.DMTJsBridge;

/* renamed from: X.0pYL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1520180pYL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DMTJsBridge.BridgeAccess.values().length];
        try {
            iArr[DMTJsBridge.BridgeAccess.PUBLIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.pla.we.SingleWebView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DMTJsBridge.BridgeAccess.PRIVATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cro1.pla.we.SingleWebView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
