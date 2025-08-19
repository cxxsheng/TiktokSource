package X;

import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputConstantNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputDescNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.InputValueNode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591070rOg extends C1591410rPE {
    public static final C1591070rOg LIZIZ = new C1591070rOg();

    @JvmStatic
    public static final void LIZIZ(InputValueNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        C1591820rPt.LJFF(LIZIZ.LIZ, node.getValueNodeName(), 1L);
    }

    @JvmStatic
    public static final void LIZ(InputDescNode node, String field) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(field, "field");
        C1591820rPt.LIZJ(LIZIZ.LIZ, node.getDescNodeName(), field);
    }

    @JvmStatic
    public static final void LIZJ(InputConstantNode node, String value) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(value, "value");
        C1591820rPt.LIZIZ(LIZIZ.LIZ, node.getNodeName(), value);
    }
}
