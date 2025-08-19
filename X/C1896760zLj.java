package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896760zLj implements InterfaceC1510050pI0 {
    public InterfaceC1510050pI0 LIZ;
    public final HashMap<String, InterfaceC1510040pHz> LIZIZ = new HashMap<>();

    public C1896760zLj(InterfaceC1510050pI0 interfaceC1510050pI0) {
        this.LIZ = interfaceC1510050pI0;
    }

    @Override // X.InterfaceC1510050pI0
    public final boolean LIZ(IAction action, View targetView, InterfaceC1510010pHw curTemplateHolder) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(curTemplateHolder, "curTemplateHolder");
        InterfaceC1510050pI0 interfaceC1510050pI0 = this.LIZ;
        if (interfaceC1510050pI0 != null && interfaceC1510050pI0.LIZ(action, targetView, curTemplateHolder)) {
            return true;
        }
        InterfaceC1510040pHz interfaceC1510040pHz = this.LIZIZ.get(action.getType());
        if (interfaceC1510040pHz == null) {
            return false;
        }
        if (action instanceof SlcCommonAction) {
            SlcCommonAction slcCommonAction = (SlcCommonAction) action;
            slcCommonAction.getData();
            interfaceC1510040pHz.LIZ(slcCommonAction.getParams(), curTemplateHolder);
        }
        return true;
    }
}
