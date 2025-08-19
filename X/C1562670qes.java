package X;

import android.webkit.WebSettings;
import com.GlobalProxyLancet;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.hybrid.webkit.GlobalProps;
import com.bytedance.lynx.hybrid.webkit.WebKitView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562670qes {
    public static void LIZ(WebKitView webKitView, Map map) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (map == null || map.isEmpty() || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map))) == null) {
            return;
        }
        Object tag = webKitView.getTag(R.id.kwt);
        if (tag == null) {
            GlobalProps globalProps = new GlobalProps();
            globalProps.LIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            WebSettings settings = webKitView.getSettings();
            Intrinsics.checkExpressionValueIsNotNull(settings, "webView.settings");
            settings.setJavaScriptEnabled(true);
            webKitView.addJavascriptInterface(globalProps, "__globalprops");
            webKitView.setTag(R.id.kwt, globalProps);
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZ(LogLevel.D, "injectGlobalProps:successfully set", "webkit");
            return;
        }
        if (!(tag instanceof GlobalProps)) {
            InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("injectGlobalProps:type mismatch, current type is ");
            sb.append(tag.getClass());
            C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb), "webkit");
            return;
        }
        InterfaceC595830NIk interfaceC595830NIk3 = C595820NIj.LIZ;
        C595820NIj.LIZ(LogLevel.D, "injectGlobalProps:already set", "webkit");
        ((GlobalProps) tag).LIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
