package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

@ABKey("net_common_time_out")
/* renamed from: X.0jdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292550jdC {
    public static final C1292530jdA LIZ;

    static {
        C1292530jdA c1292530jdA = new C1292530jdA(SetsKt__SetsKt.emptySet(), 15000L, 15000L, 15000L, 45000L);
        new C1292530jdA(SetsKt__SetsJVMKt.setOf("/aweme/v2/feed/"), 30000L, 30000L, 15000L, 75000L);
        C1292530jdA c1292530jdA2 = (C1292530jdA) ABManager.getInstance().getValueSafely(true, "net_common_time_out", 31744, C1292530jdA.class, c1292530jdA);
        if (c1292530jdA2 != null) {
            c1292530jdA = c1292530jdA2;
        }
        LIZ = c1292530jdA;
    }
}
