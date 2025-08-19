package X;

import com.ss.android.ugc.aweme.antiaddic.AppStateReporterHelper;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0jER, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1277200jER implements InterfaceC1277160jEN {
    public static InterfaceC1277160jEN a;
    public static final AtomicInteger b = new AtomicInteger(0);

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    public static InterfaceC1277160jEN LIZ() {
        if (a == null) {
            a = CommerceService.createICommerceServicebyMonsterPlugin(false).getAppLifecycleObserver();
        }
        return a;
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        if (b.compareAndSet(1, 2) && LIZ() != null) {
            LIZ().onAppEnterForeground();
        }
        if (LIZ() != null) {
            LIZ().onAppEnterBackGround();
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        int i = 0;
        if (b.compareAndSet(0, 1)) {
            Lego.INSTANCE.commit(new AppStateReporterHelper.ECSdkDelayTask(i));
        } else {
            if (LIZ() == null) {
                return;
            }
            LIZ().onAppEnterForeground();
        }
    }
}
