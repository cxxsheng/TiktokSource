package X;

import com.bytedance.bdp.appbase.service.protocol.device.manager.ICallManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C492600JDj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ICallManager.CallPhoneError.values().length];
        try {
            iArr[ICallManager.CallPhoneError.ERROR_TIMEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.dev.MakePhoneApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
