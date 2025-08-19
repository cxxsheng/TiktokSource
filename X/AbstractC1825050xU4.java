package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi;
import com.bytedance.android.xrsdk.api.host.env.IXQAppInfoApi;
import com.bytedance.android.xrtc.host.alog.XrAlogImpl;
import com.bytedance.android.xrtc.host.env.XrAppInfoImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1825050xU4 {
    public volatile boolean LIZ;
    public final String LIZIZ = "9.9.0.0.5";
    public final ArrayList<String> LIZJ = new ArrayList<>(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://mon.snssdk.com/monitor/appmonitor/v2/settings", "https://monsetting.toutiao.com/monitor/appmonitor/v2/settings"}));
    public final ArrayList<String> LIZLLL = new ArrayList<>(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://mon.snssdk.com/monitor/collect/", "https://mon.toutiao.com/monitor/collect/", "https://mon.toutiaocloud.com/monitor/collect/", "https://mon.toutiaocloud.net/monitor/collect/"}));

    public abstract String LIZ();

    public abstract String LIZIZ();

    public final void LIZJ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            MonitorUtils.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.xf.mon.xq", "hosmoe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String deviceID;
        String strX3;
        String updateVersionCode;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (!this.LIZ) {
            synchronized (AbstractC1825050xU4.class) {
                if (!this.LIZ) {
                    try {
                        SDKMonitorUtils.setConfigUrl(LIZ(), this.LIZJ);
                        SDKMonitorUtils.setDeafultReportUrl(LIZ(), this.LIZLLL);
                        JSONObject jSONObject4 = new JSONObject();
                        IXQAppInfoApi iXQAppInfoApiLJ = XrAppInfoImpl.LJ();
                        if (iXQAppInfoApiLJ == null || (deviceID = iXQAppInfoApiLJ.getDeviceID()) == null) {
                            deviceID = "";
                        }
                        IXQAppInfoApi iXQAppInfoApiLJ2 = XrAppInfoImpl.LJ();
                        if (iXQAppInfoApiLJ2 == null || (strX3 = iXQAppInfoApiLJ2.x3()) == null) {
                            strX3 = "";
                        }
                        IXQAppInfoApi iXQAppInfoApiLJ3 = XrAppInfoImpl.LJ();
                        if (iXQAppInfoApiLJ3 == null || (updateVersionCode = iXQAppInfoApiLJ3.getUpdateVersionCode()) == null) {
                            updateVersionCode = "";
                        }
                        jSONObject4.put("device_id", deviceID);
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = "1128";
                        }
                        String str = (String) callScope.getCallResult().value;
                        jSONObject4.put("host_aid", str);
                        jSONObject4.put("channel", strX3);
                        jSONObject4.put(Constants.EXTRA_KEY_APP_VERSION, this.LIZIZ);
                        jSONObject4.put("update_version_code", updateVersionCode);
                        CallScope callScope2 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope2.getHasMatched()) {
                            callScope2.getCallResult().value = "com.ss.android.ugc.aweme";
                        }
                        String str2 = (String) callScope2.getCallResult().value;
                        jSONObject4.put(Constants.PACKAGE_NAME, str2);
                        String strLIZIZ = LIZIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("device_id=");
                        sb.append(deviceID);
                        sb.append(", channel_name=");
                        sb.append(strX3);
                        sb.append(", update_version_code=");
                        sb.append(updateVersionCode);
                        sb.append(" , packageName=");
                        sb.append(str2);
                        sb.append(", hostId=");
                        sb.append(str);
                        C1814570xDA.LIZJ(strLIZIZ, StringBuilderCache.release(sb));
                        SDKMonitorUtils.init(XQContext.INSTANCE.getContextSecurity(), LIZ(), jSONObject4, new SDKMonitor.IGetCommonParams() { // from class: X.0xU5
                            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetCommonParams, com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                            public final String getSessionId() {
                                return null;
                            }
                        });
                        this.LIZ = true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.xf.mon.xq", "ensmoin", "java/lang/Throwable", ProfileManager.VERSION);
                        String tag = LIZIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ensureMonitorInit#Init#Failed, stack trace=");
                        sb2.append(Log.getStackTraceString(th));
                        String content = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(content, "content");
                        IXQAlogApi iXQAlogApiLIZ = XrAlogImpl.LIZ();
                        if (iXQAlogApiLIZ != null) {
                            iXQAlogApiLIZ.LJIIIIZZ(tag, content, true);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
        SDKMonitorUtils.getInstance(LIZ()).monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
    }
}
