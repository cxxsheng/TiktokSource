package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029970cng extends AbstractC1506330pC0 {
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
    public C1029970cng(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openTaobaoGood";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Context context;
        String string;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString4 = params.optString("goodPromotionID", "STRING_NOT_SET");
        if (strOptString4 == null) {
            strOptString4 = "STRING_NOT_SET";
        }
        String strOptString5 = params.optString("goodUrl", "STRING_NOT_SET");
        if (strOptString5 == null) {
            strOptString5 = "STRING_NOT_SET";
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("ec_show_aweme_return");
        if (TextUtils.equals(strOptString4, "STRING_NOT_SET") || TextUtils.equals(strOptString5, "STRING_NOT_SET") || (context = getContext()) == null) {
            return;
        }
        if (ToolUtils.isInstalledApp(context, "com.taobao.taobao")) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            String strOptString6 = null;
            if (jSONObjectOptJSONObject != null) {
                strOptString6 = jSONObjectOptJSONObject.optString("commodity_id");
                string = Integer.valueOf(jSONObjectOptJSONObject.optInt("commodity_type")).toString();
                strOptString = jSONObjectOptJSONObject.optString("group_id");
                strOptString2 = jSONObjectOptJSONObject.optString("author_id");
                strOptString3 = jSONObjectOptJSONObject.optString("previous_page");
            } else {
                string = null;
                strOptString = null;
                strOptString2 = null;
                strOptString3 = null;
            }
            iCommerceServiceLIZIZ.openTaobao(context, strOptString5, strOptString6, string, strOptString, strOptString2, strOptString3, null);
            return;
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse(strOptString5));
        AppBaseUtils.LIZJ(context, intent);
    }
}
