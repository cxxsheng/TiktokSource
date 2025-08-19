package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.commercialize.utils.CreateOrderApi;
import com.ss.android.ugc.aweme.commercialize.utils.OrderResponse;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12gK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19859712gK extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ() {
        /*
            r12 = this;
            android.content.Context r1 = r12.getActContext()
            r0 = 0
            if (r1 == 0) goto L74
            android.content.pm.PackageManager r8 = r1.getPackageManager()
        Lb:
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r3.<init>(r1)
            java.lang.String r1 = "alipays://"
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r3.setData(r1)
            r5 = 1
            if (r8 == 0) goto L68
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r2 = 64
            if (r0 != 0) goto L6f
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r1 = 0
            r9[r1] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r9[r5] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L6f
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r1, r0)
            r0 = -983812890(0xffffffffc55c34e6, float:-3523.3062)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L68:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            r0 = r0 ^ 1
            return r0
        L6f:
            java.util.List r0 = r8.queryIntentActivities(r3, r2)
            goto L68
        L74:
            r8 = r0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19859712gK.LJIIIZ():boolean");
    }

    public C19859712gK(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    public final void LJIIIIZZ(OrderResponse orderResponse) throws JSONException {
        String payInfo;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (orderResponse != null) {
                payInfo = orderResponse.getPayInfo();
            } else {
                payInfo = null;
            }
            jSONObject2.put("data", new JSONObject(payInfo));
            jSONObject.put("data", jSONObject2);
            C19859312gG.LIZ().LIZIZ(this.mContextRef, new C19858712gA(null)).LIZIZ(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.pre108", "gotpay", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
        String strOptString;
        if (jSONObject != null && (strOptString = jSONObject.optString("prepay_order_id", null)) != null) {
            final ListenableFuture listenableFutureLIZ = CreateOrderApi.LIZ(strOptString);
            listenableFutureLIZ.LIZLLL(MainThreadExecutor.INSTANCE, new Runnable() { // from class: X.12gL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, JSONException, InterruptedException {
                    Integer statusCode;
                    String statusMsg;
                    try {
                        OrderResponse orderResponse = listenableFutureLIZ.get();
                        String payInfo = null;
                        if (this.LJIIIZ()) {
                            C19859712gK c19859712gK = this;
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            c19859712gK.getClass();
                            JSONObject jSONObject2 = new JSONObject();
                            if (orderResponse == null) {
                                statusCode = null;
                            } else {
                                statusCode = orderResponse.getStatusCode();
                            }
                            jSONObject2.put("status_code", statusCode);
                            if (orderResponse == null) {
                                statusMsg = null;
                            } else {
                                statusMsg = orderResponse.getStatusMsg();
                            }
                            jSONObject2.put("status_msg", statusMsg);
                            if (iReturn2 != null) {
                                iReturn2.onSuccess(jSONObject2, 1, "");
                            }
                        }
                        if (orderResponse != null) {
                            payInfo = orderResponse.getPayInfo();
                        }
                        if (!TextUtils.isEmpty(payInfo)) {
                            this.LJIIIIZZ(orderResponse);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.PreparePayMethod$handle$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C19859712gK c19859712gK2 = this;
                        BaseCommonJavaMethod.IReturn iReturn3 = iReturn;
                        String message = e.getMessage();
                        c19859712gK2.getClass();
                        if (iReturn3 != null) {
                            iReturn3.onFailed(0, message);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        } else {
            if (iReturn == null) {
                return;
            }
            iReturn.onFailed(0, "prepay order id is null");
        }
    }
}
