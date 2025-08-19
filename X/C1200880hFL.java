package X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import com.GlobalProxyLancet;

/* renamed from: X.0hFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200880hFL {
    public static BatteryManager LIZ;
    public static boolean LIZIZ;
    public static int LIZJ;

    public static void LIZ(Context context) {
        BatteryManager batteryManager;
        if (context != null) {
            BatteryManager batteryManager2 = null;
            Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null) {
                if (LIZ == null) {
                    Object systemService = context.getSystemService("batterymanager");
                    if (systemService instanceof BatteryManager) {
                        batteryManager2 = (BatteryManager) systemService;
                    }
                    LIZ = batteryManager2;
                }
                int intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", -1);
                boolean z = true;
                if (intExtra != 2 && (intExtra != 5 || (batteryManager = LIZ) == null || !batteryManager.isCharging())) {
                    z = false;
                }
                LIZIZ = z;
                LIZJ = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("level", 0);
            }
        }
    }
}
