package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.Lazy;
import kotlin.Pair;

/* renamed from: X.08Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2126808Et {
    public static final C2126808Et LIZ = new C2126808Et();

    public static Pair LIZ() {
        if (AppMonitor.INSTANCE.isAppBackground()) {
            Boolean bool = Boolean.FALSE;
            return new Pair(bool, bool);
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            Boolean bool2 = Boolean.FALSE;
            return new Pair(bool2, bool2);
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            Boolean bool3 = Boolean.FALSE;
            return new Pair(bool3, bool3);
        }
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337318Vk value = C03HC.LIZ().LIZJ.getValue();
        if (value != null && value.LIZ) {
            return new Pair(Boolean.FALSE, Boolean.TRUE);
        }
        return new Pair(Boolean.TRUE, Boolean.FALSE);
    }
}
