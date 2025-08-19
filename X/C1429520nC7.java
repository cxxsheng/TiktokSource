package X;

import android.net.Uri;
import android.util.Pair;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0nC7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429520nC7 extends BaseStatefulMethod<JsonObject, String> {
    public Disposable a;
    public boolean b;
    public IAnnieNetworkService c;
    public FetchTimingSession d;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        FetchTimingSession fetchTimingSession = this.d;
        if (fetchTimingSession != null) {
            fetchTimingSession.clear();
        }
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final List<Pair<String, String>> LJIIJ(JsonObject jsonObject) {
        String asString;
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet()");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            arrayList.add(new Pair(key, asString));
        }
        return arrayList;
    }

    public static JsonObject LJIIIZ(AnnieResponse annieResponse) {
        JsonObject jsonObject = new JsonObject();
        JsonParser jsonParser = new JsonParser();
        byte[] body = annieResponse.getBody();
        Intrinsics.checkNotNullExpressionValue(body, "httpResponse.body");
        jsonObject.add("raw", GsonProtectorUtils.parse(jsonParser, new String(body, Charsets.UTF_8)).getAsJsonObject());
        JsonObject jsonObject2 = new JsonObject();
        String strHeader = annieResponse.header("x-tt-logid");
        if (strHeader == null) {
            strHeader = "";
        }
        jsonObject2.addProperty("x-tt-logid", strHeader);
        jsonObject.add("header", jsonObject2.getAsJsonObject());
        return jsonObject;
    }

    public final String LJIIIIZZ(JsonObject jsonObject, String str) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "params.entrySet()");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            String string = null;
            try {
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (jsonElement != null) {
                    string = jsonElement.getAsString();
                }
            } catch (UnsupportedOperationException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.fet5", "apar2", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                JsonElement jsonElement2 = (JsonElement) entry.getValue();
                if (jsonElement2 != null) {
                    string = jsonElement2.toString();
                }
            }
            if (string == null) {
                string = "";
            }
            builderBuildUpon.appendQueryParameter(str2, string);
        }
        String string2 = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "parse(this).buildUpon()\n…             }.toString()");
        return string2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(com.google.gson.JsonObject r18, final com.bytedance.ies.web.jsbridge2.CallContext r19) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1429520nC7.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
