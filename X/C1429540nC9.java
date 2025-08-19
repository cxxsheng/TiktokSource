package X;

import Y.AFunctionS36S1300000_30;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.network.impl.interceptor.RequestInterceptorConstants;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nC9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429540nC9 extends BaseStatefulMethod<JSONObject, JSONObject> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static List<NameValuePair> LJIIIZ(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                arrayList.add(new NameValuePair(next, jSONObject.optString(next, "")));
            }
        }
        return arrayList;
    }

    public static String LJIIIIZZ(String str, JSONObject jSONObject) {
        UrlBuilder urlBuilder = new UrlBuilder(str);
        Iterator it = ((ArrayList) RequestInterceptorConstants.LIZIZ(LJIIIZ(jSONObject))).iterator();
        while (it.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it.next();
            urlBuilder.addParam(nameValuePair.getName(), nameValuePair.getValue());
        }
        return urlBuilder.build();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) throws Throwable {
        JSONObject jSONObject2 = jSONObject;
        String strOptString = jSONObject2.optString("url", "");
        Single.just(jSONObject2.optString("method", FetchV3Method.METHOD_GET).toLowerCase()).subscribeOn(Schedulers.io()).map(new AFunctionS36S1300000_30(strOptString, jSONObject2.optJSONObject("headers"), jSONObject2.optJSONObject("params"), jSONObject2.optJSONObject("data"), 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<String>() { // from class: X.0mup
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                this.a.finishWithFailure(th);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.a.a = disposable;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String str) throws JSONException {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("raw", str);
                    this.a.finishWithResult(jSONObject3);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.FetchPbMethod$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    this.a.finishWithFailure(e);
                }
            }
        });
    }
}
