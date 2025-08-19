package X;

import android.app.Activity;
import com.bytedance.bdp.app.miniapp.se.business.pay.PayServiceImpl;
import com.tt.miniapp.base.activity.ActivityServiceInterface;
import com.tt.miniapp.event.InnerEventHelper;

/* renamed from: X.0JTS, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JTS implements C0JTU {
    public final /* synthetic */ C0JTU LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ PayServiceImpl LIZJ;

    @Override // X.C0JTU
    public final int LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C0JTU
    public final void onClientNotInstalled() {
        this.LIZ.onClientNotInstalled();
    }

    @Override // X.C0JTU
    public final void onPayOk() {
        this.LIZ.onPayOk();
    }

    @Override // X.C0JTU
    public final void onTriggerClientPay() {
        this.LIZ.onTriggerClientPay();
        final ActivityServiceInterface activityServiceInterface = (ActivityServiceInterface) this.LIZJ.getAppContext().getService(ActivityServiceInterface.class);
        activityServiceInterface.registerActivityLifecycleCallbacks(new ActivityServiceInterface.AbsActivityLifecycleCallbacks() { // from class: X.0JTT
            @Override // com.tt.miniapp.base.activity.ActivityServiceInterface.AbsActivityLifecycleCallbacks, com.tt.miniapp.base.activity.ActivityServiceInterface.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                if (activity != null && this.LIZIZ.LIZIZ.getClass().equals(activity.getClass())) {
                    this.LIZIZ.onPayOk();
                    activityServiceInterface.unregisterActivityLifecycleCallbacks(this);
                    InnerEventHelper.mpTechnologyMsg(this.LIZIZ.LIZJ.getAppContext(), "支付回调成功");
                }
            }
        });
    }

    @Override // X.C0JTU
    public final boolean LIZIZ(String str) {
        return this.LIZ.LIZIZ(str);
    }

    @Override // X.C0JTU
    public final void onPayFail(String str) {
        if (str == null) {
            str = "";
        }
        this.LIZ.onPayFail(str);
    }

    public C0JTS(PayServiceImpl payServiceImpl, C0JTU c0jtu, Activity activity) {
        this.LIZJ = payServiceImpl;
        this.LIZ = c0jtu;
        this.LIZIZ = activity;
    }
}
