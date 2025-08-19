package X;

import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatDescNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591370rPA extends C1591410rPE {
    public static final C1591370rPA LIZIZ = new C1591370rPA();

    @JvmStatic
    public static final void LIZJ(PSRoomStatValueNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        C1591820rPt.LJFF(LIZIZ.LIZ, node.getValueNodeName(), 1L);
    }

    @JvmStatic
    public static final void LIZ(PSRoomStatDescNode node, String field) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(field, "field");
        C1591820rPt.LIZJ(LIZIZ.LIZ, node.getDescName(), field);
    }

    @JvmStatic
    public static final void LIZIZ(PSRoomIndicatorNode indicator, long j) {
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        C1591820rPt.LJ(LIZIZ.LIZ, indicator.getIndicatorName(), j);
    }

    @JvmStatic
    public static final void LIZLLL(PSRoomStatValueNode node, long j) {
        Intrinsics.checkNotNullParameter(node, "node");
        C1591820rPt.LJFF(LIZIZ.LIZ, node.getValueNodeName(), j);
    }
}
