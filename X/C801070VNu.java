package X;

import X.C0VMD;
import X.C0X1W;
import X.C1256104p2;
import X.C801000VNn;
import X.C801070VNu;
import Y.AActionS411S0200000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0VNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801070VNu {
    public final Context LIZ;
    public final InterfaceC801100VNx LIZIZ;
    public AccountStatusViewDialog LIZJ;

    public C801070VNu(Context context, C0VO0 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = callback;
    }

    public final void LIZ(int i, String str) {
        AccountStatusViewDialog accountStatusViewDialog = this.LIZJ;
        if (accountStatusViewDialog != null) {
            C0X1W.LIZ(accountStatusViewDialog);
        }
        C02TN.LIZ(i, str, false);
        this.LIZIZ.LIZ(new C0VO1(null, null, Integer.valueOf(i), str, null));
    }

    public final void LIZIZ(final String str, final String str2) {
        String str3;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "video_auth");
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        pairArr[1] = TuplesKt.to("ticket", str3);
        pairArr[2] = TuplesKt.to("mode", ProfileManager.VERSION);
        pairArr[3] = TuplesKt.to("cert_app_id", String.valueOf(AppContextManager.INSTANCE.getAppId()));
        pairArr[4] = TuplesKt.to("use_new_api", "true");
        HashMap<String, String> userInfo = MapsKt__MapsKt.hashMapOf(pairArr);
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        if (this.LIZ instanceof Activity) {
            CertServiceImpl.LJII().LJFF((Activity) this.LIZ, userInfo, new IAwemeCert.H5CallbackProxy() { // from class: com.ss.android.ugc.aweme.account.business.twostep.FaceVideoCertAuthenticator$startCert$1
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
                public final void onH5Close(JSONObject data) {
                    JSONObject jSONObjectOptJSONObject;
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(data, "data");
                    int iOptInt = data.optInt("error_code", -1);
                    JSONObject jSONObjectOptJSONObject2 = data.optJSONObject("ext_data");
                    if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("state")) != null && (numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("living_detect_state"))) != null && numValueOf.intValue() == 1) {
                        C0VMD c0vmd = new C0VMD(0);
                        String str4 = str2;
                        String str5 = str;
                        if (str4 == null) {
                            str4 = "";
                        }
                        c0vmd.LIZ = str4;
                        if (str5 == null) {
                            str5 = "";
                        }
                        c0vmd.LIZIZ = str5;
                        c0vmd.LIZJ = "video_auth";
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        C801070VNu c801070VNu = this.LIZ;
                        AccountStatusViewDialog accountStatusViewDialog = new AccountStatusViewDialog((Activity) this.LIZ.LIZ, new C1256104p2(this.LIZ.LIZ), R.style.__res_0x7f120620);
                        C0X1W.LIZJ(accountStatusViewDialog);
                        c801070VNu.LIZJ = accountStatusViewDialog;
                        Intrinsics.checkNotNull(C801000VNn.LIZIZ(null, c0vmd).LJIILIIL(new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(this.LIZ, str, booleanRef, 3), 96), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this.LIZ, 318), 96), new AActionS411S0200000_19(booleanRef, this.LIZ, 5)));
                        return;
                    }
                    String strOptString = data.optString("error_msg");
                    C801070VNu c801070VNu2 = this.LIZ;
                    if (strOptString == null) {
                        strOptString = "取消";
                    }
                    c801070VNu2.LIZ(iOptInt, strOptString);
                }
            }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.0VNv
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
                public void onWebEvent(String str4, JSONObject jSONObject) {
                    if (TextUtils.equals(str4, "openPage") && jSONObject != null) {
                        SmartRouter.buildRoute(this.LIZ.LIZ, jSONObject.optString("url")).open();
                    }
                }
            });
        }
    }
}
