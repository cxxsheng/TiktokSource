package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;

/* renamed from: X.0jo6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1299310jo6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AuthLevelViewModel.AUTHFROM.values().length];
        try {
            iArr[AuthLevelViewModel.AUTHFROM.QR_CODE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.AuthInfoRequester$authFrom$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthLevelViewModel.AUTHFROM.JSB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.aut.AuthInfoRequester$authFrom$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AuthLevelViewModel.AUTHFROM.SDK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.o.aut.AuthInfoRequester$authFrom$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
