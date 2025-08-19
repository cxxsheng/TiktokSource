package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.16dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20862916dk extends AbstractC20869616ep<InterfaceC20862816dj> {
    public final InterfaceC20901816k1 b;
    public IRoom c;
    public final boolean d;
    public final C17G4 e;
    public final InterfaceC20896516jA f;
    public final InterfaceC1487320ohL g;
    public final C20903816kL h;
    public final CompositeDisposable i;

    public final void LIZ(long j) {
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        C20962216tl c20962216tlEm0;
        String str = "control_widget_detach";
        InterfaceC20901816k1 interfaceC20901816k1 = this.b;
        if (interfaceC20901816k1 != null && (interfaceC20920216mzLJZ = interfaceC20901816k1.LJZ()) != null && (c20962216tlEm0 = interfaceC20920216mzLJZ.em0()) != null) {
            c20962216tlEm0.LIZJ(new C20931516oo(1, str, j, 0));
        }
    }

    public C20862916dk(InterfaceC20901816k1 interfaceC20901816k1, IRoom iRoom, boolean z, LiveMode liveMode, C17G4 c17g4, InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL) {
        C20903816kL c20903816kLN;
        this.b = interfaceC20901816k1;
        this.c = iRoom;
        this.d = z;
        this.e = c17g4;
        this.f = interfaceC20896516jA;
        this.g = interfaceC1487320ohL;
        if (interfaceC20901816k1 != null) {
            c20903816kLN = interfaceC20901816k1.N();
        } else {
            c20903816kLN = null;
        }
        this.h = c20903816kLN;
        this.i = new CompositeDisposable();
    }
}
