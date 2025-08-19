package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.phonenumber.PhoneNumberConstant$GetBindPhoneNumberFailType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C486990IwY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PhoneNumberConstant$GetBindPhoneNumberFailType.values().length];
        try {
            iArr[PhoneNumberConstant$GetBindPhoneNumberFailType.PLATFORM_AUTH_DENY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.ac.GetPhoneNumberApiHandler$realHandleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PhoneNumberConstant$GetBindPhoneNumberFailType.SERVER_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.ac.GetPhoneNumberApiHandler$realHandleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
