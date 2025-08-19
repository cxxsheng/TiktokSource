package X;

import Y.ACallableS122S0200000_27;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12g3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19858012g3 implements InterfaceC19859512gI, WeakHandler.IHandler, InterfaceC19858412g7, IWXAPIEventHandler {
    public final WeakReference<Context> a;
    public final InterfaceC19858112g4 b;
    public Activity c;
    public IWXAPI d;
    public final WeakHandler e;
    public int f;
    public JSONObject g;

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public final void onReq(BaseReq p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public final void onResp(BaseResp resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.getType() == 5) {
            C19858512g8.LIZ = null;
            LIZLLL(1, resp.errCode);
        }
    }

    @Override // X.InterfaceC19859512gI
    public final void LIZIZ(JSONObject params) {
        Pair<Integer, C19858212g5> pairLIZJ;
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = params;
        try {
            InterfaceC19858112g4 interfaceC19858112g4 = this.b;
            if (interfaceC19858112g4 != null && (pairLIZJ = interfaceC19858112g4.LIZJ(params)) != null) {
                Object first = pairLIZJ.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                this.f = ((Number) first).intValue();
                C19858212g5 c19858212g5 = (C19858212g5) pairLIZJ.second;
                Intrinsics.checkNotNull(c19858212g5);
                LIZJ(c19858212g5);
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay1.com.pay5", "pay", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LIZLLL(0, -1);
        }
    }

    public final void LIZJ(C19858212g5 c19858212g5) {
        Context context;
        Context applicationContext;
        WeakReference<Context> weakReference = this.a;
        IWXAPI iwxapiCreateWXAPI = null;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        if (context == null) {
            LIZLLL(1, -1);
            return;
        }
        int i = c19858212g5.LIZ;
        if (i == 0) {
            Context activity = this.a.get();
            if (!(activity instanceof Activity)) {
                activity = ViewUtils.getActivity(activity);
            }
            if (activity == null) {
                LIZLLL(1, -1);
                return;
            } else {
                this.c = (Activity) activity;
                C1008460cEz.LIZIZ().LIZ(this.e, new ACallableS122S0200000_27(c19858212g5, this, 15), 1);
                return;
            }
        }
        if (i == 1) {
            C19858312g6 c19858312g6 = C19858312g6.LIZIZ;
            if (c19858312g6 != null) {
                Intrinsics.checkNotNull(c19858312g6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pay.common.WalletSDKContext");
                Context context2 = this.a.get();
                if (context2 != null) {
                    applicationContext = context2.getApplicationContext();
                } else {
                    applicationContext = null;
                }
                if (!StringUtils.isEmpty(c19858312g6.LIZ)) {
                    iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(applicationContext, c19858312g6.LIZ, true);
                }
                this.d = iwxapiCreateWXAPI;
                if (iwxapiCreateWXAPI != null) {
                    C19858312g6 c19858312g62 = C19858312g6.LIZIZ;
                    if (c19858312g62 != null) {
                        Intrinsics.checkNotNull(c19858312g62, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pay.common.WalletSDKContext");
                        iwxapiCreateWXAPI.registerApp(c19858312g62.LIZ);
                    } else {
                        throw new IllegalStateException("WalletSDKContext not init");
                    }
                }
                C19858512g8.LIZ = this;
                IWXAPI iwxapi = this.d;
                if (iwxapi != null && iwxapi.getWXAppSupportAPI() >= 570425345) {
                    PayReq payReq = new PayReq();
                    payReq.appId = c19858212g5.LIZJ;
                    payReq.partnerId = c19858212g5.LIZLLL;
                    payReq.prepayId = c19858212g5.LJ;
                    payReq.packageValue = "Sign=WXPay";
                    payReq.nonceStr = c19858212g5.LJFF;
                    payReq.timeStamp = c19858212g5.LJI;
                    payReq.sign = c19858212g5.LJII;
                    iwxapi.sendReq(payReq);
                    return;
                }
                return;
            }
            throw new IllegalStateException("WalletSDKContext not init");
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1) {
            Object obj = msg.obj;
            if (obj instanceof Exception) {
                LIZLLL(1, -1);
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.util.Pair<*, *>");
            Object obj2 = ((Pair) obj).second;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            C02RP c02rp = new C02RP((String) obj2);
            String str = c02rp.LIZ;
            if (str == null) {
                return;
            }
            try {
                JSONObject jSONObject = this.g;
                if (jSONObject != null && jSONObject.optInt("version", 1) == 2) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("resultStatus", c02rp.LIZ);
                    jSONObject2.put("result", c02rp.LIZIZ);
                    jSONObject2.put("memo", c02rp.LIZJ);
                    InterfaceC19858112g4 interfaceC19858112g4 = this.b;
                    if (interfaceC19858112g4 == null) {
                        return;
                    }
                    interfaceC19858112g4.LIZ(jSONObject2);
                    return;
                }
                Integer numValueOf = Integer.valueOf(str);
                Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
                LIZLLL(1, numValueOf.intValue());
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay1.com.pay5", "hali1payres1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown message ");
        sb.append(msg.what);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(int i, int i2) {
        InterfaceC19858112g4 interfaceC19858112g4 = this.b;
        if (interfaceC19858112g4 != null) {
            interfaceC19858112g4.LIZIZ(i, this.f, i2);
        }
    }

    public C19858012g3(WeakReference<Context> weakReference, InterfaceC19858112g4 interfaceC19858112g4) {
        this.a = weakReference;
        this.b = interfaceC19858112g4;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "PayTransaction_<init>_mHandler");
        this.e = weakHandler;
    }

    @Override // X.InterfaceC19858412g7
    public final void LIZ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        IWXAPI iwxapi = this.d;
        if (iwxapi != null) {
            iwxapi.handleIntent(intent, this);
        }
    }
}
