package X;

import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2180471AFe<Item> implements InterfaceC2180461AFd<Item> {
    public final InterfaceC2180461AFd<Item> LIZ;

    @Override // X.InterfaceC2180461AFd
    public final Observable LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC2180461AFd
    public final Object getExtra() {
        return this.LIZ.getExtra();
    }

    @Override // X.InterfaceC2180461AFd
    public final void LJFF(C2180591AFq c2180591AFq) {
        this.LIZ.LJFF(c2180591AFq);
    }

    public AbstractC2180471AFe(InterfaceC2180461AFd<Item> origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }
}
