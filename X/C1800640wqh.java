package X;

import com.bytedance.bdp.app.miniapp.se.contextservice.aweme.AwemeAbilityService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1800640wqh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AwemeAbilityService.AuthFailType.values().length];
        try {
            iArr[AwemeAbilityService.AuthFailType.CANCEL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeAbilityService.AuthFailType.LOGIN_FAIL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeAbilityService.AuthFailType.REQUEST_AUTH_TICKET_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.cp.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeAbilityService.AuthFailType.REQUEST_AUTH_SCOPE_INFO_FAIL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.cp.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeAbilityService.AuthFailType.REQUEST_AUTH_CODE_FAIL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.se.cp.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeAbilityService.AuthFailType.REQUEST_NO_USAGE_SCOPE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.bd.ap.m.se.cp.ha.ope1.aw.ShowDouyinOpenAuthApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
