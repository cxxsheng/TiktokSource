package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416060mqP extends BaseStatefulMethod<C1416070mqQ, JSONObject> {
    public final CompositeDisposable a = new CompositeDisposable();
    public String b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.a.clear();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1416070mqQ c1416070mqQ, CallContext callContext) {
        String str;
        String str2;
        final C1416070mqQ c1416070mqQ2 = c1416070mqQ;
        Activity activityLIZ = C1295704vQ.LIZ(callContext.getContext());
        if (activityLIZ != null) {
            if (IdentityVerifyUtil.LJIIIIZZ()) {
                finishWithResult(C21000084l.LIZ(-1000, "aliyun service proxy is unavaliable"));
                return;
            }
            CertificationSubmit certificationSubmit = new CertificationSubmit();
            certificationSubmit.transactionId = c1416070mqQ2.LJFF;
            certificationSubmit.url = c1416070mqQ2.LJ;
            certificationSubmit.certToken = c1416070mqQ2.LIZLLL;
            certificationSubmit.certType = c1416070mqQ2.LJII;
            certificationSubmit.childrenCertToken = c1416070mqQ2.LJIIIZ;
            certificationSubmit.youthCertScene = c1416070mqQ2.LJIIJ;
            certificationSubmit.ageLargerFourteen = c1416070mqQ2.LJIIL;
            certificationSubmit.verifiedPageSource = c1416070mqQ2.LJIIJJI;
            certificationSubmit.apiRequestParams = c1416070mqQ2.LJIILJJIL;
            this.b = c1416070mqQ2.LIZJ;
            Bundle bundle = new Bundle();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doAliYunVerify isSimplified->");
            sb.append(c1416070mqQ2.LJIIIIZZ);
            ALogger.e("AliYunVerifyMethod", StringBuilderCache.release(sb));
            if (c1416070mqQ2.LJIIIIZZ == 1) {
                str = "simplified_realname";
            } else {
                str = "realname";
            }
            bundle.putString("verify_type", str);
            if (TextUtils.isEmpty(c1416070mqQ2.LJIIJJI)) {
                str2 = "";
            } else {
                str2 = c1416070mqQ2.LJIIJJI;
            }
            bundle.putString("verified_page_source", str2);
            bundle.putString("age_larger_14", String.valueOf(c1416070mqQ2.LJIIL));
            bundle.putString("conversation_id", c1416070mqQ2.LJIILIIL);
            IdentityVerifyUtil.LJIILL(activityLIZ, certificationSubmit, this.b, bundle, 3, null, false, new InterfaceC1408120mdb() { // from class: X.08Hg
                @Override // X.InterfaceC1408120mdb
                public final void onVerify(boolean z, Map map) throws JSONException {
                    C1416060mqP c1416060mqP = this.LIZ;
                    c1416060mqP.getClass();
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    if (map != null) {
                        try {
                            for (Map.Entry entry : map.entrySet()) {
                                jSONObject.put((String) entry.getKey(), entry.getValue());
                                jSONObject2.put((String) entry.getKey(), entry.getValue());
                            }
                            jSONObject2.put("is_verified", z);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.ali10", "over", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    jSONObject.put("data", jSONObject2);
                    c1416060mqP.finishWithResult(jSONObject);
                }
            }, new InterfaceC1407830md8() { // from class: X.0mqR
                @Override // X.InterfaceC1407830md8
                public final Observable onGetZhiMaSubmit(Map map) {
                    C1416060mqP c1416060mqP = this.LIZ;
                    C1416070mqQ c1416070mqQ3 = c1416070mqQ2;
                    if ("recharge".equals(c1416060mqP.b)) {
                        HashMap map2 = (HashMap) map;
                        map2.put("real_name", c1416070mqQ3.LIZIZ);
                        map2.put("cert_id", c1416070mqQ3.LIZ);
                        map2.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
                        map2.put("cert_type", String.valueOf(c1416070mqQ3.LJII));
                        Map<String, String> map3 = c1416070mqQ3.LJIILJJIL;
                        if (map3 != null) {
                            map2.putAll(map3);
                        }
                        return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationCommonSubmit(map);
                    }
                    HashMap map4 = (HashMap) map;
                    map4.put("real_name", c1416070mqQ3.LIZIZ);
                    map4.put("cert_id", c1416070mqQ3.LIZ);
                    map4.put("skip_record_verify", String.valueOf(c1416070mqQ3.LJI));
                    map4.put("cert_type", String.valueOf(c1416070mqQ3.LJII));
                    Map<String, String> map5 = c1416070mqQ3.LJIILJJIL;
                    if (map5 != null) {
                        map4.putAll(map5);
                    }
                    return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationSubmit(map);
                }
            }, c1416070mqQ2.LJI, true);
        }
    }
}
