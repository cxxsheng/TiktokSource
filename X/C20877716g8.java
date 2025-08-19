package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20877716g8 {
    public static C210166176b LIZIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC20877816g9.class);
        if (!(c1627510sLSLJFF instanceof C210166176b)) {
            c1627510sLSLJFF = null;
        }
        C210166176b c210166176b = (C210166176b) c1627510sLSLJFF;
        if (c210166176b != null && c210166176b.isCleared()) {
            return null;
        }
        return c210166176b;
    }

    public static C210175176k LIZ(int i, String activityId) {
        InterfaceC1702406ep<C210174176j> interfaceC1702406epBl1;
        C210174176j value;
        Pair<String, C210175176k> pairLIZ;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        C210166176b c210166176bLIZIZ = LIZIZ();
        if (c210166176bLIZIZ != null && (interfaceC1702406epBl1 = c210166176bLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null && (pairLIZ = value.LIZ(i, activityId)) != null) {
            return pairLIZ.getSecond();
        }
        return null;
    }
}
