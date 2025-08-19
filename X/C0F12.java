package X;

import androidx.compose.foundation.gestures.Orientation;
import java.util.List;
import java.util.Map;

/* renamed from: X.0F12, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F12 implements C0F2V, InterfaceC387300F0j {
    public final C0F1F LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public float LIZLLL;
    public final boolean LJ;
    public final List<C0F13> LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final Orientation LJIIIZ;
    public final /* synthetic */ InterfaceC387300F0j LJIIJ;

    @Override // X.InterfaceC387300F0j
    public final Map<C0EZT, Integer> LIZLLL() {
        return this.LJIIJ.LIZLLL();
    }

    @Override // X.InterfaceC387300F0j
    public final void LJFF() {
        this.LJIIJ.LJFF();
    }

    @Override // X.InterfaceC387300F0j
    public final int getHeight() {
        return this.LJIIJ.getHeight();
    }

    @Override // X.InterfaceC387300F0j
    public final int getWidth() {
        return this.LJIIJ.getWidth();
    }

    @Override // X.C0F2V
    public final List<C0F13> LIZ() {
        return this.LJFF;
    }

    @Override // X.C0F2V
    public final int LIZIZ() {
        return this.LJIIIIZZ;
    }

    public C0F12(C0F1F c0f1f, int i, boolean z, float f, InterfaceC387300F0j interfaceC387300F0j, boolean z2, List list, int i2, int i3, int i4, Orientation orientation, int i5) {
        this.LIZ = c0f1f;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = f;
        this.LJ = z2;
        this.LJFF = list;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = orientation;
        this.LJIIJ = interfaceC387300F0j;
    }
}
