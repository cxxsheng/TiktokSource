package X;

import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198830hC2 {
    public static final C1198840hC3<ECSearchPageActionEvent> LIZ = new C1198840hC3<>();

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent LIZ(int r4) {
        /*
            X.0hC3<com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent> r3 = X.C1198830hC2.LIZ
            r0 = -1
            r2 = 0
            if (r4 == r0) goto L1b
            java.util.Map<java.lang.Integer, T extends X.0hCC> r1 = r3.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.0hCC r0 = (X.InterfaceC1198930hCC) r0
            if (r0 == 0) goto L1b
        L16:
            com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent r0 = (com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent) r0
            if (r0 == 0) goto L21
            return r0
        L1b:
            T extends X.0hCC r0 = r3.LIZ
            if (r0 != 0) goto L16
            r0 = r2
            goto L16
        L21:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1198830hC2.LIZ(int):com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent");
    }

    public static void LIZIZ(int i) {
        ECSearchPageActionEvent eCSearchPageActionEvent = new ECSearchPageActionEvent(0);
        eCSearchPageActionEvent.LJJII = i;
        eCSearchPageActionEvent.LJJIII = System.currentTimeMillis();
        C1198840hC3<ECSearchPageActionEvent> c1198840hC3 = LIZ;
        c1198840hC3.getClass();
        if (i != -1) {
            if (eCSearchPageActionEvent.LJJII == -1) {
                eCSearchPageActionEvent.LJJII = i;
            }
            c1198840hC3.LIZIZ.put(Integer.valueOf(i), eCSearchPageActionEvent);
            if (Intrinsics.areEqual(eCSearchPageActionEvent, c1198840hC3.LIZ)) {
                c1198840hC3.LIZ = null;
                return;
            }
            return;
        }
        c1198840hC3.LIZ = eCSearchPageActionEvent;
    }
}
