package X;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0P0T, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P0T implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C641990Ozy a;

    @Override // java.lang.Runnable
    public final void run() {
        TelephonyManager telephonyManager;
        C641990Ozy c641990Ozy = this.a;
        Context context = c641990Ozy.LJIIL;
        if (context != null && c641990Ozy.LJIIJ != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            C642770P2y c642770P2y = this.a.LJIIJ;
            if (!HeliosOptimize.shouldSkip(100913, telephonyManager)) {
                Object[] objArr = {c642770P2y, 0};
                if (!HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
                    extraInfo.setHashTokenValue(-306223418);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            telephonyManager.listen(c642770P2y, 0);
        }
    }

    public C0P0T(C641990Ozy c641990Ozy) {
        this.a = c641990Ozy;
    }
}
