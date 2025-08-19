package com.bytedance.android.livesdk.chatroom.replay.toolbar;

import X.C1678306aw;
import X.C1704406f9;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS54S1000000_3;

/* loaded from: classes34.dex */
public final class ReplayToolbarStatisticsLog {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(DataCenter dataCenter) {
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        if (dataCenter == null) {
            return;
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
            interfaceC1702406epBl1.LIZ(new ALambdaS54S1000000_3("more_icon_show", 1));
        }
    }
}
