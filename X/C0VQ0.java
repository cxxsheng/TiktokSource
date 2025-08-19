package X;

import Y.ACListenerS546S0100000_19;
import Y.ARunnableS3S1210000_19;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0VQ0, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VQ0 implements SingleObserver<String> {
    public final /* synthetic */ C795740V3h a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ AvoidRestartData c;
    public final /* synthetic */ LogoutManager d;

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.d.doOnNetError(th);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(String str) {
        final String str2 = str;
        this.a.LIZIZ();
        try {
            LogoutManager logoutManager = this.d;
            final boolean z = this.b;
            final AvoidRestartData avoidRestartData = this.c;
            logoutManager.checkHotsoonOnlyBindQQ(new Function1() { // from class: X.0VQF
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C0VQ0 c0vq0 = this.a;
                    String str3 = str2;
                    boolean z2 = z;
                    AvoidRestartData avoidRestartData2 = avoidRestartData;
                    c0vq0.getClass();
                    ARunnableS3S1210000_19 aRunnableS3S1210000_19 = new ARunnableS3S1210000_19(c0vq0, str3, z2, avoidRestartData2, 0);
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (((Boolean) obj).booleanValue() && currentActivity != null) {
                        User curUser = AccountProxyService.userService().getCurUser();
                        DmtDialog.Builder builder = new DmtDialog.Builder(currentActivity);
                        builder.setTitle(R.string.__res_0x7f1108a9);
                        builder.setMessage(currentActivity.getString(R.string.__res_0x7f1108a8, curUser.getNickname()));
                        builder.setNegativeButton(R.string.__res_0x7f1108a7, new ACListenerS546S0100000_19(aRunnableS3S1210000_19, 10));
                        builder.setPositiveButton(R.string.__res_0x7f110dd2, new ACListenerS546S0100000_19(currentActivity, 11));
                        builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
                        return null;
                    }
                    aRunnableS3S1210000_19.run();
                    return null;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.LogoutManager$2", "osu", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
    }

    public C0VQ0(LogoutManager logoutManager, C795740V3h c795740V3h, boolean z, AvoidRestartData avoidRestartData) {
        this.d = logoutManager;
        this.a = c795740V3h;
        this.b = z;
        this.c = avoidRestartData;
    }
}
