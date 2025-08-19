package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411800mjX extends AbstractC1410790mhu<C1477120oQt, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IOpenPlatformAnchorService iOpenPlatformAnchorService = (IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class);
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        iOpenPlatformAnchorService.openExplainCardSettingDialog(JsonUtilsKt.toJsonObject(json));
        finishWithSuccess();
    }
}
