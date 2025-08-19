package X;

import android.app.Application;
import android.content.ContentResolver;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.IReparoConfig;

/* renamed from: X.0IH3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IH3 extends IReparoConfig {
    public final IReparoConfig LIZ;
    public String LIZIZ;
    public int LIZJ = -1;

    public static String LIZ(ContentResolver contentResolver) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, "bytest_automation_info");
        }
        Object[] objArr = {contentResolver, "bytest_automation_info"};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, "bytest_automation_info");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(-522142933);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, "bytest_automation_info");
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final boolean enable() {
        return this.LIZ.enable();
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final String getAppId() {
        return this.LIZ.getAppId();
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final Application getApplication() {
        return this.LIZ.getApplication();
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final String getUpdateVersionCode() {
        return this.LIZ.getUpdateVersionCode();
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final boolean isMainProcess() {
        return this.LIZ.isMainProcess();
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final String getChannel() {
        int i;
        if (this.LIZJ == -1) {
            try {
                if (TextUtils.isEmpty(LIZ(getApplication().getContentResolver()))) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.LIZJ = i;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.reparo.secondary.CheckedReparoConfig", "gcha2", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZJ = 0;
            }
        }
        if (this.LIZJ == 1) {
            return "reparo_test";
        }
        return this.LIZ.getChannel();
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final String getDeviceId() {
        if (LIZIZ(this.LIZIZ)) {
            return this.LIZIZ;
        }
        String deviceId = this.LIZ.getDeviceId();
        this.LIZIZ = deviceId;
        if (!LIZIZ(deviceId) && Npth.isInit()) {
            try {
                this.LIZIZ = C1265720ivv.LIZJ().LIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.reparo.secondary.CheckedReparoConfig", "gdevid", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (!LIZIZ(this.LIZIZ)) {
            return ProfileManager.VERSION;
        }
        return this.LIZIZ;
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final InterfaceC459770Htk getAbiHelper(Application application) {
        return this.LIZ.getAbiHelper(application);
    }

    public C0IH3(IReparoConfig iReparoConfig) {
        this.LIZ = iReparoConfig;
    }

    public static boolean LIZIZ(String str) {
        if (str != null && !TextUtils.isEmpty(str) && !"0".equals(str) && !ProfileManager.VERSION.equals(str)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.reparo.IReparoConfig
    public final String executePatchRequest(int i, String str, byte[] bArr, String str2) {
        return this.LIZ.executePatchRequest(i, str, bArr, str2);
    }
}
