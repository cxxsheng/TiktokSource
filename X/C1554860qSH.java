package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.falconx.statistic.Common;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.bytedance.falconx.statistic.StatisticData;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554860qSH {
    public static volatile C1554860qSH LIZJ;
    public final Executor LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new ThreadFactory() { // from class: X.0GxS
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            ThreadMethodProxy.setName(transmitThread, "falconx-io-thread");
            ThreadMethodProxy.setPriority(transmitThread, 3);
            return transmitThread;
        }
    });
    public C1540590q5G LIZIZ;

    public static void LIZ(InterceptorModel interceptorModel, Common common) throws JSONException {
        long jLongValue;
        long jLongValue2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "gecko");
        String str = interceptorModel.pageUrl;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("page_url", str);
        String str3 = interceptorModel.resRootDir;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("res_root_dir", str3);
        String str4 = interceptorModel.url;
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put("resource_url", str4);
        String str5 = interceptorModel.offlineRule;
        if (str5 != null) {
            str2 = str5;
        }
        jSONObject.put("offline_rule", str2);
        jSONObject.put("mime_type", interceptorModel.mimeType);
        jSONObject.put("offline_status", interceptorModel.offlineStatus);
        Long l = interceptorModel.offlineDuration;
        long jLongValue3 = 0;
        if (l == null) {
            jLongValue = 0;
        } else {
            jLongValue = l.longValue();
        }
        jSONObject.put("offline_duration", jLongValue);
        Long l2 = interceptorModel.onlineDuration;
        if (l2 == null) {
            jLongValue2 = 0;
        } else {
            jLongValue2 = l2.longValue();
        }
        jSONObject.put("online_duration", jLongValue2);
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, common.appVersion);
        jSONObject.put("sdk_version", common.sdkVersion);
        Long l3 = interceptorModel.pkgVersion;
        if (l3 != null) {
            jLongValue3 = l3.longValue();
        }
        jSONObject.put("pkg_version", jLongValue3);
        jSONObject.put("access_key", interceptorModel.accessKey);
        jSONObject.put("channel", interceptorModel.channel);
        jSONObject.put("os", common.os);
        jSONObject.put("device_id", common.deviceId);
        jSONObject.put("device_model", common.deviceModel);
        jSONObject.put("region", common.region);
        jSONObject.put("ac", interceptorModel.ac);
        jSONObject.put("err_code", interceptorModel.errCode);
        jSONObject.put("err_msg", interceptorModel.errMsg);
        jSONObject.put("log_id", interceptorModel.logId);
    }

    public final void LIZIZ(String str, String str2, String str3, InterceptorModel interceptorModel) {
        try {
            if (!TextUtils.isEmpty(this.LIZIZ.LJIIIIZZ) && interceptorModel != null) {
                StatisticData statisticData = new StatisticData();
                Common common = new Common();
                statisticData.mCommon = common;
                common.appVersion = str;
                common.deviceId = str2;
                common.region = str3;
                String string = UUID.randomUUID().toString();
                interceptorModel.startTime = null;
                interceptorModel.logId = string;
                InterfaceC1540610q5I interfaceC1540610q5I = this.LIZIZ.LJI;
                if (interfaceC1540610q5I != null) {
                    LIZ(interceptorModel, statisticData.mCommon);
                    if ((interfaceC1540610q5I instanceof AbstractC1540630q5K) && interceptorModel.offlineStatus.intValue() == 1) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("aid", String.valueOf(C1540590q5G.LJIIJ));
                        jSONObject.put("gecko_sdk_version", "5.2.10.1-bugfix");
                        jSONObject.put("access_key", interceptorModel.accessKey);
                        jSONObject.put("channel", interceptorModel.channel);
                        jSONObject.put("package_id", interceptorModel.pkgVersion);
                        jSONObject.put("from", ProfileManager.VERSION);
                        jSONObject.put("isCombo", interceptorModel.isCombo);
                        if (!TextUtils.isEmpty(interceptorModel.channel) && !TextUtils.isEmpty(interceptorModel.url)) {
                            String str4 = interceptorModel.url;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(interceptorModel.channel);
                            sb.append("/");
                            String[] strArrSplit = str4.split(StringBuilderCache.release(sb));
                            if (strArrSplit.length == 2) {
                                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strArrSplit[1]);
                            }
                        }
                        jSONObject.put("offline_rule", interceptorModel.offlineRule);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("read_duration", interceptorModel.offlineDuration);
                        ((AbstractC1540630q5K) interfaceC1540610q5I).LIZ(String.valueOf(1234), jSONObject, jSONObject2, Boolean.FALSE);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.falconx.sta4.StatisticThread", "r", "java/lang/Throwable", ProfileManager.VERSION);
            GeckoLogger.LJII("falconx-report:", th);
        }
    }
}
