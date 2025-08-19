package Y;

import X.C0VQ0;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.business.modifymobile.DYModifyMobileActivity;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;

/* loaded from: classes13.dex */
public class ARunnableS3S1210000_19 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS3S1210000_19 aRunnableS3S1210000_19) {
        C0VQ0 c0vq0 = (C0VQ0) aRunnableS3S1210000_19.l1;
        c0vq0.d.handleCheckoutNonExceptionResponse(aRunnableS3S1210000_19.s0, aRunnableS3S1210000_19.z3, (AvoidRestartData) aRunnableS3S1210000_19.l2);
    }

    public static final void run$1(ARunnableS3S1210000_19 aRunnableS3S1210000_19) {
        Activity activity = (Activity) aRunnableS3S1210000_19.l1;
        String str = aRunnableS3S1210000_19.s0;
        boolean z = aRunnableS3S1210000_19.z3;
        Bundle bundle = (Bundle) aRunnableS3S1210000_19.l2;
        Intent intent = new Intent(activity, (Class<?>) DYModifyMobileActivity.class);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ENTER_REASON", str);
            intent.putExtra("enter_from", str);
        }
        intent.putExtra("is_safe_mobile", z);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    public ARunnableS3S1210000_19(Object obj, String str, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.z3 = z;
        this.l2 = obj2;
    }
}
