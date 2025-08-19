package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338140D7h extends ECBaseBridgeMethod {
    public final String a = "fetchFilteredEntranceInfo";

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
        List<String> listFetchFilteredEntranceInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        List<String> list = GsonUtil.toList(params.optString("entranceInfoKeys"), String[].class);
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        if (iEntranceInfoService != null) {
            Intrinsics.checkNotNull(list);
            listFetchFilteredEntranceInfo = iEntranceInfoService.fetchFilteredEntranceInfo(list);
        } else {
            listFetchFilteredEntranceInfo = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (listFetchFilteredEntranceInfo != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "code", 1);
            JSONObject jSONObject2 = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject2, "filteredEntranceInfoKeys", C337620D5h.LJIJJ(listFetchFilteredEntranceInfo));
            KtSafeMethodExtensionKt.safePut(jSONObject, "data", jSONObject2);
        } else {
            KtSafeMethodExtensionKt.safePut(jSONObject, "code", 0);
        }
        iReturn.onRawSuccess(jSONObject);
    }
}
