package X;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Taj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753740Taj implements C0TZP {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final /* synthetic */ InterfaceC753770Tam LIZIZ;
    public final /* synthetic */ AbstractC753760Tal LIZJ;
    public final /* synthetic */ C753730Tai LIZLLL;

    @Override // X.C0TZP
    public final void onSuccess() {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        InterfaceC753770Tam interfaceC753770Tam = this.LIZIZ;
        AbstractC753760Tal abstractC753760Tal = this.LIZJ;
        System.currentTimeMillis();
        interfaceC753770Tam.LIZJ(abstractC753760Tal);
        C753730Tai c753730Tai = this.LIZLLL;
        synchronized (c753730Tai.LJFF) {
            c753730Tai.LJ = null;
        }
        this.LIZLLL.LJ(this.LIZIZ);
    }

    @Override // X.C0TZP
    public final void LIZIZ(C753040TZb event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.LIZIZ(event);
    }

    @Override // X.C0TZP
    public final void LIZ(int i, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        C753730Tai c753730Tai = this.LIZLLL;
        synchronized (c753730Tai.LJFF) {
            c753730Tai.LJ = null;
        }
        this.LIZIZ.LIZ(i, error);
    }

    public C753740Taj(InterfaceC753770Tam interfaceC753770Tam, AbstractC753760Tal abstractC753760Tal, long j, C753730Tai c753730Tai) {
        this.LIZIZ = interfaceC753770Tam;
        this.LIZJ = abstractC753760Tal;
        this.LIZLLL = c753730Tai;
    }
}
