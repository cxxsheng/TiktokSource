package X;

import Y.AFunctionS36S1300000_30;
import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.core.ILiveCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.network.impl.interceptor.RequestInterceptorConstants;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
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

/* renamed from: X.0nC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429530nC8 extends BaseStatefulMethod<JSONObject, JSONObject> {
    public Disposable a;
    public final WebView b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public C1429530nC8(WebView webView) {
        this.b = webView;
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
    public final void invoke(JSONObject jSONObject, final CallContext callContext) throws Throwable {
        JSONObject jSONObject2 = jSONObject;
        final String strOptString = jSONObject2.optString("url", "");
        final String lowerCase = jSONObject2.optString("method", FetchV3Method.METHOD_GET).toLowerCase();
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("headers");
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("params");
        JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("data");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        try {
            jSONObjectOptJSONObject2.put("live_request_from_jsb", 1);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.fet25", "appendJsbFlag", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("FetchMethod", e);
        }
        Single.just(lowerCase).subscribeOn(Schedulers.io()).map(new AFunctionS36S1300000_30(strOptString, jSONObjectOptJSONObject2, jSONObjectOptJSONObject, jSONObjectOptJSONObject3, 0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<JSONObject>() { // from class: X.0muo
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.d.a = disposable;
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                this.d.finishWithFailure(th);
                WebView webView = this.d.b;
                String str = strOptString;
                String str2 = lowerCase;
                IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
                if (iBaseBrowserService != null) {
                    iBaseBrowserService.webViewMonitorHelper().LIZ(webView, str, str2, -1, th.getMessage());
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(JSONObject jSONObject3) throws JSONException, Resources.NotFoundException {
                Activity activityLIZ;
                JSONObject jSONObject4 = jSONObject3;
                JSONObject jSONObject5 = new JSONObject();
                try {
                    int iOptInt = jSONObject4.optInt("status_code");
                    RequestError requestError = new RequestError();
                    ((ILiveCoreService) ServiceManager.getService(ILiveCoreService.class)).minorInterceptOld(null, iOptInt, "live_detail", requestError, null);
                    if (!TextUtils.isEmpty(requestError.alert) && (activityLIZ = C1295704vQ.LIZ(callContext.getContext())) != null) {
                        ExceptionUtils.displayAlert(activityLIZ, requestError.alert, C1621630sBy.LJJIII(R.string.__res_0x7f119459));
                    }
                    jSONObject5.put("raw", jSONObject4);
                    this.d.finishWithResult(jSONObject5);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.new.FetchMethod$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    this.d.finishWithFailure(e2);
                    WebView webView = this.d.b;
                    String str = strOptString;
                    String str2 = lowerCase;
                    IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
                    if (iBaseBrowserService != null) {
                        iBaseBrowserService.webViewMonitorHelper().LIZ(webView, str, str2, -1, e2.getMessage());
                    }
                }
            }
        });
    }
}
