package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911310zjC {
    public final DialogInterfaceOnCancelListenerC1334350kic LIZ;

    public C1911310zjC(DialogInterfaceOnCancelListenerC1334350kic dialogInterfaceOnCancelListenerC1334350kic) {
        this.LIZ = dialogInterfaceOnCancelListenerC1334350kic;
    }

    public static void LIZ(C1911310zjC c1911310zjC, int i, CustomBottomBehavior behavior, DitoDataCenter dataCenter) {
        c1911310zjC.getClass();
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        behavior.LJIIZILJ(i, false);
        if (!behavior.K) {
            C1916670zrq.LIZ.e("DitoPageInPopupHelper", "behavior should set alwaysCollapsedState is true");
            return;
        }
        DialogInterfaceOnCancelListenerC1334350kic dialogInterfaceOnCancelListenerC1334350kic = c1911310zjC.LIZ;
        if (dialogInterfaceOnCancelListenerC1334350kic == null) {
            C1916670zrq.LIZ.e("DitoPageInPopupHelper", "interactFragment is null!");
        } else {
            dialogInterfaceOnCancelListenerC1334350kic.setViewHeight(i, new ALambdaS835S0100000_4(dataCenter, 76));
        }
    }
}
