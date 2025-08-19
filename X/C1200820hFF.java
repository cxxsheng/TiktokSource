package X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200820hFF {
    public final Context LIZ;
    public final BatteryManager LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;

    public final void LIZ() {
        BatteryManager batteryManager;
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZ, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver == null) {
            return;
        }
        int intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", -1);
        boolean z = true;
        if (intExtra != 2 && (intExtra != 5 || (batteryManager = this.LIZIZ) == null || !batteryManager.isCharging())) {
            z = false;
        }
        this.LIZJ = z;
        this.LIZLLL = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("level", 0);
    }

    public C1200820hFF(Context context) {
        BatteryManager batteryManager;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        Object systemService = context.getSystemService("batterymanager");
        if (systemService instanceof BatteryManager) {
            batteryManager = (BatteryManager) systemService;
        } else {
            batteryManager = null;
        }
        this.LIZIZ = batteryManager;
    }
}
