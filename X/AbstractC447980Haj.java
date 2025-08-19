package X;

import O.O;
import android.app.Application;
import android.content.Context;
import com.bytedance.common.model.ClientDisplayFeature;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.AppLog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.0Haj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC447980Haj extends IPushCommonConfiguration {
    public final String TAG = "AbsBDPushConfiguration";
    public Application mApplication;

    public boolean autoInitRedBadge() {
        return true;
    }

    public boolean enableALog() {
        return true;
    }

    public boolean enableAutoInit() {
        return true;
    }

    public boolean enableAutoRequestSettings() {
        return false;
    }

    public boolean enableAutoStart() {
        return true;
    }

    public boolean enableEncryptPassThroughMsg() {
        return false;
    }

    public boolean enableRealTimeReportEvent() {
        return false;
    }

    public String getAdmPayloadName() {
        return "payload";
    }

    public abstract C448850Hc8 getBDPushBaseConfiguration();

    public InterfaceC448900HcD getCustomNotificationBuilder() {
        return null;
    }

    public int[] getCustomSoundsRes() {
        return null;
    }

    public String getDefaultNotificationChannelName() {
        return null;
    }

    public String getFcmPayloadName() {
        return "payload";
    }

    public InterfaceC448860Hc9 getHMSLowVersionCallback() {
        return null;
    }

    public InterfaceC448890HcC getHttpCommonParams() {
        return null;
    }

    public InterfaceC448870HcA getI18nCommonParams() {
        return null;
    }

    public C0HIB getITracingMonitor() {
        return null;
    }

    public InterfaceC448940HcH getIVerifyFailedListener() {
        return null;
    }

    public int getLogLevel() {
        return 3;
    }

    public abstract InterfaceC448950HcI getOnPushClickListener();

    public InterfaceC448550Hbe getOnPushReceiveHandler() {
        return null;
    }

    public String getPushAlogInstanceName() {
        return null;
    }

    public List<C0HKX> getPushLifeAdapters() {
        return null;
    }

    public C0HIC getPushMonitor() {
        return null;
    }

    public InterfaceC448910HcE getPushMsgShowInterceptor() {
        return null;
    }

    public InterfaceC448920HcF getRegisterResultCallback() {
        return null;
    }

    public InterfaceC448930HcG getRevokeEventInterceptor() {
        return null;
    }

    public InterfaceC448880HcB getUrlFilter() {
        return null;
    }

    public boolean isBoe() {
        return false;
    }

    public boolean isDebug() {
        return false;
    }

    public boolean isForbidSDKClickEvent() {
        return false;
    }

    public boolean isPreInstallVersion() {
        return false;
    }

    public Application getApplication() {
        return this.mApplication;
    }

    public ClientDisplayFeature getClientDisplayFeature() {
        return new ClientDisplayFeature();
    }

    public C447790HaQ getConfiguration() {
        getBDPushBaseConfiguration();
        getApplication();
        throw null;
    }

    public C0HK3 getEventSender() {
        return new C0HK3() { // from class: X.0Hcq
            @Override // com.bytedance.common.push.interfaze.IPushCommonEventSender
            public final void onEventV3(String str, JSONObject jSONObject) {
                C0HZA.LIZIZ("DefaultEventSender", O.C("[onEventV3] ", str));
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.push.configuration.DefaultEventSender", "com.bytedance.push.configuration.DefaultEventSender", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonEventSender
            public void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onEventV2] tag:");
                sb.append(str2);
                sb.append(" category:");
                sb.append(str);
                sb.append(" label:");
                sb.append(str3);
                sb.append(" ext_json:");
                sb.append(jSONObject);
                C0HZA.LIZIZ("DefaultEventSender", StringBuilderCache.release(sb));
                AppLog.onEvent(context, str, str2, str3, j, j2, jSONObject);
            }
        };
    }

    public InterfaceC451330Hg8 getImageDownloader() {
        return new C451340Hg9();
    }

    public InterfaceC449000HcN getKeyConfiguration() {
        getBDPushBaseConfiguration();
        throw null;
    }

    public InterfaceC448540Hbd getSoLoader() {
        return new C448530Hbc();
    }

    public InterfaceC445180HQz getSoundDownloader() {
        return new C445170HQy();
    }

    public long getDefaultInitTimeout() {
        return TimeUnit.MINUTES.toMillis(2L);
    }

    public String getProcess() {
        return ToolUtils.LJIIIIZZ(getApplication());
    }

    public AbstractC447980Haj(Application application) {
        this.mApplication = application;
    }
}
