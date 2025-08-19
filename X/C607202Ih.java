package X;

import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C607202Ih {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExtKt_<clinit>_mainThreadHandler");
        LIZ = transmitHandler;
    }

    public static final JSONObject LIZ(Pair<String, ? extends Object>... pairs) throws JSONException {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        JSONObject jSONObject = new JSONObject();
        for (Pair<String, ? extends Object> pair : pairs) {
            jSONObject.put(pair.getFirst(), pair.getSecond());
        }
        return jSONObject;
    }

    public static final JSONObject LIZIZ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLIZIZ = jSONObject.get(next);
            if (objLIZIZ instanceof JSONObject) {
                objLIZIZ = LIZIZ((JSONObject) objLIZIZ);
            } else if (objLIZIZ instanceof JSONArray) {
                "copy operation to JSONArray is not supported".toString();
                throw new IllegalStateException("copy operation to JSONArray is not supported");
            }
            jSONObject2.put(next, objLIZIZ);
        }
        return jSONObject2;
    }

    public static final void LIZLLL(Disposable disposable, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        compositeDisposable.add(disposable);
    }

    public static final void LIZJ(JSONObject jSONObject, JSONObject other) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Iterator<String> itKeys = other.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "other.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.has(next)) {
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(other, next);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "other.getJSONObject(key)");
                    LIZJ((JSONObject) obj, jSONObject2);
                } else if (obj instanceof JSONArray) {
                    "merging operation to JSONArray is not supported".toString();
                    throw new IllegalStateException("merging operation to JSONArray is not supported");
                }
            } else {
                jSONObject.put(next, other.get(next));
            }
        }
    }
}
