package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ttnet.TTNetInit;
import kotlin.collections.ArraysKt___ArraysKt;

@ABKey("live_io_demand_event_good_net")
/* renamed from: X.02gS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C693302gS {
    public static final boolean LIZ;

    static {
        int[] iArr = {0, 7, 8};
        int[] iArr2 = (int[]) ABManager.getInstance().getValueSafely(true, "live_io_demand_event_good_net", 31744, int[].class, iArr);
        if (iArr2 != null) {
            iArr = iArr2;
        }
        LIZ = ArraysKt___ArraysKt.contains(iArr, TTNetInit.getEffectiveConnectionType());
    }
}
