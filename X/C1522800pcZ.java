package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.entity.InvokeStatus;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.jsbridge.service.OpenForGoodJsbServiceImpl;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.ofgapi.NetApi;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522800pcZ implements InterfaceC1522840pcd {
    public final InterfaceC1522900pcj LIZ = null;
    public final TransmitHandler LIZIZ;

    @Override // X.InterfaceC1522840pcd
    public final void getMethodName() {
    }

    public C1522800pcZ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OpenConfigOpenPlatformMethod_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [X.0pbP] */
    @Override // X.InterfaceC1522840pcd
    public final void LIZ(final JSONObject params, final InterfaceC1522090pbQ bridge, C1522830pcc c1522830pcc) {
        JSONObject jSONObject;
        final String strLIZ;
        InvokeStatus invokeStatus;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strOptString = params.optString("config_json");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String url = bridge.getUrl();
        final ?? r9 = new InterfaceC1522100pbR() { // from class: X.0pbP
            @Override // X.InterfaceC1522100pbR
            public final void LIZ(ArrayList<String> result) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                C1522940pcn.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "success", "", params);
                TransmitHandler transmitHandler = this.LIZIZ;
                final InterfaceC1522090pbQ interfaceC1522090pbQ = bridge;
                transmitHandler.post(new Runnable() { // from class: X.0pbO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1522090pbQ.sendEvent("openConfigSuccess", new JSONObject());
                    }
                });
            }

            @Override // X.InterfaceC1522100pbR
            public final void LIZJ(final JSONObject jSONObject2) throws JSONException {
                C1522940pcn.LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "fail", String.valueOf(jSONObject2), params);
                TransmitHandler transmitHandler = this.LIZIZ;
                final InterfaceC1522090pbQ interfaceC1522090pbQ = bridge;
                transmitHandler.post(new Runnable() { // from class: X.0pbN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1522090pbQ interfaceC1522090pbQ2 = interfaceC1522090pbQ;
                        JSONObject jSONObject3 = jSONObject2;
                        if (jSONObject3 == null) {
                            jSONObject3 = new JSONObject();
                        }
                        interfaceC1522090pbQ2.sendEvent("openConfigError", jSONObject3);
                    }
                });
            }
        };
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            jSONObject = new JSONObject(strOptString);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.jsb1.thr4", "gopjsbli", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        if (OpenPlatformServiceImpl.LJJIII().LJIIJ()) {
            try {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "url");
                Intrinsics.checkNotNull(string);
                url = string;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ope5.j.jsb1.thr4", "gopjsbli", "org/json/JSONException", ProfileManager.VERSION);
                C703402i5.LIZIZ("JsbridgeAuthenticationManager", "openConfig get url error", null);
            }
            strLIZ = C0IVO.LIZ(url);
        } else {
            strLIZ = C0IVO.LIZ(url);
        }
        C0IVO.LIZIZ.put(strLIZ, jSONObject.optString("client_key"));
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0pcm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                try {
                    ArrayList<String> value = new ArrayList<>();
                    SsResponse<String> ssResponseExecute = ((NetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.API_URL_PREFIX_API).create(NetApi.class)).getOpenJsbList(strOptString).execute();
                    if (ssResponseExecute.isSuccessful()) {
                        JSONObject jSONObject2 = new JSONObject(ssResponseExecute.body());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request result: ");
                        sb.append(ssResponseExecute.body());
                        C703402i5.LIZJ("JsbridgeAuthenticationManager", StringBuilderCache.release(sb));
                        int iOptInt = jSONObject2.optInt("status_code", -1);
                        if (iOptInt != 0) {
                            InterfaceC1522100pbR interfaceC1522100pbR = r9;
                            String strOptString2 = jSONObject2.optString("status_msg");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("status_code", iOptInt);
                            jSONObject3.put("status_msg", strOptString2);
                            interfaceC1522100pbR.LIZJ(jSONObject3);
                        } else {
                            value = C0IVO.LIZIZ(jSONObject2);
                            r9.LIZ(value);
                        }
                        C0IVP c0ivp = C0IVO.LIZ;
                        String key = strLIZ;
                        c0ivp.getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(value, "value");
                        c0ivp.LIZ.put(key, value);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request fail, code: ");
                    sb2.append(ssResponseExecute.code());
                    sb2.append(", msg: ");
                    sb2.append(ssResponseExecute.errorBody());
                    C703402i5.LIZIZ("JsbridgeAuthenticationManager", StringBuilderCache.release(sb2), null);
                    InterfaceC1522100pbR interfaceC1522100pbR2 = r9;
                    int iCode = ssResponseExecute.code();
                    String string2 = ssResponseExecute.errorBody().toString();
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("status_code", iCode);
                    jSONObject4.put("status_msg", string2);
                    interfaceC1522100pbR2.LIZJ(jSONObject4);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ope5.j.jsb1.ThridPartyJsbAuthorizeManager$getOpenJsbList$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C703402i5.LIZIZ("JsbridgeAuthenticationManager", "getOpenJsbListFromNet fail", e3);
                    r9.LIZJ(null);
                }
            }
        });
        InterfaceC1522900pcj interfaceC1522900pcj = this.LIZ;
        if (interfaceC1522900pcj != null) {
            OpenForGoodJsbServiceImpl openForGoodJsbServiceImpl = (OpenForGoodJsbServiceImpl) interfaceC1522900pcj;
            if (c1522830pcc != null && (invokeStatus = c1522830pcc.LJFF) != null) {
                String url2 = bridge.getUrl();
                String strLIZ2 = openForGoodJsbServiceImpl.LIZIZ.LIZ(url2);
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                C1522940pcn.LIZIZ("openConfig", url2, strLIZ2, invokeStatus, openForGoodJsbServiceImpl.LIZIZ.LIZJ(url2));
            }
        }
    }
}
