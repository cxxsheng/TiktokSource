package X;

import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;

/* renamed from: X.0VBA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VBA<T> implements C0V1Q {
    public final /* synthetic */ BaseAccountFlowFragment LIZ;
    public final /* synthetic */ C0VBD LIZIZ;

    public C0VBA(BaseAccountFlowFragment baseAccountFlowFragment, C0VBD c0vbd) {
        this.LIZ = baseAccountFlowFragment;
        this.LIZIZ = c0vbd;
    }

    @Override // X.C0V1Q
    public final void LIZ(Object obj, C0V1C c0v1c) {
        int i;
        String fromMobLabel;
        OneLoginPhoneBean oneLoginPhoneBean = (OneLoginPhoneBean) obj;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_method", this.LIZ.getEnterMethod());
        c793650Uy0.LIZIZ(System.currentTimeMillis() - this.LIZIZ.lc(), "duration");
        if (oneLoginPhoneBean == null) {
            i = 0;
        } else {
            i = 1;
        }
        c793650Uy0.LIZ(i, "with_one_click");
        if (oneLoginPhoneBean == null) {
            fromMobLabel = "";
        } else {
            fromMobLabel = oneLoginPhoneBean.getFromMobLabel();
        }
        c793650Uy0.LJFF("carrier", fromMobLabel);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_main_pad_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHelper", "com.ss.android.ugc.aweme.account.business.onekey.OneKeyLoginHelper$buildOneLoginGetDataListener$1", "onDataGet", "(Lcom/ss/android/ugc/aweme/account/bean/OneLoginPhoneBean;Lcom/bytedance/sdk/account/platform/base/AuthorizeErrorResponse;)V", "0");
        this.LIZIZ.LLLJL();
        if (!this.LIZ.isRemoving() && !this.LIZ.isDetached() && this.LIZ.f8385t) {
            if (oneLoginPhoneBean != null) {
                Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
                C0VEJ.LIZ().LJFF(oneLoginPhoneBean, "OnekeyLoginFragment", 0);
                PrefetchPhoneService prefetchPhoneServiceLIZ = C0VEJ.LIZ();
                String strLIZIZ = C0VEJ.LIZIZ("OnekeyLoginFragment");
                prefetchPhoneServiceLIZ.getClass();
                PrefetchPhoneService.LJI(0, 0, strLIZIZ, "");
                this.LIZIZ.Bu(oneLoginPhoneBean);
                this.LIZIZ.updateViewWithPhoneInfo(oneLoginPhoneBean);
                return;
            }
            Lazy<PrefetchPhoneService> lazy2 = PrefetchPhoneService.LJII;
            PrefetchPhoneService prefetchPhoneServiceLIZ2 = C0VEJ.LIZ();
            String strLIZIZ2 = C0VEJ.LIZIZ("OnekeyLoginFragment");
            prefetchPhoneServiceLIZ2.getClass();
            PrefetchPhoneService.LJI(1, 0, strLIZIZ2, "");
            this.LIZIZ.onPrefetchPhoneFailed();
        }
    }
}
