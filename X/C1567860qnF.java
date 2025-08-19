package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAdCardService;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0qnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567860qnF extends AbstractC1569050qpA {
    public final String LIZIZ = "cardStatus";

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Fragment fragmentLIZLLL;
        C1568730qoe c1568730qoe;
        String slotName;
        Fragment fragmentLIZLLL2;
        C1673830tYA<C1573140qvl> c1673830tYA;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        boolean z = false;
        int iHashCode = 0;
        if (Intrinsics.areEqual(component.LJIIIZ().getComponentId(), "card_3")) {
            IAdCardService iAdCardServiceLIZ = AdCardServiceImpl.LIZ();
            if (iAdCardServiceLIZ != null) {
                JsMsg jsMsg = new JsMsg();
                jsMsg.params = params;
                IComponentView iComponentViewLJIIJ = component.LJIIJ();
                if (iComponentViewLJIIJ != null) {
                    iHashCode = iComponentViewLJIIJ.hashCode();
                }
                iAdCardServiceLIZ.callCardStatus(jsMsg, params, iHashCode, LIZLLL());
            }
            iReturn.onSuccess(new JSONObject());
            return;
        }
        Set<String> set = C1567820qnB.g;
        String str = null;
        if (C1567730qn2.LIZIZ(component.LJIIIZ().getComponentId())) {
            C1567810qnA c1567810qnA = this.LIZ;
            if (c1567810qnA != null) {
                fragmentLIZLLL2 = c1567810qnA.LIZLLL();
            } else {
                fragmentLIZLLL2 = null;
            }
            C1567820qnB c1567820qnBLIZ = C1567730qn2.LIZ(fragmentLIZLLL2);
            if (c1567820qnBLIZ != null && (c1673830tYA = c1567820qnBLIZ.f) != null) {
                c1673830tYA.setValue(new C1573140qvl(params, null));
            }
            iReturn.onSuccess("success");
            return;
        }
        C1567810qnA c1567810qnA2 = this.LIZ;
        if (c1567810qnA2 != null) {
            fragmentLIZLLL = c1567810qnA2.LIZLLL();
        } else {
            fragmentLIZLLL = null;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true);
        if (viewModelProviderLIZ != null) {
            c1568730qoe = (C1568730qoe) viewModelProviderLIZ.get(C1568730qoe.class);
        } else {
            c1568730qoe = null;
        }
        int iOptInt = params.optInt("status", 0);
        String strOptString = params.optString("fail_reason", "");
        LokiLayoutParams layout = component.LJIIIZ().getLayout();
        if (layout != null) {
            slotName = layout.getSlotName();
        } else {
            slotName = null;
        }
        AbstractC917010ZrU abstractC917010ZrULIZ = C917000ZrT.LIZ(slotName);
        if (c1568730qoe == null) {
            iReturn.onFailed(-1, "vm is null");
            return;
        }
        if (abstractC917010ZrULIZ == null) {
            iReturn.onFailed(-1, "slot does not exist");
            return;
        }
        C1673830tYA<C1574490qxw> c1673830tYA2 = c1568730qoe.a;
        if (iOptInt == 1) {
            z = true;
        }
        String componentId = component.LJIIIZ().getComponentId();
        if (!StringsKt__StringsKt.isBlank(strOptString)) {
            str = strOptString;
        }
        c1673830tYA2.setValue(new C1574490qxw(z, componentId, abstractC917010ZrULIZ, str));
        iReturn.onSuccess(new JSONObject());
    }
}
