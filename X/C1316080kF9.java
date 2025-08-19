package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kF9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316080kF9 {
    public final C1317600kHb LIZ;
    public final C1317200kGx LIZIZ;
    public final InterfaceC1316110kFC LIZJ;
    public final InterfaceC1316950kGY LIZLLL;

    public C1316080kF9(C1317600kHb statePersistence, C1317200kGx priorityComparator, InterfaceC1316110kFC bootAvoidManager, InterfaceC1316950kGY remindAvoidManager) {
        Intrinsics.checkNotNullParameter(statePersistence, "statePersistence");
        Intrinsics.checkNotNullParameter(priorityComparator, "priorityComparator");
        Intrinsics.checkNotNullParameter(bootAvoidManager, "bootAvoidManager");
        Intrinsics.checkNotNullParameter(remindAvoidManager, "remindAvoidManager");
        this.LIZ = statePersistence;
        this.LIZIZ = priorityComparator;
        this.LIZJ = bootAvoidManager;
        this.LIZLLL = remindAvoidManager;
    }
}
