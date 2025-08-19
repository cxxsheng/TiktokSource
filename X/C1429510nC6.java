package X;

import android.net.Uri;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.gson.ILiveGsonService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.HttpResponse;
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

/* renamed from: X.0nC6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429510nC6 extends BaseStatefulMethod<JsonObject, String> {
    public Disposable a;
    public boolean b;
    public FetchTimingSession c;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        FetchTimingSession fetchTimingSession = this.c;
        if (fetchTimingSession != null) {
            fetchTimingSession.clear();
        }
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final List<NameValuePair> LJIIJ(JsonObject jsonObject) {
        String asString;
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            arrayList.add(new NameValuePair(str, asString));
        }
        return arrayList;
    }

    public static JsonObject LJIIIZ(HttpResponse httpResponse) {
        JsonObject jsonObject = new JsonObject();
        JsonParser rVar = ((ILiveGsonService) ServiceManager.LJIIJ(ILiveGsonService.class)).parser();
        byte[] bArr = httpResponse.LJ;
        Intrinsics.checkNotNullExpressionValue(bArr, "getBody(...)");
        jsonObject.add("raw", GsonProtectorUtils.parse(rVar, new String(bArr, Charsets.UTF_8)).getAsJsonObject());
        JsonObject jsonObject2 = new JsonObject();
        String strLIZ = httpResponse.LIZ("x-tt-logid");
        if (strLIZ == null) {
            strLIZ = "";
        }
        jsonObject2.addProperty("x-tt-logid", strLIZ);
        jsonObject.add("header", jsonObject2.getAsJsonObject());
        return jsonObject;
    }

    public final String LJIIIIZZ(JsonObject jsonObject, String str) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.fet5", "apar2", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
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
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(com.google.gson.JsonObject r20, com.bytedance.ies.web.jsbridge2.CallContext r21) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1429510nC6.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
