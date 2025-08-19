package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import com.bytedance.lynx.webview.adblock.TTAdblockEngineFactory;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import org.json.JSONException;

/* renamed from: X.19pJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21699019pJ {
    public volatile C21698219pB LIZ;
    public volatile C21698219pB LIZIZ;
    public volatile C21698219pB LIZJ;
    public volatile C21698219pB LIZLLL;
    public volatile C21698219pB LJ;

    public C21699019pJ() throws JSONException {
        boolean z;
        C21704119q8.LIZLLL("TTAdblockInterceptor");
        this.LIZJ = TTAdblockEngineFactory.LIZ("sys_js_implicit_", Setting.LIZLLL().LJII("scc_block_rules_implicit"));
        this.LIZLLL = TTAdblockEngineFactory.LIZ("sys_ad_whitelist_", Setting.LIZLLL().LJII("scc_whitelist_rules"));
        boolean zLIZJ = Setting.LIZLLL().LIZJ("sdk_enable_scc_adblock_js", false);
        if (zLIZJ) {
            this.LIZIZ = TTAdblockEngineFactory.LIZ("sys_js_block_", Setting.LIZLLL().LJII("scc_adblock_js_2"));
            EventType eventType = EventType.ADBLOCK_PARSE_RULES_FROM_SETTING;
            if (this.LIZIZ != null) {
                z = true;
            } else {
                z = false;
            }
            EventStatistics.LJ(eventType, Boolean.valueOf(z));
        }
        if (Setting.LIZLLL().LIZJ("scc_cs_sys_enable", false)) {
            this.LJ = TTAdblockEngineFactory.LIZ("sys_cs_whitelist_", Setting.LIZLLL().LJII("scc_cs_white_list"));
        }
        EventStatistics.LIZ(Boolean.valueOf(zLIZJ), "scc_adblock_js_switch");
        EventStatistics.LIZ(Boolean.valueOf(this.LIZIZ != null), "scc_parse_setting_rules");
    }

    public final synchronized boolean LIZ(String str, String str2) {
        if (this.LJ == null) {
            return false;
        }
        return this.LJ.LIZ(str, str2, TTAdblockEngineFactory.ResourceType.kMainFrame);
    }

    public static TTAdblockEngineFactory.ResourceType LIZIZ(WebResourceRequest webResourceRequest, String str) {
        int i;
        String str2 = webResourceRequest.getRequestHeaders().get("Resource-Type");
        if (!TextUtils.isEmpty(str2) && (i = Integer.parseInt(str2)) >= TTAdblockEngineFactory.ResourceType.kMainFrame.getValue() && i <= TTAdblockEngineFactory.ResourceType.kNavigationPreload.getValue()) {
            return TTAdblockEngineFactory.ResourceType.getType(i);
        }
        Uri url = webResourceRequest.getUrl();
        if (str != null && !str.equals(url.toString())) {
            TTAdblockEngineFactory.ResourceType resourceType = TTAdblockEngineFactory.ResourceType.kSubResource;
            String path = url.getPath();
            if (path != null) {
                String lowerCase = path.toLowerCase();
                if (lowerCase.endsWith(".gif")) {
                    return TTAdblockEngineFactory.ResourceType.kImage;
                }
                if (!lowerCase.endsWith(".js") && !lowerCase.endsWith(".php") && !lowerCase.endsWith(".jss")) {
                    if (lowerCase.endsWith(".css")) {
                        return TTAdblockEngineFactory.ResourceType.kStylesheet;
                    }
                    if (lowerCase.endsWith(".html")) {
                        if (str.equals(url.toString())) {
                            return TTAdblockEngineFactory.ResourceType.kMainFrame;
                        }
                        return TTAdblockEngineFactory.ResourceType.kSubFrame;
                    }
                    if (!lowerCase.endsWith(".jpg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".bmp")) {
                        return resourceType;
                    }
                    return TTAdblockEngineFactory.ResourceType.kImage;
                }
                return TTAdblockEngineFactory.ResourceType.kScript;
            }
            return resourceType;
        }
        return TTAdblockEngineFactory.ResourceType.kMainFrame;
    }
}
