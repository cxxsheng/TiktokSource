package X;

import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Blf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301880Blf extends AbstractC301870Ble<JsonObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).closeShelfManagementPage();
        finishWithSuccess();
    }
}
