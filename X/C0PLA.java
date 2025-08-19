package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.OpenAudienceGamePromoteDetailResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLA, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLA extends AbstractC667630Q0o<C0PLB, OpenAudienceGamePromoteDetailResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        FragmentManager supportFragmentManager;
        C0PLB params = (C0PLB) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("openAudienceGamePromoteDetail", json);
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FragmentActivity fragmentActivityLIZIZ = C0PLD.LIZIZ(context2);
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (!supportFragmentManager.isStateSaved())) {
            Bundle bundle = new Bundle();
            bundle.putString("game_id", params.LIZLLL());
            bundle.putString("room_id", params.LJ());
            bundle.putString("anchor_id", params.LIZ());
            bundle.putString("enter_from", params.LIZJ());
            bundle.putString("start_page", params.LJFF());
            bundle.putString("coupon_type", params.LIZIZ());
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.LLLLLZL(context2, bundle, Boolean.FALSE);
            }
        }
        OpenAudienceGamePromoteDetailResultModel openAudienceGamePromoteDetailResultModel = new OpenAudienceGamePromoteDetailResultModel();
        openAudienceGamePromoteDetailResultModel.LIZ(OpenAudienceGamePromoteDetailResultModel.Code.Success);
        finishWithResult(openAudienceGamePromoteDetailResultModel);
    }
}
