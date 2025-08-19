package X;

import android.text.TextUtils;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.1GWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2337781GWf implements InterfaceC2337931GWu {
    public final HybridSettingInitConfig LIZ;
    public C2337881GWp LIZIZ;
    public String LIZJ;

    public final C2337881GWp LIZIZ() {
        C2337881GWp c2337881GWp = null;
        try {
            if (TextUtils.isEmpty(this.LIZJ) || this.LIZIZ == null) {
                return null;
            }
            C2337881GWp c2337881GWpResToResponseStepTwo = ConvertUtil.resToResponseStepTwo(this.LIZJ);
            c2337881GWp = this.LIZIZ;
            c2337881GWp.LIZ = c2337881GWpResToResponseStepTwo.LIZ;
            return c2337881GWp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.abs10", "stetwo", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return c2337881GWp;
        }
    }

    public AbstractC2337781GWf(HybridSettingInitConfig hybridSettingInitConfig) {
        this.LIZ = hybridSettingInitConfig;
    }

    public final C2337881GWp LIZJ(String str) {
        C2337881GWp c2337881GWpResToResponseStepOne;
        try {
            if (JsonUtils.safeOptInt(new JSONObject(str), "errno") == 200) {
                MonitorLog.d("ISettingRequestService", "monitor setting request: succeeded");
                String str2 = this.LIZ.LJFF;
                if (C1563820qgj.LIZ) {
                    c2337881GWpResToResponseStepOne = C2338111GXm.LJI(str, str2);
                } else {
                    c2337881GWpResToResponseStepOne = ConvertUtil.resToResponseStepOne(str);
                }
                if (!C1563820qgj.LIZ || C1GWI.LIZ) {
                    MonitorGlobalSp.LJFF("monitor_setting_response", str);
                    if (!TextUtils.isEmpty(str2) && !"0".equals(str2)) {
                        MonitorGlobalSp.LJ("monitor_setting_response_fetch_time", System.currentTimeMillis() / 1000);
                    }
                }
                if (!C1563820qgj.LIZ) {
                    this.LIZJ = str;
                    this.LIZIZ = c2337881GWpResToResponseStepOne;
                    return c2337881GWpResToResponseStepOne;
                }
                return c2337881GWpResToResponseStepOne;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.hyb1.abs10", "tsetres1steone", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return null;
        }
    }
}
