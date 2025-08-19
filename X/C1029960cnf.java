package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029960cnf extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1029960cnf(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "purchasePlatformGoods";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String string;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Activity activity = ViewUtils.getActivity(getContext());
        if (activity == null) {
            return;
        }
        long jOptLong = params.optLong("promotion_source", -1L);
        JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("ec_show_aweme_return");
        String strOptString8 = null;
        if (jSONObjectOptJSONObject2 != null) {
            strOptString = jSONObjectOptJSONObject2.optString("commodity_id");
        } else {
            strOptString = null;
        }
        JSONObject jSONObjectOptJSONObject3 = params.optJSONObject("buy_button");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("links");
        } else {
            jSONObjectOptJSONObject = null;
        }
        String str = "";
        if (jSONObjectOptJSONObject3 == null || (strOptString2 = jSONObjectOptJSONObject3.optString("h5_url", "")) == null) {
            strOptString2 = "";
        }
        if (TextUtils.isEmpty(strOptString2) && (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("h5_url", "")) == null)) {
            strOptString2 = "";
        }
        if (jSONObjectOptJSONObject3 == null || (strOptString3 = jSONObjectOptJSONObject3.optString("small_app_url", "")) == null) {
            strOptString3 = "";
        }
        if (TextUtils.isEmpty(strOptString3) && (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("small_app_url", "")) == null)) {
            strOptString3 = "";
        }
        if (jSONObjectOptJSONObject3 == null || (strOptString4 = jSONObjectOptJSONObject3.optString("open_app_url", "")) == null) {
            strOptString4 = "";
        }
        if (TextUtils.isEmpty(strOptString4)) {
            if (jSONObjectOptJSONObject != null && (strOptString7 = jSONObjectOptJSONObject.optString("open_app_url", "")) != null) {
                str = strOptString7;
            }
            strOptString4 = str;
        }
        if (jSONObjectOptJSONObject2 != null) {
            string = Integer.valueOf(jSONObjectOptJSONObject2.optInt("commodity_type")).toString();
            strOptString5 = jSONObjectOptJSONObject2.optString("group_id");
            strOptString6 = jSONObjectOptJSONObject2.optString("author_id");
            strOptString8 = jSONObjectOptJSONObject2.optString("previous_page");
        } else {
            string = null;
            strOptString5 = null;
            strOptString6 = null;
        }
        C1042560d7z c1042560d7z = new C1042560d7z(string, strOptString5, strOptString6, strOptString8);
        C1028670cla c1028670cla = new C1028670cla();
        c1028670cla.LIZJ = strOptString;
        c1028670cla.LIZLLL = String.valueOf(jOptLong);
        c1028670cla.LJ = "full_screen_card";
        C1027220cjF.LIZIZ().openThirdPlatform(activity, new C1042500d7t(jOptLong, strOptString, strOptString2, strOptString3, strOptString4, c1042560d7z, c1028670cla));
    }
}
