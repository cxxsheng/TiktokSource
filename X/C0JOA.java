package X;

import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JOA, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0JOA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrivacyScopeAuthorizeCallback.FailType.values().length];
        try {
            iArr[PrivacyScopeAuthorizeCallback.FailType.SCOPE_NOT_IN_PRIVACY_AGREEMENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.med.ima.ChooseImageApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivacyScopeAuthorizeCallback.FailType.USER_DENY_PRIVACY_AGREEMENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.cp.im.ha.med.ima.ChooseImageApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
