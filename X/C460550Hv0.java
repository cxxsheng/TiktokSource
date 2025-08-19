package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.cloudunionpay.CloudUnionPayResultCallback;
import com.bytedance.caijing.sdk.infra.base.api.cloudunionpay.CloudUnionPayService;
import com.ss.android.ugc.aweme.cjpay.hostimpl.cloudunionpay.CJCloudUnionPayResultActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460550Hv0 implements CloudUnionPayService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.cloudunionpay.CloudUnionPayService
    public final String getVersion() {
        return "3.5.15";
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.cloudunionpay.CloudUnionPayService
    public final void pay(Activity activity, String str, CloudUnionPayResultCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intent intent = new Intent(activity, (Class<?>) CJCloudUnionPayResultActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("payData", str);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
