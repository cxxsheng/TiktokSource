package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416690mrQ extends BaseStatefulMethod<JSONObject, JSONObject> {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.a.clear();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        Object obj;
        Object obj2;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getContext();
        if (context2 instanceof Activity) {
            Iterator<String> itKeys = params.keys();
            HashMap<String, String> map = new HashMap<>();
            C1416700mrR c1416700mrR = new C1416700mrR();
            c1416700mrR.LIZ = context2;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && (obj = params.get(next)) != null) {
                    if (!Intrinsics.areEqual(next, "h5_query_params")) {
                        map.put(next, obj.toString());
                    }
                    switch (next.hashCode()) {
                        case -873960692:
                            if (!next.equals("ticket")) {
                                break;
                            } else {
                                c1416700mrR.LIZJ = obj.toString();
                                break;
                            }
                        case 3357091:
                            if (!next.equals("mode")) {
                                break;
                            } else {
                                c1416700mrR.LIZLLL = obj.toString();
                                break;
                            }
                        case 109254796:
                            if (!next.equals(Scene.SCENE_SERVICE)) {
                                break;
                            } else {
                                c1416700mrR.LIZIZ = obj.toString();
                                break;
                            }
                        case 530136847:
                            if (!next.equals("h5_query_params") || !(obj instanceof JSONObject)) {
                                break;
                            } else {
                                JSONObject jSONObject2 = (JSONObject) obj;
                                Iterator<String> itKeys2 = jSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    if (next2 != null && (obj2 = jSONObject2.get(next2)) != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("h5-params-");
                                        sb.append(next2);
                                        map.put(StringBuilderCache.release(sb), obj2.toString());
                                    }
                                }
                                break;
                            }
                            break;
                    }
                }
            }
            if (!map.containsKey("use_new_api")) {
                map.put("use_new_api", "true");
            }
            C1416510mr8 c1416510mr8LIZ = C1416480mr5.LIZ(2);
            c1416700mrR.LJFF = map;
            c1416700mrR.LJ = new InterfaceC1416730mrU() { // from class: X.0mrS
                @Override // X.InterfaceC1416730mrU
                public final void LIZ(String str, int i, JSONObject extra, boolean z) throws JSONException {
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    if (z) {
                        C1416690mrQ c1416690mrQ = this.LIZ;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("err_code", 0);
                        jSONObject3.put("ext_data", extra);
                        c1416690mrQ.finishWithResult(jSONObject3);
                        return;
                    }
                    C1416690mrQ c1416690mrQ2 = this.LIZ;
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("err_code", i);
                    jSONObject4.put("msg", str);
                    jSONObject4.put("ext_data", extra);
                    c1416690mrQ2.finishWithResult(jSONObject4);
                }
            };
            c1416510mr8LIZ.LIZ(new C1416680mrP(c1416700mrR));
        }
    }
}
