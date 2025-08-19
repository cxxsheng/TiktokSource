package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jirafast.base.IJIRAService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;

/* renamed from: X.0jEM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277150jEM {
    public static final C1277170jEO LIZ = new InterfaceC1277180jEP() { // from class: X.0jEO
    };

    public static IJIRAService LIZ() {
        return (IJIRAService) ServiceManager.get().getService(IJIRAService.class);
    }

    public static boolean LIZIZ() {
        if (TextUtils.equals(AppContextManager.INSTANCE.getChannel(), "lark_inhouse") && !C1259390ili.LIZIZ() && LocalTest.get().getScreenshotFeedbackEnable().booleanValue()) {
            return true;
        }
        return false;
    }
}
