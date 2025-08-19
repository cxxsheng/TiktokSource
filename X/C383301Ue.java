package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import java.util.concurrent.Callable;
import kotlin.Unit;

@ABKey("double_bd_applog")
/* renamed from: X.01Ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C383301Ue {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        Task.callInBackground(new Callable() { // from class: X.01Ud
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("EnableAppLogAndBDTracker", 1);
                if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo != null) {
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("enable_appLog_and_bdtracker", ABManager.getInstance().getBooleanValue(true, "double_bd_applog", 31744, false));
                }
                Task.callInBackground(new Callable() { // from class: X.01Uc
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("EnableAppLogAndBDTracker", 1);
                        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 != null) {
                            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeBoolean("enable_appLog_and_bdtracker_ignore_event", ABManager.getInstance().getBooleanValue(true, "double_bd_applog_ignore_event", 31744, false));
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
