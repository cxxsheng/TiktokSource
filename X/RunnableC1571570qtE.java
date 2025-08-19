package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1571570qtE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1571500qt7 a;

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        try {
            C1571500qt7 c1571500qt7 = this.a;
            if (c1571500qt7.LJFF == null && (context = SecLinkFacade.LIZ) != null) {
                c1571500qt7.LJFF = KevaSpAopHook.getSharedPreferences(context, "sec_link_config", 0);
            }
            SharedPreferences sharedPreferences = this.a.LJFF;
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString("setting_config", "");
                if (!TextUtils.isEmpty(string)) {
                    this.a.LJII = C1571510qt8.LIZ(string);
                    C1571500qt7 c1571500qt72 = this.a;
                    c1571500qt72.LJI(c1571500qt72.LJII);
                }
                String string2 = this.a.LJFF.getString("setting_host_index", "0");
                String string3 = this.a.LJFF.getString("verify_host_index", "0");
                this.a.LIZJ = Integer.parseInt(string2);
                this.a.LIZLLL = Integer.parseInt(string3);
                this.a.LJIIIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.set.SettingManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public RunnableC1571570qtE(C1571500qt7 c1571500qt7) {
        this.a = c1571500qt7;
    }
}
