package X;

import android.net.Uri;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521190pZy extends BaseWebJsBridgeConfig {
    public final ContextProviderFactory LIZ;

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final String jsObjectName() {
        return "ToutiaoJSBridge";
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final Boolean jsBridgeDebug() {
        return Boolean.FALSE;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final InterfaceC1520660pZ7 openJsbPermissionValidator() {
        return new InterfaceC1520660pZ7() { // from class: X.0pYw
            @Override // X.InterfaceC1520660pZ7
            public final boolean shouldValidateUrl(String str) {
                if (str == null) {
                    return false;
                }
                return C1520520pYt.LIZ.LIZ.containsKey(Uri.parse(str).getHost());
            }

            @Override // X.InterfaceC1520660pZ7
            public final boolean shouldIntercept(String str, String str2) throws JSONException {
                boolean z = false;
                if (str == null || str2 == null) {
                    return false;
                }
                Uri uri = Uri.parse(str);
                C1520530pYu c1520530pYu = C1520520pYt.LIZ;
                HashMap<String, String> map = c1520530pYu.LIZ.get(uri.getHost());
                if (map != null) {
                    z = !map.containsKey(str2);
                }
                IMonitorReportService iMonitorReportService = (IMonitorReportService) this.LIZ.LIZ.provideInstance(IMonitorReportService.class);
                if (iMonitorReportService != null) {
                    ReportInfo reportInfo = new ReportInfo("open_jsb_monitor", null, null, null, null, Boolean.FALSE, null, null);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("trigger", "open_jsb_auth");
                    jSONObject.put("type", "jsb");
                    jSONObject.put("bridge_name", str2);
                    jSONObject.put("bridge_access", String.valueOf(!z));
                    jSONObject.put("bridge_list", String.valueOf(c1520530pYu.LIZ.get(uri.getHost())));
                    jSONObject.put("stage", "open_jsb_auth");
                    reportInfo.setCategory(jSONObject);
                    iMonitorReportService.report(reportInfo);
                }
                return z;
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

    public C1521190pZy(ContextProviderFactory contextProviderFactory) {
        this.LIZ = contextProviderFactory;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public final Boolean disableAllPermissionCheck(String str) {
        return Boolean.valueOf(LocalTest.get().enableBoeJsAPIPermissionCheckBypass());
    }
}
