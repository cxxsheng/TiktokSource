package X;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService;
import com.bytedance.bdp.serviceapi.hostimpl.pay.ClientPayListener;
import com.bytedance.bdp.serviceapi.hostimpl.pay.model.WxMpPayParamEntity;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.PayService_extension;
import com.ss.android.ugc.aweme.pay.service.IPayService;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19859912gM implements BdpPayService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService
    public final boolean isSupportAliPay() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService
    public final boolean isSupportWXPay() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService
    public final void doWXPay(Activity activity, WxMpPayParamEntity wxMpPayParamEntity, final ClientPayListener clientPayListener) {
        IWXAPI iwxapiCreateWXAPI;
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.register("wx_pay", new EventBusCallback() { // from class: X.12gP
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback
                public void onEvent(MpCommonEvent mpCommonEvent) {
                    String strOptString;
                    String strTrim;
                    if (mpCommonEvent != null) {
                        String str = "";
                        if (mpCommonEvent.getMessage() != null) {
                            try {
                                strOptString = new JSONObject(mpCommonEvent.getMessage()).optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.pay1.BdpPayServiceImpl$2", "oe", "org/json/JSONException", ProfileManager.VERSION);
                                AppBrandLogger.e("tma_BdpPayServiceImpl", "onWXMiniProgramResp", e);
                                strOptString = "";
                            }
                            if (true ^ TextUtils.isEmpty(strOptString)) {
                                if (strOptString.startsWith("requestPayment:ok")) {
                                    clientPayListener.onSuccess();
                                    return;
                                }
                                strTrim = strOptString.replace("requestPayment:fail", "").trim();
                            } else {
                                strTrim = null;
                            }
                            ClientPayListener clientPayListener2 = clientPayListener;
                            if (strTrim != null) {
                                str = strTrim;
                            }
                            clientPayListener2.onFailed(str);
                            return;
                        }
                        clientPayListener.onFailed("");
                    }
                }
            });
        }
        String str = C1271920j5v.LIZIZ;
        if (!StringUtils.isEmpty(str) && (iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(activity, str, true)) != null) {
            iwxapiCreateWXAPI.registerApp(str);
            WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
            req.userName = wxMpPayParamEntity.getUserName();
            req.path = wxMpPayParamEntity.getPath();
            req.miniprogramType = wxMpPayParamEntity.getMiniProgramType();
            iwxapiCreateWXAPI.sendReq(req);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.12gO] */
    @Override // com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService
    public final void doAliPay(Activity activity, String str, final ClientPayListener clientPayListener, String str2) {
        try {
            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).notifyRouteOutCertId("1019459330", null);
            IPayService iPayServiceLIZ = C19859312gG.LIZ();
            WeakReference weakReference = new WeakReference(activity);
            final ?? r0 = new InterfaceC19859012gD() { // from class: X.12gO
                @Override // X.InterfaceC19859012gD
                public final void payResult(int i, int i2, int i3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPayResult code = ");
                    sb.append(i);
                    sb.append(" status = ");
                    sb.append(i3);
                    AppBrandLogger.d("tma_BdpPayServiceImpl", StringBuilderCache.release(sb));
                    if (i2 == 0) {
                        if (i3 == -1) {
                            clientPayListener.onFailed(String.valueOf(i3));
                        } else if (i3 == 9000) {
                            clientPayListener.onSuccess();
                        } else if (i3 == 6001) {
                            clientPayListener.onCancel();
                        } else {
                            clientPayListener.onFailed(String.valueOf(i3));
                        }
                    }
                    ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).removeNotifiedRouteOutCertId("1019459330");
                }
            };
            PayService_extension.newPayTransaction(iPayServiceLIZ, weakReference, new InterfaceC19858112g4(r0) { // from class: X.12gC
                public final InterfaceC19859012gD LIZ;

                @Override // X.InterfaceC19858112g4
                public final void LIZ(Object obj) {
                }

                {
                    Intrinsics.checkNotNullParameter(r0, "payCallback");
                    this.LIZ = r0;
                }

                @Override // X.InterfaceC19858112g4
                public final Pair<Integer, C19858212g5> LIZJ(JSONObject params) {
                    int i;
                    String strOptString;
                    Intrinsics.checkNotNullParameter(params, "params");
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sdk_info");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("trade_info");
                    if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject3 != null) {
                        C19858212g5 c19858212g5 = new C19858212g5();
                        String strOptString2 = jSONObjectOptJSONObject3.optString("way");
                        if (TextUtils.equals(strOptString2, "2")) {
                            if (jSONObjectOptJSONObject2.has("url")) {
                                strOptString = jSONObjectOptJSONObject2.optString("url");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            } else {
                                strOptString = jSONObjectOptJSONObject2.optString("order_info");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                String strOptString3 = jSONObjectOptJSONObject2.optString("sign");
                                String strOptString4 = jSONObjectOptJSONObject2.optString("sign_type");
                                if (!TextUtils.isEmpty(strOptString3)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strOptString);
                                    sb.append("&sign=\"");
                                    sb.append(strOptString3);
                                    sb.append('\"');
                                    strOptString = StringBuilderCache.release(sb);
                                }
                                if (!TextUtils.isEmpty(strOptString4)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strOptString);
                                    sb2.append("&sign_type=\"");
                                    sb2.append(strOptString4);
                                    sb2.append('\"');
                                    strOptString = StringBuilderCache.release(sb2);
                                }
                            }
                            c19858212g5.LIZIZ = strOptString;
                            i = 0;
                        } else if (TextUtils.equals(strOptString2, ProfileManager.VERSION)) {
                            c19858212g5.LIZJ = jSONObjectOptJSONObject2.optString("appid");
                            c19858212g5.LIZLLL = jSONObjectOptJSONObject2.optString("partnerid");
                            c19858212g5.LJFF = jSONObjectOptJSONObject2.optString("noncestr");
                            c19858212g5.LJ = jSONObjectOptJSONObject2.optString("prepayid");
                            c19858212g5.LJI = jSONObjectOptJSONObject2.optString("timestamp");
                            c19858212g5.LJII = jSONObjectOptJSONObject2.optString("sign");
                            i = 1;
                        }
                        c19858212g5.LIZ = i;
                        return new Pair<>(Integer.valueOf(i), c19858212g5);
                    }
                    return null;
                }

                @Override // X.InterfaceC19858112g4
                public final void LIZIZ(int i, int i2, int i3) {
                    this.LIZ.payResult(i, i2, i3);
                }
            }, new OfgAppIdToken(ClientKey.MicroApp, str2)).LIZIZ(new JSONObject(str));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.pay1.BdpPayServiceImpl", "doAliPay", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            clientPayListener.onFailed("permission denied");
            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).removeNotifiedRouteOutCertId("1019459330");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.pay1.BdpPayServiceImpl", "doAliPay", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newPayTransaction error:");
            sb.append(e2.getMessage());
            clientPayListener.onFailed(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).removeNotifiedRouteOutCertId("1019459330");
        }
    }
}
