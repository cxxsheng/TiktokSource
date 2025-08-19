package X;

import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeValueNode;
import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591380rPB extends C1591410rPE {
    public static final C1591380rPB LIZIZ = new C1591380rPB();

    @JvmStatic
    public static final void LIZJ(PSRealtimeValueNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        C1591820rPt.LJFF(LIZIZ.LIZ, node.getValueNodeName(), 1L);
    }

    @JvmStatic
    public static final void LIZ(PSRealtimeIndicatorNode indicator, long j) {
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        C1591820rPt.LJ(LIZIZ.LIZ, indicator.getIndicatorNodeName(), j);
    }

    @JvmStatic
    public static final void LIZIZ(PSRealtimeIndicatorNode indicator, boolean z) {
        long j;
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        EventName eventName = LIZIZ.LIZ;
        String indicatorNodeName = indicator.getIndicatorNodeName();
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        C1591820rPt.LJ(eventName, indicatorNodeName, j);
    }
}
