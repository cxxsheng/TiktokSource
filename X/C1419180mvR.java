package X;

import com.bytedance.android.live.browser.jsbridge.base.RevenueRequestStickerEffectStatusResultModel;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419180mvR extends AbstractC1414910moY<JsonObject, RevenueRequestStickerEffectStatusResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1485320oe7.class);
        } else {
            objLJFF = null;
        }
        C1485320oe7 c1485320oe7 = (C1485320oe7) objLJFF;
        if (c1485320oe7 != null) {
            C1485320oe7.LIZ(c1485320oe7, new ALambdaS935S0100000_51(this, 33), new ALambdaS882S0100000_51(this, 72), null, 4);
        }
    }
}
