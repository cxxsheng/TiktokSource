package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.bottom.CollectComponent;
import com.bytedance.android.shopping.anchorv4.bottom.CollectMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328980CoH extends CommonActionHandler<Map<String, ? extends Object>> {
    public final AnchorV4VM a;

    public C328980CoH(AnchorV4VM anchorV4VM) {
        this.a = anchorV4VM;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<Map<String, ? extends Object>> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        return CheckParamResult.Companion.normalResult(null);
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, Map<String, ? extends Object> map, final ActionUIContext actionUIContext) {
        boolean zIsCollected;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        AnchorV4VM anchorV4VM = this.a;
        if (anchorV4VM != null) {
            InterfaceC327940Cmb interfaceC327940Cmb = anchorV4VM.P1;
            if (interfaceC327940Cmb != null) {
                zIsCollected = interfaceC327940Cmb.isCollected();
            } else {
                zIsCollected = false;
            }
            CollectMeta collectMeta = new CollectMeta(0L, null, null, null, null, null, false, null, null, null, null, 0L, zIsCollected);
            collectMeta.fillCommonMeta(this.a.bl1());
            new CollectComponent(this.a, actionContext.getActivity(), null, null, null, collectMeta, new C332260CtZ(this.a.pl1().LIZ, this.a.pl1().LJFF, this.a.compositeDisposable(), null), new InterfaceC332420Ctp() { // from class: X.0CoI
                @Override // X.InterfaceC332420Ctp
                public final View getIconView() {
                    ActionUIContext actionUIContext2 = actionUIContext;
                    if (actionUIContext2 != null) {
                        return actionUIContext2.getView();
                    }
                    return null;
                }

                @Override // X.InterfaceC332420Ctp
                public final void onSuccess(boolean z) {
                    InterfaceC327940Cmb interfaceC327940Cmb2 = this.LIZ.a.P1;
                    if (interfaceC327940Cmb2 != null) {
                        interfaceC327940Cmb2.LJII(z);
                    }
                }
            }).LIZIZ();
        }
    }
}
