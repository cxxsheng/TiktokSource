package X;

import com.GlobalProxyLancet;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.hybrid.webkit.GlobalProps;
import com.bytedance.lynx.hybrid.webkit.WebKitInitParams;
import com.bytedance.lynx.hybrid.webkit.WebKitView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0qej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562580qej {
    public final void LIZ(IKitView iKitView, Map<String, Object> map) {
        if ((iKitView instanceof WebKitView) && iKitView != null) {
            C1563440qg7.LIZ.getClass();
            C1562670qes.LIZ((WebKitView) iKitView, map);
        }
    }

    public final void LIZIZ(IKitView iKitView, Map<String, Object> map) {
        JSONObject jSONObject;
        if ((iKitView instanceof WebKitView) && iKitView != null) {
            WebKitView webKitView = (WebKitView) iKitView;
            C1563440qg7.LIZ.getClass();
            if (map != null && !map.isEmpty()) {
                Object tag = webKitView.getTag(R.id.kwt);
                if (tag == null) {
                    C1562670qes.LIZ(webKitView, map);
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    C595820NIj.LIZ(LogLevel.D, "GlobalProps not set, just call inject", "webkit");
                } else if (!(tag instanceof GlobalProps)) {
                    InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateGlobalProps:type mismatch, current type is ");
                    sb.append(tag.getClass());
                    C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb), "webkit");
                } else {
                    InterfaceC595830NIk interfaceC595830NIk3 = C595820NIj.LIZ;
                    C595820NIj.LIZ(LogLevel.D, "updateGlobalProps:already set", "webkit");
                    GlobalProps globalProps = (GlobalProps) tag;
                    String str = globalProps.LIZ;
                    if (str != null) {
                        jSONObject = new JSONObject(str);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    globalProps.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
            }
            WebKitInitParams initParams$hybrid_web_release = webKitView.getInitParams$hybrid_web_release();
            if (initParams$hybrid_web_release != null) {
                initParams$hybrid_web_release.setGlobalProps(map);
            }
            webKitView.sendEventByJSON("globalPropsUpdated", null);
        }
    }
}
