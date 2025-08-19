package X;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.pay.BdpGamePayService;
import com.byted.mgl.merge.service.api.pay.GameClientPayListener;
import com.byted.mgl.merge.service.api.pay.model.WxGamePayParamEntity;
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

/* renamed from: X.12gN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19860012gN implements BdpGamePayService {
    @Override // com.byted.mgl.merge.service.api.pay.BdpGamePayService
    public final boolean isSupportAliPay() {
        return true;
    }

    @Override // com.byted.mgl.merge.service.api.pay.BdpGamePayService
    public final boolean isSupportWXPay() {
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.pay.BdpGamePayService
    public final void doWXPay(Activity activity, WxGamePayParamEntity wxGamePayParamEntity, final GameClientPayListener gameClientPayListener) {
        IWXAPI iwxapiCreateWXAPI;
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.register("wx_pay", new EventBusCallback() { // from class: X.12gQ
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.pay1.BdpGamePayServiceImpl$2", "oe", "org/json/JSONException", ProfileManager.VERSION);
                                AppBrandLogger.e("tma_BdpPayServiceImpl", "onWXMiniProgramResp", e);
                                strOptString = "";
                            }
                            if (true ^ TextUtils.isEmpty(strOptString)) {
                                if (strOptString.startsWith("requestPayment:ok")) {
                                    gameClientPayListener.onSuccess();
                                    return;
                                }
                                strTrim = strOptString.replace("requestPayment:fail", "").trim();
                            } else {
                                strTrim = null;
                            }
                            GameClientPayListener gameClientPayListener2 = gameClientPayListener;
                            if (strTrim != null) {
                                str = strTrim;
                            }
                            gameClientPayListener2.onFailed(str);
                            return;
                        }
                        gameClientPayListener.onFailed("");
                    }
                }
            });
        }
        String str = C1271920j5v.LIZIZ;
        if (!StringUtils.isEmpty(str) && (iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(activity, str, true)) != null) {
            iwxapiCreateWXAPI.registerApp(str);
            WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
            req.userName = wxGamePayParamEntity.getUserName();
            req.path = wxGamePayParamEntity.getPath();
            req.miniprogramType = wxGamePayParamEntity.getMiniProgramType();
            iwxapiCreateWXAPI.sendReq(req);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.12gR] */
    @Override // com.byted.mgl.merge.service.api.pay.BdpGamePayService
    public final void doAliPay(Activity activity, String str, final GameClientPayListener gameClientPayListener, String str2) {
        try {
            IPayService iPayServiceLIZ = C19859312gG.LIZ();
            WeakReference weakReference = new WeakReference(activity);
            final ?? r0 = new InterfaceC19859012gD() { // from class: X.12gR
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
                            gameClientPayListener.onFailed(String.valueOf(i3));
                            return;
                        }
                        if (i3 == 9000) {
                            gameClientPayListener.onSuccess();
                        } else if (i3 == 6001) {
                            gameClientPayListener.onCancel();
                        } else {
                            gameClientPayListener.onFailed(String.valueOf(i3));
                        }
                    }
                }
            };
            PayService_extension.newPayTransaction(iPayServiceLIZ, weakReference, new InterfaceC19858112g4(r0) { // from class: X.12gB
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.pay1.BdpGamePayServiceImpl", "doAliPay", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            gameClientPayListener.onFailed("permission denied");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.bd.se.pay1.BdpGamePayServiceImpl", "doAliPay", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newPayTransaction error:");
            sb.append(e2.getMessage());
            gameClientPayListener.onFailed(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
