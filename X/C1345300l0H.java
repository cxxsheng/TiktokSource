package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0l0H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345300l0H {
    public static int LIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(appContextManager.getApplicationContext().getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return appContextManager.getApplicationContext().getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }
}
