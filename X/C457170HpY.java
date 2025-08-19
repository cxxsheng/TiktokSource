package X;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService;

/* renamed from: X.0HpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457170HpY implements BdpAndroidComponentService {
    @Override // com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService
    public final void unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, broadcastReceiver);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService
    public final ComponentName startService(Context context, Intent intent) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService
    public final void startActivity(Context context, Intent intent, Bundle bundle) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.BdpAndroidComponentService
    public final Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, boolean z) {
        if (Build.VERSION.SDK_INT > 33) {
            if (z) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, 2);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, 4);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter);
    }
}
