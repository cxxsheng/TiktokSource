package X;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BmH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218981BmH implements InterfaceC2219011BmK {
    public static final Map<String, String> LJ = new HashMap();
    public List<JSONObject> LIZ = new ArrayList();
    public Map<String, List<String>> LIZIZ = new HashMap();
    public final Map<String, List<String>> LIZJ = new HashMap();
    public final Map<String, String> LIZLLL = new HashMap();

    @Override // X.InterfaceC2219011BmK
    public final void LIZIZ() {
        LIZJ();
    }

    public final void LIZJ() {
        Iterator<JSONObject> it = this.LIZ.iterator();
        while (it.hasNext()) {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prohibited_ad_images", it.next(), "com.ss.android.ugc.aweme.bullet.safely.AutomaticAdsBlocker", "com.ss.android.ugc.aweme.bullet.safely.AutomaticAdsBlocker", "flushCache", "()V", "0");
        }
        this.LIZ = new ArrayList();
    }

    public C2218981BmH(Map<String, String> map) {
        HashMap map2 = (HashMap) LJ;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
        C470880IRv.LIZIZ();
    }

    public static String LIZLLL(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2219001BmJ c2219001BmJ = (C2219001BmJ) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", c2219001BmJ.LIZ);
                jSONObject.put("score", c2219001BmJ.LIZIZ);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.aut12", "gjfolog10", "org/json/JSONException", ProfileManager.VERSION);
            LJ("json", "Failed to create json jog - " + e);
        }
        return jSONArray.toString();
    }

    public static void LJ(String str, String str2) throws JSONException {
        C1181120gjT.LIZ("AutomaticAdsBlocker", str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PushMessageHelper.ERROR_TYPE, str);
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str2);
            Map<String, String> map = LJ;
            if (!((HashMap) map).isEmpty()) {
                if (((HashMap) map).get("query") != null) {
                    jSONObject.put("query", ((HashMap) map).get("query"));
                }
                if (((HashMap) map).get("search_id") != null) {
                    jSONObject.put("search_id", ((HashMap) map).get("search_id"));
                }
                if (((HashMap) map).get("search_result_id") != null) {
                    jSONObject.put("search_result_id", ((HashMap) map).get("search_result_id"));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.aut12", "ler", "org/json/JSONException", ProfileManager.VERSION);
            C1181120gjT.LIZIZ("AutomaticAdsBlocker", "Exception when filling JSONObject for logError: " + e);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prohibited_ad_images_error", jSONObject, "com.ss.android.ugc.aweme.bullet.safely.AutomaticAdsBlocker", "com.ss.android.ugc.aweme.bullet.safely.AutomaticAdsBlocker", "logError", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @Override // X.InterfaceC2219011BmK
    public final void LIZ(final WebView webView, List<C2219001BmJ> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult of size: ");
        sb.append(list.size());
        C1181120gjT.LIZ("AutomaticAdsBlocker", StringBuilderCache.release(sb));
        if (webView == null) {
            C1181120gjT.LIZIZ("AutomaticAdsBlocker", "webView is null");
            return;
        }
        C1181120gjT.LIZ("AutomaticAdsBlocker", "doBlockAd");
        if (!list.isEmpty()) {
            float fFloatValue = C470890IRw.LIZ.LJIIJJI().floatValue();
            final ArrayList arrayList = new ArrayList();
            for (C2219001BmJ c2219001BmJ : list) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Scanning item of ");
                sb2.append(c2219001BmJ.LIZIZ);
                sb2.append(" - ");
                String strRelease = StringBuilderCache.release(sb2);
                String str = c2219001BmJ.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(str);
                C1181120gjT.LIZ("AutomaticAdsBlocker", StringBuilderCache.release(sb3));
                if (c2219001BmJ.LIZIZ >= fFloatValue && !TextUtils.isEmpty(c2219001BmJ.LIZ)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Attempt to remove item of score:");
                    sb4.append(c2219001BmJ.LIZIZ);
                    sb4.append(" - ");
                    String strRelease2 = StringBuilderCache.release(sb4);
                    String str2 = c2219001BmJ.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease2);
                    sb5.append(str2);
                    C1181120gjT.LIZ("AutomaticAdsBlocker", StringBuilderCache.release(sb5));
                    arrayList.add(c2219001BmJ);
                }
            }
            if (!arrayList.isEmpty()) {
                final String url = webView.getUrl();
                final String strLIZIZ = C470890IRw.LIZ.LIZIZ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("FrontendConfig: ");
                sb6.append(strLIZIZ);
                C1181120gjT.LIZ("AutomaticAdsBlocker", StringBuilderCache.release(sb6));
                Object[] objArr = new Object[3];
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C2219001BmJ) it.next()).LIZ);
                }
                objArr[0] = new JSONArray((Collection) arrayList2);
                objArr[1] = Boolean.FALSE;
                objArr[2] = strLIZIZ;
                webView.evaluateJavascript(String.format("javascript:window.badPicHrefFilter(%s, %b, %s)", objArr), new ValueCallback<String>(webView, url, arrayList, strLIZIZ) { // from class: X.1BmI
                    public final /* synthetic */ String LIZ;
                    public final /* synthetic */ List LIZIZ;
                    public final /* synthetic */ String LIZJ;

                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(String str3) throws JSONException {
                        try {
                            JSONObject jSONObject = new JSONObject(str3);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("FE response: ");
                            sb7.append(jSONObject);
                            C1181120gjT.LIZ("AutomaticAdsBlocker", StringBuilderCache.release(sb7));
                            this.LIZLLL.getClass();
                            this.LIZLLL.LJFF(this.LIZ, this.LIZIZ, jSONObject);
                            jSONObject.put("page_url", this.LIZ);
                            C2218981BmH c2218981BmH = this.LIZLLL;
                            List list2 = this.LIZIZ;
                            c2218981BmH.getClass();
                            jSONObject.put("prohibited_ad_image_urls", C2218981BmH.LIZLLL(list2));
                            jSONObject.put("model_name", ((C2219001BmJ) this.LIZIZ.get(0)).LIZJ);
                            jSONObject.put("frontend_config", this.LIZJ);
                            for (C2219001BmJ c2219001BmJ2 : this.LIZIZ) {
                                C2218981BmH c2218981BmH2 = this.LIZLLL;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("Result: ");
                                sb8.append(jSONObject);
                                sb8.append(" - ");
                                StringBuilderCache.release(sb8);
                                c2218981BmH2.getClass();
                            }
                            Map<String, String> map = C2218981BmH.LJ;
                            if (((HashMap) map).get("query") != null) {
                                jSONObject.put("query", ((HashMap) map).get("query"));
                            }
                            if (((HashMap) map).get("search_id") != null) {
                                jSONObject.put("search_id", ((HashMap) map).get("search_id"));
                            }
                            if (((HashMap) map).get("search_result_id") != null) {
                                jSONObject.put("search_result_id", ((HashMap) map).get("search_result_id"));
                            }
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("Append log entry: ");
                            sb9.append(jSONObject);
                            C1181120gjT.LIZ("AutomaticAdsBlocker", StringBuilderCache.release(sb9));
                            ((ArrayList) this.LIZLLL.LIZ).add(jSONObject);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.AutomaticAdsBlocker$1", "orec1va", "org/json/JSONException", ProfileManager.VERSION);
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append(" - ");
                            sb10.append(e);
                            C2218981BmH.LJ("json", StringBuilderCache.release(sb10));
                        }
                    }

                    {
                        this.LIZ = url;
                        this.LIZIZ = arrayList;
                        this.LIZJ = strLIZIZ;
                    }
                });
            }
        }
    }

    public final void LJFF(String str, List list, JSONObject jSONObject) {
        String str2;
        String strOptString = jSONObject.optString("removed_ad_images");
        if (strOptString != null && strOptString.length() > 0) {
            if (new JSONObject(strOptString).length() > 0) {
                String strOptString2 = jSONObject.optString("page_type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FE has removed images from the page type:");
                sb.append(strOptString2);
                sb.append(": ");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(str);
                C1181120gjT.LIZ("AutomaticAdsBlocker", StringBuilderCache.release(sb2));
                ((HashMap) this.LIZLLL).put(str, strOptString2);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("No ad image removed for ");
            if (!list.isEmpty()) {
                str2 = ((C2219001BmJ) list.get(0)).LIZ;
            } else {
                str2 = "";
            }
            sb3.append(str2);
            sb3.append(" on :");
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(str);
            C1181120gjT.LIZ("AutomaticAdsBlocker", StringBuilderCache.release(sb4));
        }
    }
}
