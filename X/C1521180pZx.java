package X;

import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.impl.OpenPlatformOfgJsbService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521180pZx extends BaseWebJsBridgeConfig {
    public final String LIZ;
    public final /* synthetic */ ContextProviderFactory LIZIZ;

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final String jsObjectName() {
        return "ToutiaoJSBridge";
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final Boolean jsBridgeDebug() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final IBridgePermissionConfigurator.PermissionCheckingListener permissionCheckingListener() {
        return new IBridgePermissionConfigurator.PermissionCheckingListener() { // from class: X.0pWN
            @Override // com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator.PermissionCheckingListener
            public final void LIZIZ(String str, String str2) {
            }

            @Override // com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator.PermissionCheckingListener
            public final void LIZ(String str, String str2, String str3, boolean z) throws JSONException {
                IMonitorReportService iMonitorReportService;
                if (!z && (iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(this.LIZ.LIZ, IMonitorReportService.class)) != null) {
                    ReportInfo reportInfo = new ReportInfo("bdx_jsb_auth_error", null, null, null, null, Boolean.FALSE, null, null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "xbridge");
                    String str4 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put("bridge_name", str2);
                    if (str3 != null) {
                        str4 = str3;
                    }
                    jSONObject.put("auth_url", str4);
                    jSONObject.put("stage", str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" jsb auth failed");
                    jSONObject.put("failed_reason", StringBuilderCache.release(sb));
                    reportInfo.setCategory(jSONObject);
                    reportInfo.setSampleLevel(3);
                    iMonitorReportService.report(reportInfo);
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final List<String> getIgnoreGeckoSafeHost() {
        return C1520340pYb.LIZ(CollectionsKt__CollectionsJVMKt.listOf("host"), true);
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final List<String> getSafeHost() {
        return C1520340pYb.LIZ(CollectionsKt__CollectionsJVMKt.listOf("host"), false);
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final InterfaceC1520660pZ7 openJsbPermissionValidator() {
        return OpenPlatformOfgJsbService.createIOpenPlatformOfgJsbServicebyMonsterPlugin(false).provideOpenJsbPermissionValidator(this.LIZ);
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final Map<Authenticator, AuthPriority> addCustomAuthenticator() {
        return MapsKt__MapsKt.mutableMapOf(new Pair(OpenPlatformOfgJsbService.createIOpenPlatformOfgJsbServicebyMonsterPlugin(false).provideXbridgeAuthenticator(this.LIZIZ), AuthPriority.HIGH));
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final List<String> getProtectedFunc() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("isAppInstalled");
        arrayList.add("share");
        arrayList.add("open");
        arrayList.add("openThirdApp");
        arrayList.add("copyToClipboard");
        arrayList.add("userInfo");
        arrayList.add("apiParam");
        arrayList.add("openAweme");
        arrayList.add("openSchema");
        arrayList.add("openRecord");
        arrayList.add("publishVideo");
        arrayList.add("openBrowser");
        arrayList.add("bindPhone");
        arrayList.add("fetch");
        arrayList.add("nativeStorage");
        arrayList.add("fetchTaoCommand");
        arrayList.add("sendLog");
        return arrayList;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final List<String> getPublicFunc() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ext_openplatformdy_openConfig");
        arrayList.add("config");
        arrayList.add("appInfo");
        arrayList.add("login");
        arrayList.add("close");
        arrayList.add("openConfig");
        arrayList.add("gallery");
        arrayList.add("toggleGalleryBars");
        arrayList.add("slideShow");
        arrayList.add("relatedShow");
        arrayList.add("toast");
        arrayList.add("slideDownload");
        arrayList.add("requestChangeOrientation");
        arrayList.add("adInfo");
        arrayList.add("openSchoolEdit");
        arrayList.add("formDialogClose");
        arrayList.add("openSchoolEdit");
        arrayList.add("orderResult");
        return arrayList;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final Boolean disableAllPermissionCheck(String str) {
        return Boolean.valueOf(BulletService.createIBulletServicebyMonsterPlugin(false).isCloseJsbAuth(str));
    }

    public C1521180pZx(ContextProviderFactory contextProviderFactory) {
        BulletContext bulletContext;
        String bid;
        this.LIZIZ = contextProviderFactory;
        IBulletContainer iBulletContainer = (IBulletContainer) contextProviderFactory.provideInstance(IBulletContainer.class);
        this.LIZ = (iBulletContainer == null || (bulletContext = iBulletContainer.getBulletContext()) == null || (bid = bulletContext.getBid()) == null) ? "default_bid" : bid;
    }
}
