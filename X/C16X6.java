package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16X6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16X6 extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "addAnchor";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16X6(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        int iOptInt = params.optInt("type");
        String strOptString = params.optString("anchor_title");
        String strOptString2 = params.optString("anchor_icon");
        String strOptString3 = params.optString(MiPushMessage.KEY_CONTENT);
        String strOptString4 = params.optString("anchor_id");
        int iOptInt2 = params.optInt("source_type", 1);
        Map<String, String> mapLIZIZ = C0WC5.LIZIZ(params);
        Map<String, String> mapLIZJ = C0WC5.LIZJ(params);
        Map<String, String> mapLIZ = C0WC5.LIZ("life_publish_finish_params", params);
        Intrinsics.checkNotNull(strOptString2);
        if (strOptString2.length() > 0) {
            urlModel = new UrlModel();
            urlModel.setUrlList(new ArrayList());
            List<String> urlList = urlModel.getUrlList();
            if (urlList != null) {
                urlList.add(strOptString2);
            }
        } else {
            urlModel = null;
        }
        Intrinsics.checkNotNull(strOptString3);
        AnchorTransData anchorTransData = new AnchorTransData("user_click", iOptInt, strOptString3, strOptString, "", Integer.valueOf(iOptInt2), strOptString4, urlModel, mapLIZIZ);
        anchorTransData.setFinishEventParams(mapLIZ);
        if (iOptInt == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
            anchorTransData.setEventParams(C0WC5.LIZ("life_add_anchor_mob_params", params));
        }
        if (iOptInt == AnchorBusinessType.KESONG_SHOOT_POSITION_ANCHOR.getTYPE()) {
            anchorTransData.setEventParams(mapLIZJ);
        }
        EventBusWrapper.post(new C16YH(anchorTransData));
        EventBusWrapper.post(new C16X7());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        iReturn.onRawSuccess(jSONObject);
    }
}
