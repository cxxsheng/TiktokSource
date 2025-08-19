package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qKU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550030qKU extends AbstractC1558310qXq {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1558310qXq, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1550030qKU(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "subscribe_app_ad";
        this.b = IBridgeMethod.Access.PRIVATE;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        AdExtraParamsBundle adExtraParamsBundle;
        C1548490qI0 c1548490qI0;
        C1548480qHz c1548480qHz;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("is_landing_page_ad", 0) == 1) {
            IBulletContainer kitContainerApi = getKitContainerApi();
            String strLIZJ = null;
            if (kitContainerApi != null) {
                adExtraParamsBundle = (AdExtraParamsBundle) kitContainerApi.extraSchemaModelOfType(AdExtraParamsBundle.class);
            } else {
                adExtraParamsBundle = null;
            }
            if (adExtraParamsBundle == null) {
                IBulletContainer kitContainerApi2 = getKitContainerApi();
                if (kitContainerApi2 != null && (c1548480qHz = (C1548480qHz) kitContainerApi2.extraSchemaModelOfType(C1548480qHz.class)) != null) {
                    strLIZJ = c1548480qHz.LJFF();
                } else {
                    IBulletContainer kitContainerApi3 = getKitContainerApi();
                    if (kitContainerApi3 != null && (c1548490qI0 = (C1548490qI0) kitContainerApi3.extraSchemaModelOfType(C1548490qI0.class)) != null) {
                        strLIZJ = c1548490qI0.LIZJ();
                    }
                }
                C1550040qKV.LIZ("id", strLIZJ, jSONObjectOptJSONObject);
            } else {
                C1548530qI4.LIZ(getContextProviderFactory(), getKitContainerApi(), adExtraParamsBundle);
                C1550040qKV.LIZ("id", adExtraParamsBundle.LIZIZ(), jSONObjectOptJSONObject);
            }
        }
        IJsAppDownloadManager iJsAppDownloadManager = (IJsAppDownloadManager) getContextProviderFactory().provideInstance(IJsAppDownloadManager.class);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.subscribe(getContext(), params);
            iReturn.onSuccess(new JSONObject());
        } else {
            iReturn.onFailed(-1, "jsdownload manager missing");
        }
    }
}
