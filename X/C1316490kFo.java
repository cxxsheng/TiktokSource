package X;

import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.RemindFrequencyController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316490kFo {
    public final InterfaceC1316110kFC LIZ;
    public final InterfaceC1316950kGY LIZIZ;
    public final C1317200kGx LIZJ;
    public final RemindFrequencyController LIZLLL;
    public final C1316500kFp LJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0kFp] */
    public C1316490kFo(InterfaceC1316110kFC bootAvoidManager, InterfaceC1316950kGY remindAvoidManager, C1317200kGx priorityComparator, RemindFrequencyController frequencyController) {
        Intrinsics.checkNotNullParameter(bootAvoidManager, "bootAvoidManager");
        Intrinsics.checkNotNullParameter(remindAvoidManager, "remindAvoidManager");
        Intrinsics.checkNotNullParameter(priorityComparator, "priorityComparator");
        Intrinsics.checkNotNullParameter(frequencyController, "frequencyController");
        this.LIZ = bootAvoidManager;
        this.LIZIZ = remindAvoidManager;
        this.LIZJ = priorityComparator;
        this.LIZLLL = frequencyController;
        this.LJ = new Object() { // from class: X.0kFp
        };
    }
}
