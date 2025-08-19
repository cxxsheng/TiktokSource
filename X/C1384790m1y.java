package X;

import android.webkit.WebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.ss.android.ugc.aweme.sticker.data.HotSpotStruct;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0m1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384790m1y {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(WebView webView, String str, List list, HotSpotStruct hotSpotStruct) throws JSONException {
        if (webView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("contentHTML", str);
            if (list != null && (!list.isEmpty())) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("hashtagList", jSONArray);
            }
            if (hotSpotStruct != null) {
                jSONObject.put("hotWord", hotSpotStruct.getHotSpotWord());
                jSONObject.put("hotSentenceId", hotSpotStruct.getHotSpotId());
            }
            JsbridgeEventHelper jsbridgeEventHelper = JsbridgeEventHelper.INSTANCE;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONObject);
            jsbridgeEventHelper.sendEvent("editor.onSetContentFromNative", jSONObject2, webView);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JsbridgeEventHelper sendEvent onSetContentFromNative, data : contentHTML = ");
            sb.append(str);
            sb.append(" , hashtagList = (");
            sb.append(list);
            sb.append("), hotSpotTag = ");
            sb.append(hotSpotStruct);
            C535310KsI.LIZ(StringBuilderCache.release(sb));
        }
    }
}
