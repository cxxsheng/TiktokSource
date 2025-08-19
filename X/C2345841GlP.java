package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345841GlP extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("JumpDetail");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        View view;
        C0OTA c0ota;
        ExplainCardViewModel explainCardViewModelLIZJ;
        JSONObject jSONObject2 = jSONObject;
        if (context != null && jSONObject2 != null) {
            String strOptString = jSONObject2.optString("room_id");
            String strOptString2 = jSONObject2.optString("room_unique_key");
            if (strOptString == null || strOptString.length() == 0) {
                this.LIZ.LIZ("room_id is null!");
            }
            String strOptString3 = jSONObject2.optString("btm_id");
            String strOptString4 = jSONObject2.optString("btm_page_id");
            Intrinsics.checkNotNull(strOptString3);
            if (strOptString3.length() == 0) {
                logE("btm_id is empty");
                if (interfaceC2346711Gmo != null) {
                    interfaceC2346711Gmo.onFail(0, "btm_id is empty");
                    return;
                }
                return;
            }
            IBottomRightCardManager iBottomRightCardManagerLJJIJLIJ = ControllerCenter.LJFF(strOptString, strOptString2).LJJIJLIJ();
            if (iBottomRightCardManagerLJJIJLIJ == null) {
                if (interfaceC2346711Gmo != null) {
                    interfaceC2346711Gmo.onFail(0, "cannot find the controller of card");
                }
                logE("cannot find the controller of card");
                return;
            }
            BtmItemBuilder btmItemBuilder = null;
            if (!(obj instanceof View) || (view = (View) obj) == null) {
                view = iBottomRightCardManagerLJJIJLIJ.getView();
            }
            if (strOptString3.length() > 0) {
                btmItemBuilder = new BtmItemBuilder(strOptString3, Boolean.TRUE);
                btmItemBuilder.withView(view);
            }
            if ((iBottomRightCardManagerLJJIJLIJ instanceof C0OTA) && (c0ota = (C0OTA) iBottomRightCardManagerLJJIJLIJ) != null && (explainCardViewModelLIZJ = c0ota.LIZJ()) != null) {
                ExplainCardViewModel.cl1(explainCardViewModelLIZJ, explainCardViewModelLIZJ, context, "blank", strOptString3, btmItemBuilder, strOptString4, view, interfaceC623520OQx, null, 520);
                if (interfaceC2346711Gmo == null) {
                    return;
                }
                interfaceC2346711Gmo.onSuccess();
                return;
            }
            logE("cannot find viewModel of explain card");
            if (interfaceC2346711Gmo == null) {
                return;
            }
            interfaceC2346711Gmo.onFail(0, "cannot find viewModel of explain card");
            return;
        }
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onFail(0, "context or params is null");
        }
        logE("context or params is null");
    }
}
