package X;

import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.responbean.CertificationQuery;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416050mqO extends BaseStatefulMethod<JSONObject, Object> implements ByteXGenericLifecycleObserver {
    public final InterfaceC1416960mrr a;
    public CertificationSubmit b;
    public final CompositeDisposable c;
    public String d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.c.clear();
        LJIIIIZZ();
    }

    public final synchronized void LJIIIIZZ() {
        InterfaceC1416960mrr interfaceC1416960mrr = this.a;
        if (interfaceC1416960mrr != null) {
            interfaceC1416960mrr.putString("is_verify_processed", "");
        }
    }

    public C1416050mqO(WeakReference<Context> weakReference) {
        Observable<C941030aUE<CertificationQuery>> observableQueryCertificationResult;
        FragmentActivity fragmentActivity;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        InterfaceC1416960mrr interfaceC1416960mrrLIZ = C1GJ7.LIZ("webcast_jsb_local_data");
        this.a = interfaceC1416960mrrLIZ;
        String string = interfaceC1416960mrrLIZ.getString("is_verify_processed");
        if (!TextUtils.isEmpty(string)) {
            this.b = (CertificationSubmit) GsonProtectorUtils.fromJson(C0E5W.LIZJ, string, CertificationSubmit.class);
            HashMap map = new HashMap();
            map.put("zhima_token", this.b.zhimaToken);
            map.put("transaction_id", this.b.transactionId);
            map.put("children_cert_token", this.b.childrenCertToken);
            map.put("youth_cert_scene", String.valueOf(this.b.youthCertScene));
            Map<String, String> map2 = this.b.apiRequestParams;
            if (map2 != null) {
                map.putAll(map2);
            }
            if ("recharge".equals(this.d)) {
                map.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
                observableQueryCertificationResult = ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).queryCertificationCommonResult(map);
            } else {
                map.put("skip_record_verify", String.valueOf(this.e));
                observableQueryCertificationResult = ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).queryCertificationResult(map);
            }
            Observable<C941030aUE<CertificationQuery>> observableObserveOn = observableQueryCertificationResult.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            if (weakReference.get() instanceof AppCompatActivity) {
                fragmentActivity = (FragmentActivity) weakReference.get();
            } else {
                fragmentActivity = null;
            }
            compositeDisposable.add(((InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJ(fragmentActivity))).LIZJ(new AConsumerS117S0100000_30(this, 519), new AConsumerS117S0100000_30(this, 520)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) {
        String str;
        boolean z;
        T t2;
        final JSONObject jSONObject2 = jSONObject;
        Activity activityLIZ = C1295704vQ.LIZ(callContext.getContext());
        if (activityLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke params: ");
            sb.append(jSONObject2);
            ALogger.d("ZhimaOpenMethod", StringBuilderCache.release(sb));
            InterfaceC1416960mrr interfaceC1416960mrr = this.a;
            if (interfaceC1416960mrr != null) {
                String string = interfaceC1416960mrr.getString("verify_status_result");
                this.a.putString("verify_status_result", "");
                if (!TextUtils.isEmpty(string)) {
                    C1430760nE7 c1430760nE7 = (C1430760nE7) GsonProtectorUtils.fromJson(GsonHelper.get(), string, new TypeToken<C941030aUE<CertificationQuery>>() { // from class: X.0mqZ
                    }.getType());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("response is null ->");
                    if (c1430760nE7 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    Logger.d("ZhimaOpenMethod", StringBuilderCache.release(sb2));
                    if (c1430760nE7 != null && (t2 = c1430760nE7.data) != 0 && ((CertificationQuery) t2).getPassed()) {
                        finishWithResult(c1430760nE7);
                        return;
                    }
                }
            }
            Bundle bundle = new Bundle();
            CertificationSubmit certificationSubmit = new CertificationSubmit();
            this.b = certificationSubmit;
            certificationSubmit.transactionId = jSONObject2.optString("transactionId", "");
            this.b.url = jSONObject2.optString("url", "");
            this.b.zhimaToken = jSONObject2.optString("zhimaToken", "");
            this.b.certType = jSONObject2.optInt("cert_type");
            this.b.childrenCertToken = jSONObject2.optString("children_cert_token", "");
            this.b.youthCertScene = jSONObject2.optInt("youth_cert_scene");
            this.b.ageLargerFourteen = jSONObject2.optInt("age_larger_14", 1);
            this.b.verifiedPageSource = jSONObject2.optString("verified_page_source", "");
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("api_request_params");
            if (jSONObjectOptJSONObject != null) {
                this.b.apiRequestParams = JsonUtil.jsonObjectToMap(jSONObjectOptJSONObject);
            }
            int iOptInt = jSONObject2.optInt("is_simplified", 0);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invoke isSimplified->");
            sb3.append(iOptInt);
            ALogger.e("ZhimaOpenMethod", StringBuilderCache.release(sb3));
            if (iOptInt == 1) {
                str = "simplified_realname";
            } else {
                str = "realname";
            }
            bundle.putString("verify_type", str);
            bundle.putString("verified_page_source", jSONObject2.optString("verified_page_source", ""));
            bundle.putString("age_larger_14", String.valueOf(jSONObject2.optInt("age_larger_14", 1)));
            bundle.putString("conversation_id", jSONObject2.optString("conversation_id", ""));
            if (!TextUtils.isEmpty(this.b.url) && !TextUtils.isEmpty(this.b.zhimaToken)) {
                int iOptInt2 = jSONObject2.optInt("zhima_type", 0);
                if (iOptInt2 != 0) {
                    HashMap map = new HashMap();
                    map.put("zhima_type", String.valueOf(iOptInt2));
                    C2359291HGy.LIZLLL().sendLog("livesdk_zhima_sdk_wrong", map, new Object[0]);
                }
                this.d = jSONObject2.optString("enter_from");
                boolean zOptBoolean = jSONObject2.optBoolean("skip_record_verify");
                this.e = zOptBoolean;
                IdentityVerifyUtil.LJIILL(activityLIZ, this.b, this.d, bundle, iOptInt2, null, false, new InterfaceC1408120mdb() { // from class: X.08Hh
                    @Override // X.InterfaceC1408120mdb
                    public final void onVerify(boolean z2, Map map2) throws JSONException {
                        C1416050mqO c1416050mqO = this.LIZ;
                        c1416050mqO.getClass();
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        try {
                            jSONObject4.put("is_verified", z2);
                            if (map2 != null) {
                                for (Map.Entry entry : map2.entrySet()) {
                                    jSONObject3.put((String) entry.getKey(), entry.getValue());
                                    jSONObject4.put((String) entry.getKey(), entry.getValue());
                                }
                            }
                            jSONObject3.put("data", jSONObject4);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.zh", "over", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (!z2) {
                            JSONObject jSONObject5 = new JSONObject();
                            try {
                                jSONObject5.put("code", 0);
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.li.j.met1.zh", "over", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            CallContext callContext2 = c1416050mqO.getCallContext();
                            if (callContext2 != null) {
                                callContext2.sendJsEvent("H5_zmCertStatus", jSONObject5);
                            }
                        }
                        c1416050mqO.finishWithResult(jSONObject3);
                    }
                }, new InterfaceC1407830md8() { // from class: X.0mqB
                    @Override // X.InterfaceC1407830md8
                    public final Observable onGetZhiMaSubmit(Map map2) {
                        C1416050mqO c1416050mqO = this.LIZ;
                        JSONObject jSONObject3 = jSONObject2;
                        if ("recharge".equals(c1416050mqO.d)) {
                            HashMap map3 = (HashMap) map2;
                            map3.put("real_name", jSONObject3.optString("real_name"));
                            map3.put("cert_id", jSONObject3.optString("cert_id"));
                            map3.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
                            map3.put("cert_type", String.valueOf(jSONObject3.optInt("cert_type")));
                            JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("api_request_params");
                            if (jSONObjectOptJSONObject2 != null) {
                                map3.putAll(JsonUtil.jsonObjectToMap(jSONObjectOptJSONObject2));
                            }
                            return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationCommonSubmit(map2);
                        }
                        HashMap map4 = (HashMap) map2;
                        map4.put("real_name", jSONObject3.optString("real_name"));
                        map4.put("cert_id", jSONObject3.optString("cert_id"));
                        map4.put("skip_record_verify", String.valueOf(c1416050mqO.e));
                        map4.put("cert_type", String.valueOf(jSONObject3.optInt("cert_type")));
                        JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("api_request_params");
                        if (jSONObjectOptJSONObject3 != null) {
                            map4.putAll(JsonUtil.jsonObjectToMap(jSONObjectOptJSONObject3));
                        }
                        return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationSubmit(map2);
                    }
                }, zOptBoolean, true);
                return;
            }
            finishWithFailure();
        }
    }
}
