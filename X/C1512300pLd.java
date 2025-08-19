package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512300pLd implements InterfaceC617402Mf {
    public final InterfaceC1512310pLe LIZ;
    public final C1517560pU7 LIZIZ;

    public C1512300pLd(InterfaceC1512310pLe callHandler, C1517560pU7 methodListenerStore) {
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        Intrinsics.checkNotNullParameter(methodListenerStore, "methodListenerStore");
        this.LIZ = callHandler;
        this.LIZIZ = methodListenerStore;
    }

    @Override // X.InterfaceC617402Mf
    public final void get(String url, final String callbackId, Map headers, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        this.LIZIZ.LIZLLL("fetch", callbackId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", url);
        jSONObject.put("method", FetchV3Method.METHOD_GET);
        jSONObject.put("headers", C618202Mn.LJ(headers));
        jSONObject.put("pb_extras", C618202Mn.LJ(map));
        this.LIZ.LIZ("fetch", C1516580pSX.LIZIZ(jSONObject), new InterfaceC1510340pIT() { // from class: X.0pLb
            @Override // X.InterfaceC1510340pIT
            public final void onFail(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.LIZIZ.LIZJ("fetch", callbackId, C607202Ih.LIZ(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
            }

            @Override // X.InterfaceC1510340pIT
            public final void LIZ(Map<String, ?> map2) {
                Intrinsics.checkNotNullParameter(map2, "map");
                if (map2.get("__jsb2__data__") != null) {
                    C1517560pU7 c1517560pU7 = this.LIZ.LIZIZ;
                    Object obj = map2.get("__jsb2__data__");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    c1517560pU7.LIZJ("fetch", callbackId, (JSONObject) obj);
                    return;
                }
                this.LIZ.LIZIZ.LIZJ("fetch", callbackId, new JSONObject(map2));
            }
        });
    }

    @Override // X.InterfaceC617402Mf
    public final void LIZ(String url, Map<String, String> headers, String mimeType, JSONObject body, Map<String, String> map, final String callbackId) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        this.LIZIZ.LIZLLL("fetch", callbackId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", url);
        jSONObject.put("method", "post");
        jSONObject.put("headers", C618202Mn.LJ(headers));
        jSONObject.put("data", body);
        jSONObject.put("pb_extras", C618202Mn.LJ(map));
        this.LIZ.LIZ("fetch", C1516580pSX.LIZIZ(jSONObject), new InterfaceC1510340pIT() { // from class: X.0pLc
            @Override // X.InterfaceC1510340pIT
            public final void onFail(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.LIZ.LIZIZ.LIZJ("fetch", callbackId, C607202Ih.LIZ(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
            }

            @Override // X.InterfaceC1510340pIT
            public final void LIZ(Map<String, ?> map2) {
                Intrinsics.checkNotNullParameter(map2, "map");
                if (map2.get("__jsb2__data__") != null) {
                    C1517560pU7 c1517560pU7 = this.LIZ.LIZIZ;
                    Object obj = map2.get("__jsb2__data__");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    c1517560pU7.LIZJ("fetch", callbackId, (JSONObject) obj);
                    return;
                }
                this.LIZ.LIZIZ.LIZJ("fetch", callbackId, new JSONObject(map2));
            }
        });
    }
}
