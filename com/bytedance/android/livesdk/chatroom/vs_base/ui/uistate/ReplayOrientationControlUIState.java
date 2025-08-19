package com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate;

import X.AbstractC1711206gF;
import X.C1704406f9;
import X.C1727506is;
import X.InterfaceC1162204Zt;
import android.content.Context;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayOrientationControlUIState extends AbstractC1711206gF {
    @Override // X.AbstractC1711206gF
    public final void LJIILJJIL() {
    }

    public final void LJIILL(Context context) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIIL()) {
            iLIZ = 1;
        } else {
            iLIZ = OrientationUtils.LIZ();
        }
        VideoContext videoContext = VideoContext.getVideoContext(context);
        if (videoContext != null) {
            videoContext.setScreenOrientation(iLIZ);
        }
        C1727506is.LIZIZ(context, LIZJ(), LJIIL());
    }

    public static void LJIILLIIL(Context context, Boolean bool, DataCenter dataCenter, Function1 function1) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVl1;
        Observable<Boolean> observableOnValueChanged;
        Observable<Boolean> observableTake;
        Intrinsics.checkNotNullParameter(context, "context");
        if (bool == null) {
            bool = Boolean.valueOf(!VideoContext.getVideoContext(context).isFullScreen());
        }
        C1727506is.LIZ(!bool.booleanValue() ? 1 : 0, 1);
        if (function1 != null) {
            ReplayDataContext.Q.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1162204ZtVl1 = replayDataContextLIZIZ.vl1()) != null && (observableOnValueChanged = interfaceC1162204ZtVl1.onValueChanged()) != null && (observableTake = observableOnValueChanged.take(1L)) != null) {
                RxUtilKt.LJII(observableTake, new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 17));
            }
        }
    }
}
