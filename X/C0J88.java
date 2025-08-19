package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcEventListener;
import com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcManager;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.UCPay;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J88, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J88 {
    public C0J8N LIZ;
    public C0J8P LIZIZ;
    public final C0J8K LIZJ = new C0J8K();
    public int LIZLLL = 1;

    public final void LIZ(final BdpAppContext bdpAppContext, String params, final C0J8B listener, C0J8L c0j8l) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = c0j8l;
        JSONObject jSONObject = new JSONObject(params);
        this.LIZLLL = jSONObject.optInt("service");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("orderInfo");
        if (jSONObjectOptJSONObject != null) {
            if (this.LIZLLL != 5) {
                C0J8K c0j8k = this.LIZJ;
                if (jSONObjectOptJSONObject.optString("merchant_id") != null) {
                    c0j8k.getClass();
                    C0J8K c0j8k2 = this.LIZJ;
                    if (jSONObjectOptJSONObject.optString(Constants.APP_ID) != null) {
                        c0j8k2.getClass();
                        C0J8K c0j8k3 = this.LIZJ;
                        if (jSONObjectOptJSONObject.optString("sign_type") != null) {
                            c0j8k3.getClass();
                            C0J8K c0j8k4 = this.LIZJ;
                            if (jSONObjectOptJSONObject.optString("timestamp") != null) {
                                c0j8k4.getClass();
                                C0J8K c0j8k5 = this.LIZJ;
                                if (jSONObjectOptJSONObject.optString("version") != null) {
                                    c0j8k5.getClass();
                                    C0J8K c0j8k6 = this.LIZJ;
                                    if (jSONObjectOptJSONObject.optString("trade_type") != null) {
                                        c0j8k6.getClass();
                                        C0J8K c0j8k7 = this.LIZJ;
                                        if (jSONObjectOptJSONObject.optString("sign") != null) {
                                            c0j8k7.getClass();
                                            C0J8K c0j8k8 = this.LIZJ;
                                            if (jSONObjectOptJSONObject.optString("product_code") != null) {
                                                c0j8k8.getClass();
                                                C0J8K c0j8k9 = this.LIZJ;
                                                if (jSONObjectOptJSONObject.optString("payment_type") != null) {
                                                    c0j8k9.getClass();
                                                    C0J8K c0j8k10 = this.LIZJ;
                                                    String strOptString = jSONObjectOptJSONObject.optString("out_order_no");
                                                    if (strOptString != null) {
                                                        c0j8k10.LIZ = strOptString;
                                                        C0J8K c0j8k11 = this.LIZJ;
                                                        if (jSONObjectOptJSONObject.optString("uid") != null) {
                                                            c0j8k11.getClass();
                                                            C0J8K c0j8k12 = this.LIZJ;
                                                            jSONObjectOptJSONObject.optLong("total_amount");
                                                            c0j8k12.getClass();
                                                            C0J8K c0j8k13 = this.LIZJ;
                                                            if (jSONObjectOptJSONObject.optString("currency") != null) {
                                                                c0j8k13.getClass();
                                                                C0J8K c0j8k14 = this.LIZJ;
                                                                if (jSONObjectOptJSONObject.optString("subject") != null) {
                                                                    c0j8k14.getClass();
                                                                    C0J8K c0j8k15 = this.LIZJ;
                                                                    if (jSONObjectOptJSONObject.optString("body") != null) {
                                                                        c0j8k15.getClass();
                                                                        C0J8K c0j8k16 = this.LIZJ;
                                                                        String strOptString2 = jSONObjectOptJSONObject.optString("trade_time");
                                                                        if (strOptString2 != null) {
                                                                            c0j8k16.LIZIZ = strOptString2;
                                                                            C0J8K c0j8k17 = this.LIZJ;
                                                                            if (jSONObjectOptJSONObject.optString("valid_time") != null) {
                                                                                c0j8k17.getClass();
                                                                                C0J8K c0j8k18 = this.LIZJ;
                                                                                if (jSONObjectOptJSONObject.optString("notify_url") != null) {
                                                                                    c0j8k18.getClass();
                                                                                    this.LIZJ.LIZJ = jSONObjectOptJSONObject.optString("alipay_url");
                                                                                    if (this.LIZLLL != 4 || !TextUtils.isEmpty(this.LIZJ.LIZJ)) {
                                                                                        this.LIZJ.LIZLLL = jSONObjectOptJSONObject.optString("wx_url");
                                                                                        if (this.LIZLLL != 3 || !TextUtils.isEmpty(this.LIZJ.LIZLLL)) {
                                                                                            this.LIZJ.LJ = jSONObjectOptJSONObject.optString("wx_type");
                                                                                            if (TextUtils.isEmpty(this.LIZJ.LIZLLL) || this.LIZJ.LJ.equals("MWEB")) {
                                                                                                C0J8K c0j8k19 = this.LIZJ;
                                                                                                jSONObjectOptJSONObject.optString("risk_info");
                                                                                                c0j8k19.getClass();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (bdpAppContext == null) {
                listener.onFail(-1, "AppContext is null");
                return;
            }
            LinkedHashSet<String> linkedHashSet = UCPay.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ.LIZ);
            sb.append('|');
            sb.append(this.LIZJ.LIZIZ);
            linkedHashSet.add(StringBuilderCache.release(sb));
            JsRuntimeService jsRuntimeService = (JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class);
            if (jsRuntimeService == null) {
                listener.onFail(-6, "JsBridge service is null");
                return;
            }
            C485560IuF.LIZ.LIZ(new InterfaceC485580IuH() { // from class: X.0J84
                @Override // X.InterfaceC485580IuH
                public final boolean onBackPressed() {
                    return ((ModalWebViewControl) bdpAppContext.getService(ModalWebViewControl.class)).onBackPressed(100);
                }
            });
            final JscCoreService jscCoreService = (JscCoreService) bdpAppContext.getService(JscCoreService.class);
            InterfaceC486840IwJ interfaceC486840IwJ = new InterfaceC486840IwJ() { // from class: X.0IwH
                @Override // X.InterfaceC486840IwJ
                public final void LIZIZ(Activity activity, BdpAppContext appContext) {
                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    jscCoreService.sendAppEnterBackground();
                }

                @Override // X.InterfaceC486840IwJ
                public final void LIZ(Activity activity, BdpAppContext appContext) {
                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    jscCoreService.sendAppEnterForeground();
                    synchronized (C486830IwI.LIZ) {
                        C486830IwI.LIZIZ.remove(this);
                    }
                }
            };
            synchronized (C486830IwI.LIZ) {
                C486830IwI.LIZIZ.add(interfaceC486840IwJ);
            }
            UcManager.getInst().setUcEventListener(new UcEventListener() { // from class: X.0J89
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc.UcEventListener
                public final String handleEvent(String event, String str) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    int i = -6;
                    switch (event.hashCode()) {
                        case -1428214935:
                            if (event.equals("ucPaySuccess")) {
                                this.LIZ.getClass();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("pay success: ");
                                sb2.append(str);
                                BdpLogger.i("UCTTPayCtrl", StringBuilderCache.release(sb2));
                                this.LIZ.getClass();
                                LinkedHashSet<String> linkedHashSet2 = UCPay.LIZ;
                                LinkedHashSet<String> linkedHashSet3 = UCPay.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(this.LIZ.LIZJ.LIZ);
                                sb3.append('|');
                                sb3.append(this.LIZ.LIZJ.LIZIZ);
                                linkedHashSet3.remove(StringBuilderCache.release(sb3));
                                if (str != null && !TextUtils.isEmpty(str)) {
                                    int iOptInt = new JSONObject(str).optInt("code");
                                    C0J8N c0j8n = this.LIZ.LIZ;
                                    if (c0j8n == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mListener");
                                        c0j8n = null;
                                    }
                                    c0j8n.onSuccess(iOptInt);
                                    return null;
                                }
                                listener.onFail(-6, "");
                                return null;
                            }
                            return null;
                        case -691363368:
                            if (event.equals("ucGetOrderStatus")) {
                                this.LIZ.getClass();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("get order status: ");
                                sb4.append(str);
                                BdpLogger.i("UCTTPayCtrl", StringBuilderCache.release(sb4));
                                if (str == null || TextUtils.isEmpty(str)) {
                                    return GeckoXAdapter.DEFAULT_BUCKET_ID;
                                }
                                String outOrderNo = new JSONObject(str).optString("out_order_no");
                                if (TextUtils.isEmpty(outOrderNo)) {
                                    return GeckoXAdapter.DEFAULT_BUCKET_ID;
                                }
                                C0J88 c0j88 = this.LIZ;
                                Intrinsics.checkNotNullExpressionValue(outOrderNo, "outOrderNo");
                                C0J8P c0j8p = c0j88.LIZIZ;
                                Integer num = 9;
                                if (c0j8p != null) {
                                    Intrinsics.checkNotNull(c0j8p);
                                    C0J8L c0j8l2 = (C0J8L) c0j8p;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("getOrderStatus - outOrderNo: ");
                                    sb5.append(outOrderNo);
                                    sb5.append(", tradeTime: ");
                                    sb5.append(c0j8l2.LIZ);
                                    BdpLogger.d("PayModule", StringBuilderCache.release(sb5));
                                    c0j8l2.LIZIZ.callCSharpGetOrderStatus(outOrderNo, c0j8l2.LIZ);
                                }
                                if (num == null) {
                                    return null;
                                }
                                return num.toString();
                            }
                            return null;
                        case 123253395:
                            if (event.equals("ucPayComplete")) {
                                LinkedHashSet<String> linkedHashSet4 = UCPay.LIZ;
                                LinkedHashSet<String> linkedHashSet5 = UCPay.LIZ;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(this.LIZ.LIZJ.LIZ);
                                sb6.append('|');
                                sb6.append(this.LIZ.LIZJ.LIZIZ);
                                linkedHashSet5.remove(StringBuilderCache.release(sb6));
                                this.LIZ.getClass();
                                return null;
                            }
                            return null;
                        case 597562744:
                            if (event.equals("ucPayFail")) {
                                this.LIZ.getClass();
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("pay fail: ");
                                sb7.append(str);
                                BdpLogger.i("UCTTPayCtrl", StringBuilderCache.release(sb7));
                                this.LIZ.getClass();
                                LinkedHashSet<String> linkedHashSet6 = UCPay.LIZ;
                                LinkedHashSet<String> linkedHashSet7 = UCPay.LIZ;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append(this.LIZ.LIZJ.LIZ);
                                sb8.append('|');
                                sb8.append(this.LIZ.LIZJ.LIZIZ);
                                linkedHashSet7.remove(StringBuilderCache.release(sb8));
                                if (str != null && !TextUtils.isEmpty(str)) {
                                    JSONObject jSONObject2 = new JSONObject(str);
                                    String errMsg = jSONObject2.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
                                    int iOptInt2 = jSONObject2.optInt("errCode");
                                    if (iOptInt2 != 0) {
                                        i = iOptInt2;
                                    }
                                    C0J8N c0j8n2 = listener;
                                    Intrinsics.checkNotNullExpressionValue(errMsg, "errMsg");
                                    c0j8n2.onFail(i, errMsg);
                                    return null;
                                }
                                listener.onFail(-6, "");
                                return null;
                            }
                            return null;
                        default:
                            return null;
                    }
                }
            });
            ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
            jsRuntimeService.sendMsgToJsCore("ucPay", params);
            return;
        }
        listener.onFail(-7, "param parse error");
    }
}
