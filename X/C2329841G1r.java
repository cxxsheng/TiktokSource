package X;

import android.content.Context;
import android.os.Handler;
import android.telephony.TelephonyManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;

/* renamed from: X.1G1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329841G1r {
    public C1G25 LIZLLL;
    public boolean LJ;
    public volatile int LJFF;
    public C1G26 LJI;
    public Handler LJIIIIZZ;
    public Handler LJIIIZ;
    public final Context LIZ = C1G1S.LIZIZ();
    public final C2329701G1d LIZIZ = C2329701G1d.LIZ();
    public final C21298118Gi LIZJ = new C21298118Gi();
    public final FakeHandlerThread LJII = new FakeHandlerThread("mobile-data-monitor-thread");

    public static int LIZ(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-184062265);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }
}
