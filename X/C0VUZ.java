package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0VUZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VUZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0VUT a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC801850VQu interfaceC801850VQu = this.a.d;
        Runnable runnable = new Runnable() { // from class: X.0VUX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                long j;
                if (this.a.a.b.isLogin()) {
                    C0VUT c0vut = this.a.a;
                    if (c0vut.f) {
                        return;
                    }
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(c0vut.c, "account_sdk_settings_sp", 0);
                    if (!sharedPreferences.getBoolean("account_sync_remove_account", false)) {
                        this.a.a.LJIIJ();
                        sharedPreferences.edit().putBoolean("account_sync_remove_account", true).apply();
                        try {
                            Thread.sleep(1000L);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.ac.sy.AccountSync$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    C0VUT c0vut2 = this.a.a;
                    if (!c0vut2.f) {
                        c0vut2.LIZIZ(c0vut2.b.LJIILIIL());
                        return;
                    }
                    return;
                }
                C0VUT c0vut3 = this.a.a;
                Context context = c0vut3.c;
                ((C802710VUc) c0vut3.d).LIZ.getClass();
                if (C447700HaH.LIZLLL().LJI) {
                    j = 900;
                } else {
                    j = 0;
                }
                C0VUT.LIZ(context, j);
            }
        };
        ((C802710VUc) interfaceC801850VQu).LIZ.getClass();
        ThreadPlus.submitRunnable(runnable);
    }

    public C0VUZ(C0VUT c0vut) {
        this.a = c0vut;
    }
}
