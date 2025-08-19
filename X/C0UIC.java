package X;

import com.bytedance.android.ec.core.monitor.process.ProcessDomain;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UIC, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProcessDomain.values().length];
        try {
            iArr[ProcessDomain.LIVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.pro3.ECCommonProcessMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
