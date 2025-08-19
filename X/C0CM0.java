package X;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CM0, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CM0 implements C0CA1 {
    public final CopyOnWriteArrayList<InterfaceC316480CLz> LIZ = new CopyOnWriteArrayList<>();

    public final void LIZJ(InterfaceC316480CLz linkManager) {
        Intrinsics.checkNotNullParameter(linkManager, "linkManager");
        linkManager.LIZIZ();
        this.LIZ.add(linkManager);
    }
}
