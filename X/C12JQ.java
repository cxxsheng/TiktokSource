package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12JQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12JQ implements C07VH, C12JM {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C12JM
    public final void qz(Context context, Drawable drawable, Drawable drawable2, HashMap map, final C12JN c12jn, final C19585811dF c19585811dF) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostOCRApiProxy.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IHostOCRApiProxy) iServiceLJIIJ).startFaceLiveness(context, drawable, drawable2, map, new IHostOCRApiProxy.ICertDialogDependProxy() { // from class: X.12JR
            @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy.ICertDialogDependProxy
            public final IHostOCRApiProxy.ICertLoadingDialogProxy showloading(final Context context2, final String str) {
                final C12JO c12jo = c12jn;
                return new IHostOCRApiProxy.ICertLoadingDialogProxy(context2, str) { // from class: X.12JS
                    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy.ICertLoadingDialogProxy
                    public final void dismiss() {
                        C12JO c12jo2 = this.LIZ;
                        if (c12jo2 != null) {
                            ((C12JN) c12jo2).LIZ.dismissLoading();
                        }
                    }

                    @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy.ICertLoadingDialogProxy
                    public final void show() {
                        C12JO c12jo2 = this.LIZ;
                        if (c12jo2 != null) {
                            ((C12JN) c12jo2).LIZ.showLoading();
                        }
                    }
                };
            }
        }, new InterfaceC1416040mqN() { // from class: X.11dE
            @Override // X.InterfaceC1416040mqN
            public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) throws JSONException {
                C12JP c12jp = c19585811dF;
                if (c12jp != null) {
                    TTCJPayDoFaceLive.TTCJPayFaceLiveCallback tTCJPayFaceLiveCallback = ((C19585811dF) c12jp).LIZ;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("success", z);
                        jSONObject2.put("errorCode", i);
                        jSONObject2.put("serverCode", i2);
                        jSONObject2.put("errorMsg", str);
                        jSONObject2.put("ticket", str2);
                        jSONObject2.put("jsonData", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.wal.cai.cjf1", "gressu", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    tTCJPayFaceLiveCallback.onResult(jSONObject2);
                }
            }
        });
    }
}
