package X;

import android.webkit.WebView;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0pcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522680pcN extends WebChromeClientDelegate {
    public C1522680pcN(ArgusWebDelegate secureDelegate) {
        Intrinsics.checkNotNullParameter(secureDelegate, "secureDelegate");
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        C1522690pcO c1522690pcO;
        if (!IConditionCallKt.enableWebTokenAuthLogic()) {
            return;
        }
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "bytedance://argus_native_monitor/", false, 2, null)) {
            String strSubstring = str.substring(33);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            try {
                JSONObject jSONObject = new JSONObject(strSubstring);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
                while (true) {
                    if (itKeys.hasNext()) {
                        String key = itKeys.next();
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        if (StringsKt__StringsJVMKt.startsWith$default(key, "err_", false, 2, null)) {
                            c1522690pcO = new C1522690pcO("argus_error_inject_script", 0, "argus_hybrid_error");
                            break;
                        }
                    } else {
                        c1522690pcO = new C1522690pcO("argus_inject_script", 3, "argus_verify_client");
                        break;
                    }
                }
                CustomInfo.Builder builder = new CustomInfo.Builder(c1522690pcO.LIZ);
                builder.setCategory(jSONObject);
                builder.setBid(c1522690pcO.LIZJ);
                builder.setSample(c1522690pcO.LIZIZ);
                WebViewMonitorHelper.getInstance().customReport((WebView) null, builder.build());
                if (BulletEnv.Companion.getInstance().LIZ) {
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("argus_inject_script: ");
                    sb.append(strSubstring);
                    hybridLogger.i("ArgusWebChromeClient", StringBuilderCache.release(sb), null, null);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.sec10.ArgusWebChromeClient", "ocon39me", "java/lang/Exception", ProfileManager.VERSION);
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("argus_error_inject_script: ");
                sb2.append(strSubstring);
                sb2.append(", error: ");
                sb2.append(e.getMessage());
                hybridLogger2.e("ArgusWebChromeClient", StringBuilderCache.release(sb2), null, null);
                return;
            }
        }
        super.onConsoleMessage(str, i, str2);
    }
}
