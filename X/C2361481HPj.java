package X;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361481HPj {
    public final InterfaceC2361511HPm LIZ;
    public final InterfaceC2361541HPp LIZIZ;
    public final LinkedList<AbstractC2361501HPl> LIZJ;

    public final void LIZ(AbstractC2361501HPl task) {
        Intrinsics.checkNotNullParameter(task, "task");
        InterfaceC2361541HPp viewGetter = this.LIZIZ;
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        task.LIZJ = viewGetter;
        InterfaceC2361511HPm listener = this.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        task.LIZIZ = listener;
        this.LIZJ.add(task);
    }

    public C2361481HPj(C2361491HPk taskListener, C2361461HPh viewGetter) {
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(viewGetter, "viewGetter");
        this.LIZ = taskListener;
        this.LIZIZ = viewGetter;
        this.LIZJ = new LinkedList<>();
    }
}
