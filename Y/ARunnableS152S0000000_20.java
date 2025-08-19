package Y;

import X.C0H7W;
import X.C1232530i4O;
import X.C826310WMw;
import android.content.Context;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.verify.RiskControlService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.ColorLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes14.dex */
public class ARunnableS152S0000000_20 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                RiskControlService.m373execute$lambda0();
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS152S0000000_20(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS152S0000000_20 aRunnableS152S0000000_20) {
        String cookie;
        if (C0H7W.LJII(ApplicationHolder.getApplication()) && C1232530i4O.LIZ() && (cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ)) != null && !cookie.equals(C826310WMw.LIZ())) {
            C826310WMw.LIZIZ(cookie);
        }
    }

    public static final void run$2(ARunnableS152S0000000_20 aRunnableS152S0000000_20) {
        String cookie;
        if (C0H7W.LJII(ApplicationHolder.getApplication()) && C1232530i4O.LIZ() && (cookie = CookieManager.getInstance().getCookie(C826310WMw.LIZ)) != null && cookie != C826310WMw.LIZ()) {
            C826310WMw.LIZIZ(cookie);
        }
    }

    public static final void run$0(ARunnableS152S0000000_20 aRunnableS152S0000000_20) {
        try {
            ColorLancet.ParseColorOptParam parseColorOptParam = (ColorLancet.ParseColorOptParam) ABManager.getInstance().getValueSafely(true, "parse_color_opt", 31744, ColorLancet.ParseColorOptParam.class, ColorLancet.ParseColorOptExperiment.param);
            ALog.e("SysOptimizerTask", "ParseColorOptParam = " + parseColorOptParam);
            ColorLancet.sParam = parseColorOptParam;
            if (parseColorOptParam != null && parseColorOptParam.enable && parseColorOptParam.enableTest) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SysOptimizerTask_tryParseColorOpt");
                transmitHandler.postDelayed(new ARunnableS356S0100000_20(parseColorOptParam, 8), 5000L);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.sys", "trpacolopt", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("SysOptimizerTask", "tryParseColorOpt", th);
        }
    }

    public ARunnableS152S0000000_20(Context context, int i) {
        this.$t = i;
    }
}
