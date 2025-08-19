package X;

import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0muu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418850muu extends AbstractC1761606oN<JsonObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).syncGiftPanel();
    }
}
