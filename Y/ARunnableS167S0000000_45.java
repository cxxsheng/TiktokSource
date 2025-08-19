package Y;

import X.C02HD;
import X.C1105300elB;
import X.C1256280igh;
import android.app.Activity;
import android.content.Context;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public class ARunnableS167S0000000_45 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                NetworkUtils.lambda$getCommandListener$0();
                break;
            case 2:
                NetworkUtils.lambda$getUserAgent$2();
                break;
            case 3:
                NetworkUtils.lambda$getAppContext$1();
                break;
            case 4:
                NetworkUtils.lambda$getApiProcessHook$3();
                break;
            case 5:
                AppLog.setWaitDid(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                break;
            case 6:
                C02HD.LIZ;
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                LocationUtil.uploadDeviceStatus("scenes_status_changed", 1);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                BDLocationConfig.setRequestLocation(true);
                break;
            case 11:
                BDLocationConfig.setRequestLocation(true);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS167S0000000_45(int i) {
        this.$t = i;
    }

    public static final void run$9(ARunnableS167S0000000_45 aRunnableS167S0000000_45) {
        LocationCache.getInstance().clearLocalLocationCache();
    }

    public static final void run$0(ARunnableS167S0000000_45 aRunnableS167S0000000_45) {
        try {
            GlobalGrayManagerOp.INSTANCE.getClass();
            GlobalGrayManagerOp.LJIIL();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.globalgray.GlobalGrayManagerOp", "refreshBootTime$lambda$4", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalGrayManagerOp.LIZ.log("refreshBootTime error", th);
        }
    }

    public static final void run$7(ARunnableS167S0000000_45 aRunnableS167S0000000_45) {
        WeakReference<Activity> weakReference = C02HD.LIZIZ;
        if (weakReference != null) {
            Activity activity = weakReference.get();
            if (activity != null) {
                if (C1256280igh.LIZIZ()) {
                    C1256280igh.LIZJ();
                }
                C1105300elB.LIZ.LIZIZ(activity);
            }
            C02HD.LIZIZ = null;
            return;
        }
        WeakReference<Context> weakReference2 = C02HD.LIZJ;
        if (weakReference2 == null || C02HD.LIZLLL == null) {
            return;
        }
        Context context = weakReference2.get();
        if (context != null) {
            if (C1256280igh.LIZIZ()) {
                C1256280igh.LIZJ();
            }
            C1105300elB.LIZ.LIZJ(context, C02HD.LIZLLL);
        }
        C02HD.LIZJ = null;
        C02HD.LIZLLL = null;
    }
}
