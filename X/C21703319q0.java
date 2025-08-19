package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19q0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21703319q0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TTWebContext.KernelLoadListener.Type.values().length];
        LIZ = iArr;
        try {
            iArr[TTWebContext.KernelLoadListener.Type.download.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.TTWebContext$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TTWebContext.KernelLoadListener.Type.dex2oat.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.we.in.TTWebContext$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TTWebContext.KernelLoadListener.Type.decompress.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ly.we.in.TTWebContext$11", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
