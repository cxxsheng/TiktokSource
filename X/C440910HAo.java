package X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.bytedance.common.support.PushCommonSupport;

/* renamed from: X.0HAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440910HAo {
    public static boolean LIZ(Context context) {
        Intent intentRegisterReceiver = PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null && intentRegisterReceiver.getIntExtra("plugged", -1) == 2) {
            return true;
        }
        return false;
    }
}
