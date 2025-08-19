package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_middle_network_priority_opt")
/* renamed from: X.0gMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167080gMp {
    public static final C1167090gMq LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        C1167090gMq c1167090gMq = new C1167090gMq();
        boolean z4 = true;
        C1167090gMq c1167090gMq2 = (C1167090gMq) ABManager.getInstance().getValueSafely(true, "search_middle_network_priority_opt", 31744, C1167090gMq.class, c1167090gMq);
        if (c1167090gMq2 != null) {
            c1167090gMq = c1167090gMq2;
        }
        LIZ = c1167090gMq;
        if (c1167090gMq.LIZIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (z && (Intrinsics.areEqual(c1167090gMq.LJ(), "all") || Intrinsics.areEqual(c1167090gMq.LJ(), "sug"))) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ = z2;
        if (z && (Intrinsics.areEqual(c1167090gMq.LJ(), "all") || Intrinsics.areEqual(c1167090gMq.LJ(), "gs"))) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZLLL = z3;
        if (c1167090gMq.LIZJ() <= 0 || (!Intrinsics.areEqual(c1167090gMq.LJ(), "all") && !Intrinsics.areEqual(c1167090gMq.LJ(), "sug"))) {
            z4 = false;
        }
        LJ = z4;
    }
}
