package X;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HP7, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HP7 {
    public final C1HPG LIZ;
    public final C1HPF LIZIZ;
    public final LinkedList<C1HP8> LIZJ;

    public final void LIZ(C1HP8 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C1HPF viewGetter = this.LIZIZ;
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        task.LIZJ = viewGetter;
        C1HPG listener = this.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        task.LIZIZ = listener;
        this.LIZJ.add(task);
    }

    public C1HP7(C1HPE taskListener, C1HP6 viewGetter) {
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        this.LIZ = taskListener;
        this.LIZIZ = viewGetter;
        this.LIZJ = new LinkedList<>();
    }
}
