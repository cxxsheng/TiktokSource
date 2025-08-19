package X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338250D7s extends ECBaseBridgeMethod {
    public final String a = "goodsDetailSchemaMerge";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String pDPSchema;
        IECAnchorV3Service anchorV3Service;
        IEShoppingService iEShoppingService;
        IECAnchorV3Service anchorV3Service2;
        BcmParams bcmParams;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString4 = params.optString("schema");
        boolean zOptBoolean = params.optBoolean("avoidOpen", false);
        JSONObject jSONObjectOptJSONObject3 = params.optJSONObject("mergeParams");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("entranceInfo");
        } else {
            jSONObjectOptJSONObject = null;
        }
        String strOptString5 = params.optString("btm");
        JSONObject jSONObjectOptJSONObject4 = params.optJSONObject("bcmParams");
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("eventAddition");
            strOptString = jSONObjectOptJSONObject3.optString("liveWindowRoomId");
            strOptString2 = jSONObjectOptJSONObject3.optString("activityWillFinish");
        } else {
            jSONObjectOptJSONObject2 = null;
            strOptString = null;
            strOptString2 = null;
        }
        boolean zLJIIJJI = C337620D5h.LJIIJJI(strOptString2, false);
        if (jSONObjectOptJSONObject3 != null) {
            strOptString3 = jSONObjectOptJSONObject3.optString("followStatus");
        } else {
            strOptString3 = null;
        }
        Intrinsics.checkNotNull(strOptString4);
        if (strOptString5 != null) {
            if (jSONObjectOptJSONObject4 == null) {
                bcmParams = null;
            } else {
                bcmParams = new BcmParams();
                Iterator<String> itKeys = jSONObjectOptJSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    bcmParams.put(next, jSONObjectOptJSONObject4.optString(next));
                }
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(getECBaseBridgeExtraParams().getHybridView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strOptString5, pageFinderVia, bcmParams);
            if (strCreateJumpSourceBtmToken != null) {
                Uri.Builder builderBuildUpon = Uri.parse(strOptString4).buildUpon();
                builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                strOptString4 = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(strOptString4, "toString(...)");
            }
        }
        Context context = getContext();
        if (context != null) {
            if (!zOptBoolean && (iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class)) != null && (anchorV3Service2 = iEShoppingService.getAnchorV3Service()) != null) {
                anchorV3Service2.startPDP(context, strOptString4, new PdpCustomizableParams(zLJIIJJI, null, null, false, strOptString, strOptString3, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, null, null, null, null, null, null, null, null, null, null, null));
            }
            IEShoppingService iEShoppingService2 = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
            if (iEShoppingService2 != null && (anchorV3Service = iEShoppingService2.getAnchorV3Service()) != null) {
                pDPSchema = anchorV3Service.getPDPSchema(context, strOptString4, new PdpCustomizableParams(zLJIIJJI, null, null, false, strOptString, strOptString3, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, null, null, null, null, null, null, null, null, null, null, null));
            } else {
                pDPSchema = null;
            }
        } else {
            pDPSchema = "";
        }
        JSONObject jSONObject = new JSONObject();
        if (AnchorV3ParamKt.isNotNullOrEmpty(pDPSchema)) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "code", 1);
            JSONObject jSONObject2 = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject2, "schema", pDPSchema);
            KtSafeMethodExtensionKt.safePut(jSONObject, "data", jSONObject2);
        } else {
            KtSafeMethodExtensionKt.safePut(jSONObject, "code", 0);
        }
        iReturn.onRawSuccess(jSONObject);
    }
}
