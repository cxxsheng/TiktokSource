package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.uikit.base.AppHooks;
import com.ss.android.ugc.aweme.app.launch.register.RedPointTask;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.RefreshLocationTask;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.miniapp_api.listener.out.MicroAppLifeCycleListener;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.notice.api.DouyinNoticeManager;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.requesttask.idle.AppAlertRequest;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jE9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277020jE9 extends AbstractC1270880j4F implements AppHooks.ActivityLifeCycleHook, AppHooks.AppBackgroundHook {
    public boolean LJ;
    public boolean LJFF;
    public long LJI;

    @Override // com.bytedance.ies.uikit.base.AppHooks.ActivityLifeCycleHook
    public final void onActivityPaused(Activity activity) {
        if (!C21685819nB.LIZJ()) {
            C21684219mv.LIZ(activity);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AppHooks.AppBackgroundHook
    public final void onAppBackgoundSwitch(boolean z) {
        DouyinNoticeManager.LIZ.getClass();
        Object value = DouyinNoticeManager.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        InterfaceC1277040jEB ovRedPointManager = ((NoticeCountService) value).getOvRedPointManager();
        if (z) {
            C19512111Fk.LIZIZ.reportPandaMonitorOnBackground(true);
            if (ovRedPointManager != null) {
                ovRedPointManager.onBack();
            }
            this.LJFF = true;
            return;
        }
        if (ovRedPointManager == null) {
            return;
        }
        ovRedPointManager.LIZ();
    }

    @Override // com.bytedance.ies.uikit.base.AppHooks.ActivityLifeCycleHook
    public final void onActivityResumed(Activity activity) {
        if (!C21685819nB.LIZJ()) {
            C21684219mv.LIZIZ(activity);
        }
        this.LJ = activity instanceof MainActivity;
        if (activity == null) {
            throw new NullPointerException("getIntent");
        }
        Intent intent = activity.getIntent();
        intent.getBooleanExtra("from_notification", false);
        Uri data = intent.getData();
        if (!intent.getBooleanExtra("ads_app_activity_by_wap_click", false) && data != null && data.getQueryParameter("gd_label") != null) {
            data.getQueryParameter("gd_label").startsWith("click_wap");
        }
        if (!(activity instanceof InterfaceC942810aX6) && !this.LJ && !(activity instanceof InterfaceC1314980kDN)) {
            Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
            taskTransaction.addTask((LegoTask) new RefreshLocationTask());
            taskTransaction.commit();
        }
        if (this.LJ) {
            Lego.TaskTransaction taskTransaction2 = Lego.INSTANCE.taskTransaction();
            taskTransaction2.addTask((LegoTask) new RedPointTask(this.LJFF));
            taskTransaction2.commit();
        }
        if (this.LJFF) {
            this.LJFF = false;
        }
        if (!ComplianceServiceProvider.businessService().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.LJI > 900000 && NetworkUtils.isNetworkAvailable(this.LIZIZ)) {
                this.LJI = jCurrentTimeMillis;
                Lego.RequestTransaction requestTransaction = Lego.INSTANCE.requestTransaction();
                requestTransaction.addRequest((LegoRequest) new AppAlertRequest());
                requestTransaction.commit();
            }
        }
        MiniAppServiceProxy.inst().setMicroAppLifeCycleListener(new MicroAppLifeCycleListener() { // from class: X.0jEA
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.out.MicroAppLifeCycleListener
            public final void openMicroApp() {
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.out.MicroAppLifeCycleListener
            public final void closeMicroApp() {
                C1277020jE9 c1277020jE9 = this.LIZ;
                System.currentTimeMillis();
                c1277020jE9.getClass();
            }
        });
    }
}
