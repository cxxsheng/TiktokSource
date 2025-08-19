package com.bytedance.android.livesdk.chatroom.vs.gesture;

import X.AnonymousClass0701;
import X.C18483075q;
import X.InterfaceC1162204Zt;
import X.InterfaceC1832006zj;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSGestureViewManagerHelper {
    public static IGestureViewManager LIZ;
    public static C18483075q LIZIZ;
    public static Function0<Integer> LIZJ;

    static {
        AFLambdaS299S0000000_3.get$arr$(229);
        AFLambdaS299S0000000_3.get$arr$(231);
    }

    public static void LIZIZ() {
        LIZIZ = null;
        LIZ = null;
        AFLambdaS299S0000000_3.get$arr$(227);
        AFLambdaS299S0000000_3.get$arr$(228);
    }

    public static void LIZJ(Function0 function0) {
        if (function0 == null) {
            AFLambdaS299S0000000_3.get$arr$(230);
        } else {
            LIZJ = function0;
        }
    }

    public static IGestureViewManager LIZ(DataCenter dataCenter, Context context, View targetView, ViewGroup viewGroup, InterfaceC1162204Zt interfaceC1162204Zt) {
        IGestureViewManager iGestureViewManagerLJFF;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (LIZ == null) {
            LIZIZ = new C18483075q(dataCenter, targetView, interfaceC1162204Zt);
            if (AnonymousClass0701.LIZLLL().isSaas()) {
                iGestureViewManagerLJFF = new VSGestureViewManagerHelper$createSaasGestureManager$1(context, viewGroup, targetView);
            } else {
                InterfaceC1832006zj interfaceC1832006zjLJIILL = AnonymousClass0701.LJIILL();
                C18483075q c18483075q = LIZIZ;
                Intrinsics.checkNotNull(c18483075q);
                iGestureViewManagerLJFF = interfaceC1832006zjLJIILL.LJFF(context, targetView, viewGroup, c18483075q);
            }
            LIZ = iGestureViewManagerLJFF;
            if (iGestureViewManagerLJFF != null) {
                iGestureViewManagerLJFF.setFullGroup(true);
            }
        }
        C18483075q c18483075q2 = LIZIZ;
        if (c18483075q2 != null) {
            c18483075q2.LJI = 0L;
        }
        return LIZ;
    }
}
