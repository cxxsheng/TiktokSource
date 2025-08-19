package Y;

import X.C1429520nC7;
import X.C1429550nCA;
import X.C2376871HuM;
import android.text.TextUtils;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.functions.Function;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AFunctionS12S1400000_30 implements Function {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object apply$0(AFunctionS12S1400000_30 aFunctionS12S1400000_30, Object obj) throws IOException {
        JsonObject jsonObjectLJIIIZ;
        String asString;
        byte[] byteArray;
        String str;
        String asString2;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FetchTimingSession fetchTimingSession = ((C1429520nC7) aFunctionS12S1400000_30.l1).d;
        if (fetchTimingSession != null) {
            fetchTimingSession.recordNetStartTiming();
        }
        IAnnieNetworkService iAnnieNetworkService = null;
        if (it.hashCode() == 3446944 && it.equals("post")) {
            C1429520nC7 c1429520nC7 = (C1429520nC7) aFunctionS12S1400000_30.l1;
            String str2 = aFunctionS12S1400000_30.s0;
            JsonObject jsonObject = (JsonObject) aFunctionS12S1400000_30.l2;
            JsonObject jsonObject2 = (JsonObject) ((Ref.ObjectRef) aFunctionS12S1400000_30.l3).element;
            JsonObject jsonObject3 = (JsonObject) aFunctionS12S1400000_30.l4;
            c1429520nC7.getClass();
            JsonElement jsonElement = jsonObject.get("Content-Type");
            if (jsonElement != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            if (Intrinsics.areEqual(asString, "application/json")) {
                String string = jsonObject3.toString();
                Intrinsics.checkNotNullExpressionValue(string, "postData.toString()");
                byteArray = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(byteArray, "getBytes(...)");
                str = "application/json; charset=UTF-8";
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject3.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "postData.entrySet()");
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (byteArrayOutputStream.size() > 0) {
                        byteArrayOutputStream.write(38);
                    }
                    String name = URLEncoder.encode((String) entry.getKey(), "UTF-8");
                    JsonElement jsonElement2 = (JsonElement) entry.getValue();
                    if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                        asString2 = "";
                    }
                    String value = URLEncoder.encode(asString2, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(\"UTF-8\")");
                    byte[] bytes = name.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byteArrayOutputStream.write(bytes);
                    byteArrayOutputStream.write(61);
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    Charset charsetForName2 = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(\"UTF-8\")");
                    byte[] bytes2 = value.getBytes(charsetForName2);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    byteArrayOutputStream.write(bytes2);
                }
                byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "ByteArrayOutputStream()\n…          }.toByteArray()");
                str = "application/x-www-form-urlencoded; charset=UTF-8";
            }
            IAnnieNetworkService iAnnieNetworkService2 = c1429520nC7.c;
            if (iAnnieNetworkService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("service");
            } else {
                iAnnieNetworkService = iAnnieNetworkService2;
            }
            AnnieResponse it3 = iAnnieNetworkService.post(c1429520nC7.LJIIIIZZ(jsonObject2, str2), c1429520nC7.LJIIJ(jsonObject), str, byteArray).execute();
            Intrinsics.checkNotNullExpressionValue(it3, "it");
            jsonObjectLJIIIZ = C1429520nC7.LJIIIZ(it3);
        } else {
            C1429520nC7 c1429520nC72 = (C1429520nC7) aFunctionS12S1400000_30.l1;
            String str3 = aFunctionS12S1400000_30.s0;
            JsonObject jsonObject4 = (JsonObject) aFunctionS12S1400000_30.l2;
            JsonObject jsonObject5 = (JsonObject) ((Ref.ObjectRef) aFunctionS12S1400000_30.l3).element;
            IAnnieNetworkService iAnnieNetworkService3 = c1429520nC72.c;
            if (iAnnieNetworkService3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("service");
            } else {
                iAnnieNetworkService = iAnnieNetworkService3;
            }
            AnnieResponse it4 = iAnnieNetworkService.get(c1429520nC72.LJIIIIZZ(jsonObject5, str3), c1429520nC72.LJIIJ(jsonObject4)).execute();
            Intrinsics.checkNotNullExpressionValue(it4, "it");
            jsonObjectLJIIIZ = C1429520nC7.LJIIIZ(it4);
        }
        FetchTimingSession fetchTimingSession2 = ((C1429520nC7) aFunctionS12S1400000_30.l1).d;
        if (fetchTimingSession2 != null) {
            fetchTimingSession2.recordNetEndTiming();
        }
        return jsonObjectLJIIIZ;
    }

    public static final Object apply$1(AFunctionS12S1400000_30 aFunctionS12S1400000_30, Object obj) throws JSONException, IOException {
        C1429550nCA c1429550nCA = (C1429550nCA) aFunctionS12S1400000_30.l1;
        JSONObject jSONObject = (JSONObject) aFunctionS12S1400000_30.l2;
        String str = aFunctionS12S1400000_30.s0;
        JSONObject jSONObject2 = (JSONObject) aFunctionS12S1400000_30.l3;
        JSONObject jSONObject3 = (JSONObject) aFunctionS12S1400000_30.l4;
        String str2 = (String) obj;
        c1429550nCA.getClass();
        if (LiveFlavorUtils.isDouyin && jSONObject != null && str.contains("aweme/v1/user/") && !TextUtils.isEmpty(jSONObject.optString("sec_user_id"))) {
            jSONObject.remove("anchor_id");
        }
        if (TextUtils.equals(str2, "post")) {
            C1429550nCA.LJFF(jSONObject2);
            String strLJ = C1429550nCA.LJ(str, jSONObject);
            ArrayList arrayList = new ArrayList();
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    arrayList.add(new C2376871HuM(next, jSONObject2.optString(next, "")));
                }
            }
            String strFilterRequestUrl = ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).filterRequestUrl(strLJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(((IHostNetwork) ServiceManager.getService(IHostNetwork.class)).getHostDomain());
            sb.append(strFilterRequestUrl);
            String strRelease = StringBuilderCache.release(sb);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2376871HuM c2376871HuM = (C2376871HuM) it.next();
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                try {
                    String strEncode = URLEncoder.encode(c2376871HuM.a, "UTF-8");
                    String strEncode2 = URLEncoder.encode(c2376871HuM.b, "UTF-8");
                    byteArrayOutputStream.write(strEncode.getBytes(Charset.forName("UTF-8")));
                    byteArrayOutputStream.write(61);
                    byteArrayOutputStream.write(strEncode2.getBytes(Charset.forName("UTF-8")));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.act1.ins3.fet9", "hpo", "java/io/IOException", ProfileManager.VERSION);
                    throw new RuntimeException(e);
                }
            }
            return new JSONObject(new String(((INetworkService) ServiceManager.getService(INetworkService.class)).post(strRelease, C1429550nCA.LJI(jSONObject3), "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).LIZ().LJ));
        }
        C1429550nCA.LJFF(jSONObject);
        String strLJ2 = C1429550nCA.LJ(str, jSONObject);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(((IHostNetwork) ServiceManager.getService(IHostNetwork.class)).getHostDomain());
        sb2.append(strLJ2);
        return new JSONObject(new String(((INetworkService) ServiceManager.getService(INetworkService.class)).get(StringBuilderCache.release(sb2), C1429550nCA.LJI(jSONObject3)).LIZ().LJ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AFunctionS12S1400000_30(Object obj, C1429520nC7 c1429520nC7, String str, JsonObject jsonObject, Ref.ObjectRef<JsonObject> objectRef, JsonObject jsonObject2) {
        this.$t = jsonObject2;
        this.l1 = obj;
        this.s0 = c1429520nC7;
        this.l2 = str;
        this.l3 = jsonObject;
        this.l4 = objectRef;
    }
}
