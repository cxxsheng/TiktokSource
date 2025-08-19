package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Thv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758200Thv {
    @JvmStatic
    public static void LIZ(Activity activity, PaymentSettingEnterParam param) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        Intent intent = new Intent(activity, (Class<?>) PaymentInfoSettingActivity.class);
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "enter_param", param);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, RequestToken.PAYMENT_SETTING_PAGE.getUniqueCode());
    }
}
