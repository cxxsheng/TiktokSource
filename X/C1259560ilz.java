package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.util.ResLoadManager;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ilz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259560ilz {
    public static final TransmitHandler LIZ;
    public static final String LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SettingsDrillHelper_<clinit>_mHandler");
        LIZ = transmitHandler;
        LIZIZ = "SettingsTrillHelper";
    }

    public static void LIZJ() throws JSONException {
        String strLIZ;
        String geckoResPath = ResLoadManager.getGeckoResPath("https//i.snssdk.com/obj/byte-gurd-source/growth/luckycat/lynx/luckydog_disaster_recovery_drill/config.json");
        if (TextUtils.isEmpty(geckoResPath)) {
            LuckyDogALog.i(LIZIZ, "file path empty");
            return;
        }
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file path : ");
        sb.append(geckoResPath);
        LuckyDogALog.i(str, StringBuilderCache.release(sb));
        File file = new File(geckoResPath);
        if (file.exists() && file.canRead()) {
            try {
                strLIZ = C1259630im6.LIZ(new FileInputStream(new File(geckoResPath)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.FileUtils", "file2String", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogALog.LIZ("FileUtils", th.getMessage(), th);
                strLIZ = null;
            }
            if (TextUtils.isEmpty(strLIZ)) {
                LuckyDogALog.i(LIZIZ, "data is null");
                return;
            } else {
                LIZ(LuckyDogSDKApiManager.getInstance().getApplication(), strLIZ);
                return;
            }
        }
        LuckyDogALog.i(str, "file not exists or can not read");
    }

    public static void LIZIZ(C1259540ilx c1259540ilx) throws JSONException {
        if (TextUtils.isEmpty(c1259540ilx.LJIIJJI)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("drill_path", c1259540ilx.LJIIJJI);
            LuckyDogAppLog.onAppLogEvent(c1259540ilx.LJIIIZ, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.drill.SettingsDrillHelper", "rappl", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogALog.LIZ(LIZIZ, e.getMessage(), e);
        }
    }

    public static void LIZ(Context context, String str) throws JSONException {
        String str2 = LIZIZ;
        LuckyDogALog.i(str2, "drillPublishTestWithConfig");
        if (context == null) {
            LuckyDogALog.i(str2, "context is null, return");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            LuckyDogALog.i(str2, "json is null");
            return;
        }
        LuckyDogALog.i(str2, String.format("drillPublishTestWithConfig %s", str));
        try {
            if (!TextUtils.isEmpty(str)) {
                C1259540ilx c1259540ilx = (C1259540ilx) new Gson().fromJson(str, C1259540ilx.class);
                if (c1259540ilx != null) {
                    String str3 = LIZIZ;
                    LuckyDogALog.i(str3, String.format("PublishTestSupportSetting config %s ", c1259540ilx.toString()));
                    if (c1259540ilx.LIZJ >= 0) {
                        if (!c1259540ilx.LJIIL) {
                            LIZIZ(c1259540ilx);
                        }
                        try {
                            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                            if (luckyDogApiConfigManager.isDebug()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("try sleep: ");
                                sb.append(c1259540ilx.LIZJ);
                                LuckyDogALog.i(str3, StringBuilderCache.release(sb));
                            }
                            Thread.sleep(c1259540ilx.LIZJ);
                            if (luckyDogApiConfigManager.isDebug()) {
                                LuckyDogALog.i(str3, "sleep end");
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.drill.SettingsDrillHelper", "drillCoreFuncInner", "java/lang/Throwable", ProfileManager.VERSION);
                            LuckyDogALog.LIZ(LIZIZ, th.getMessage(), th);
                        }
                        Random random = new Random(System.currentTimeMillis());
                        int i = c1259540ilx.LJ;
                        if (i <= 0) {
                            LuckyDogALog.i(LIZIZ, String.format("testTriggerRange invalid %d use 1 to replace range", Integer.valueOf(i)));
                            c1259540ilx.LJ = 1;
                        }
                        if (TextUtils.isEmpty(c1259540ilx.LJFF)) {
                            LuckyDogALog.i(LIZIZ, String.format("config.crashMsg is null use %s to replace", "PUBLISH_FUSED_TEST_EXCEPTION"));
                            c1259540ilx.LJFF = "PUBLISH_FUSED_TEST_EXCEPTION";
                        }
                        int iNextInt = random.nextInt(c1259540ilx.LJ);
                        if (iNextInt < c1259540ilx.LIZLLL) {
                            if (c1259540ilx.LJIIL) {
                                LIZIZ(c1259540ilx);
                            }
                            if (!TextUtils.isEmpty(c1259540ilx.LIZIZ)) {
                                if ("java".equals(c1259540ilx.LIZ)) {
                                    String str4 = c1259540ilx.LIZ;
                                    EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(new StackTraceElement(str4, str4, "SettingsDrillHelper.java", 1), c1259540ilx.LIZIZ, c1259540ilx.LJFF, "threadname", true, "EnsureNotReachHere", c1259540ilx.LJIIIIZZ);
                                    if (!TextUtils.isEmpty(c1259540ilx.LJII)) {
                                        for (String str5 : c1259540ilx.LJII.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                            int iIndexOf = str5.indexOf(Constants.COLON_SEPARATOR);
                                            if (iIndexOf != -1 && iIndexOf < str5.length()) {
                                                eventBodyWrapEnsure.addFilter(str5.substring(0, iIndexOf), str5.substring(iIndexOf + 1));
                                            }
                                        }
                                    }
                                    Ensure.ensureNotReachHereWithLogType(c1259540ilx.LJIIIIZZ, new Throwable(c1259540ilx.LIZIZ), c1259540ilx.LJFF);
                                    LuckyDogALog.i(LIZIZ, String.format("reportCustomerException logType %s msg %s stack %s", c1259540ilx.LJIIIIZZ, c1259540ilx.LJFF, c1259540ilx.LIZIZ));
                                    return;
                                }
                                LuckyDogALog.e(LIZIZ, String.format("unsupport crashType %s", c1259540ilx.LIZ));
                                return;
                            }
                            LuckyDogALog.i(LIZIZ, "report default PUBLISH_FUSED_TEST_EXCEPTION");
                            return;
                        }
                        LuckyDogALog.i(LIZIZ, String.format("can't trigger publish test i: %d testTriggerProbability: %d", Integer.valueOf(iNextInt), Long.valueOf(c1259540ilx.LIZLLL)));
                        return;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.drill.SettingsDrillHelper", "transformConfig", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogALog.LIZ(LIZIZ, th2.getMessage(), th2);
        }
        LuckyDogALog.i(LIZIZ, "config is null");
    }
}
