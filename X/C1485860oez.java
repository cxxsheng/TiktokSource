package X;

import Y.AConsumerS117S0100000_30;
import Y.AObjectS123S0000000_30;
import Y.AObjectS321S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485860oez implements IJavaMethod {
    public final WeakReference<Context> a;
    public final IESJsBridge b;

    public C1485860oez(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.a = weakReference;
        this.b = iESJsBridge;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        long jOptLong;
        long jOptLong2;
        long jOptLong3;
        long jOptLong4;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        int i;
        Context context;
        String path;
        if (jSONObject != null && jsMsg != null && jsMsg.params != null) {
            JSONObject jSONObject2 = jsMsg.params;
            String str = "";
            String strOptString5 = "H5";
            if (jSONObject2 != null) {
                if (TextUtils.equals("new_page", jSONObject2.optString("type", ""))) {
                    i = 2;
                } else {
                    i = 1;
                }
                strOptString3 = jSONObject2.optString("enter_from", "H5");
                strOptString4 = jSONObject2.optString("click_type", "H5");
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("args");
                if (jSONObjectOptJSONObject != null) {
                    strOptString5 = jSONObjectOptJSONObject.optString("charge_reason", "H5");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    jSONObjectOptJSONObject.optInt("charge_type");
                    jOptLong = jSONObjectOptJSONObject.optLong("previous_gift_id", 0L);
                    jOptLong2 = jSONObjectOptJSONObject.optLong("previous_gift_money", 0L);
                    jOptLong3 = jSONObjectOptJSONObject.optLong("previous_pay_money", 0L);
                    jOptLong4 = jSONObjectOptJSONObject.optLong("money_diff", 0L);
                    strOptString = jSONObjectOptJSONObject.optString("previous_gift_type", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    strOptString2 = jSONObjectOptJSONObject.optString("request_page", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                } else {
                    jOptLong = 0;
                    jOptLong2 = 0;
                    jOptLong3 = 0;
                    jOptLong4 = 0;
                    strOptString = "";
                    strOptString2 = "";
                }
            } else {
                jOptLong = 0;
                jOptLong2 = 0;
                jOptLong3 = 0;
                jOptLong4 = 0;
                strOptString = "";
                strOptString2 = "";
                strOptString3 = "H5";
                strOptString4 = "H5";
                i = 1;
            }
            Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1647920ssN.class);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLIZIZ.compose(new C945080aal());
            WeakReference<Context> weakReference = this.a;
            if (weakReference != null) {
                context = weakReference.get();
            } else {
                context = null;
            }
            ((InterfaceC918970Zue) observableCompose.as(C1634230sWI.LJ(C1295704vQ.LIZIZ(context)))).LIZJ(new AConsumerS117S0100000_30((Object) new AObjectS321S0100000_30(this, 9), 581), new AConsumerS117S0100000_30((Object) new AObjectS123S0000000_30(9), 582));
            C1645230so2 c1645230so2 = new C1645230so2(i, strOptString3, strOptString4, strOptString5, 0);
            if (jOptLong4 > 0) {
                c1645230so2.LJI = jOptLong4;
            }
            if (jOptLong > 0) {
                c1645230so2.LJII = jOptLong;
            }
            if (jOptLong2 > 0) {
                c1645230so2.LJIIIIZZ = jOptLong2;
            }
            if (jOptLong3 > 0) {
                c1645230so2.LJIIJ = jOptLong3;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                c1645230so2.LJIIJJI = strOptString;
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                c1645230so2.LJIILJJIL = strOptString2;
            }
            String str2 = jsMsg.iFrameUrl;
            if (str2 != null && (path = Uri.parse(str2).getPath()) != null) {
                str = path;
            }
            c1645230so2.LJIJ = str;
            c1645230so2.LJIIZILJ = "OpenLiveRechargeJavaMethod";
            RxBus.LIZJ().LIZ(c1645230so2);
            jSONObject.put("code", 1);
        }
    }
}
