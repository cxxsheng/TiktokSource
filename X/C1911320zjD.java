package X;

import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911320zjD {
    public final DialogInterfaceOnCancelListenerC1334380kif LIZ;

    public C1911320zjD(DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif) {
        this.LIZ = dialogInterfaceOnCancelListenerC1334380kif;
    }

    public static void LIZ(C1911320zjD c1911320zjD, int i, CustomBottomBehavior behavior, DitoDataCenter dataCenter) {
        c1911320zjD.getClass();
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        behavior.LJIJ(i, false);
        if (!behavior.L) {
            C1916390zrO.LIZ.e("DitoPageInPopupHelper", "behavior should set alwaysCollapsedState is true");
            return;
        }
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif = c1911320zjD.LIZ;
        if (dialogInterfaceOnCancelListenerC1334380kif == null) {
            C1916390zrO.LIZ.e("DitoPageInPopupHelper", "interactFragment is null!");
        } else {
            dialogInterfaceOnCancelListenerC1334380kif.setViewHeight(i, new ALambdaS835S0100000_4(dataCenter, 90));
        }
    }
}
