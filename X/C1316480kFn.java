package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316480kFn {
    public final C1317200kGx LIZ;
    public final InterfaceC1316110kFC LIZIZ;
    public final InterfaceC1316950kGY LIZJ;

    public C1316480kFn(C1317200kGx priorityComparator, InterfaceC1316110kFC bootAvoidManager, InterfaceC1316950kGY remindAvoidManager) {
        Intrinsics.checkNotNullParameter(priorityComparator, "priorityComparator");
        Intrinsics.checkNotNullParameter(bootAvoidManager, "bootAvoidManager");
        Intrinsics.checkNotNullParameter(remindAvoidManager, "remindAvoidManager");
        this.LIZ = priorityComparator;
        this.LIZIZ = bootAvoidManager;
        this.LIZJ = remindAvoidManager;
    }
}
