package X;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC299860BiP implements InterfaceC299080Bh9 {
    public final CopyOnWriteArrayList<InterfaceC299870BiQ> LIZ = new CopyOnWriteArrayList<>();

    public final void LJII(InterfaceC299870BiQ linkManager) {
        Intrinsics.checkNotNullParameter(linkManager, "linkManager");
        linkManager.LIZIZ();
        this.LIZ.add(linkManager);
    }
}
