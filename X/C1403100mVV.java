package X;

import androidx.lifecycle.ViewModel;
import kotlin.Unit;

/* renamed from: X.0mVV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403100mVV extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final InterfaceC1403140mVZ a;
    public final InterfaceC1402970mVI b;
    public final InterfaceC1402710mUs c;
    public final C1403120mVX d;

    public C1403100mVV() {
        this(0);
    }

    public C1403100mVV(int i) {
        C1403090mVU c1403090mVU = new C1403090mVU();
        InterfaceC1402970mVI interfaceC1402970mVI = new InterfaceC1402970mVI() { // from class: X.0mUy
            public final C983003m5<C979603lX<Integer>> LIZ = new C983003m5<>();
            public final C983003m5<C979603lX<String>> LIZIZ = new C983003m5<>();
            public final C983003m5<C979603lX<String>> LIZJ = new C983003m5<>();

            @Override // X.C03H6
            public final C983003m5 LIZ() {
                return this.LIZJ;
            }

            @Override // X.C03H6
            public final C983003m5 LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.C03H6
            public final C983003m5 qa() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1402970mVI
            public final void LIZJ(String str) {
                if (str == null) {
                    return;
                }
                this.LIZJ.setValue(new C979603lX<>(str));
            }

            @Override // X.InterfaceC1402970mVI
            public final void scrollToPosition(int i2) {
                this.LIZ.setValue(new C979603lX<>(Integer.valueOf(i2)));
            }
        };
        InterfaceC1402710mUs interfaceC1402710mUs = new InterfaceC1402710mUs() { // from class: X.0mUx
            public final C983003m5<Object> a = new C983003m5<>();
            public final C983003m5<Object> b = new C983003m5<>();
            public final C983003m5<Object> c = new C983003m5<>();
            public final C983003m5<Object> d = new C983003m5<>();
            public final C983003m5<Object> e = new C983003m5<>();
            public final C983003m5<Object> f;
            public final C983003m5<C979603lX<Unit>> g;

            @Override // X.InterfaceC1403160mVb
            public final C982903m4 LIZIZ() {
                return this.b;
            }

            @Override // X.InterfaceC1403160mVb
            public final C982903m4 LIZLLL() {
                return this.f;
            }

            @Override // X.InterfaceC1403160mVb
            public final C982903m4 LJ() {
                return this.e;
            }

            @Override // X.InterfaceC1403160mVb
            public final C982903m4 LJFF() {
                return this.d;
            }

            @Override // X.InterfaceC1403160mVb
            public final C982903m4 LJI() {
                return this.g;
            }

            @Override // X.InterfaceC1402710mUs
            public final void LIZ() {
                if (this.c.getValue() == null) {
                    this.c.LIZ(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1402710mUs
            public final void LIZJ() {
                if (this.b.getValue() == null) {
                    this.b.LIZ(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1402710mUs
            public final void LJII() {
                if (this.a.getValue() == null) {
                    this.a.LIZ(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1402710mUs
            public final void LJIIIIZZ() {
                if (this.d.getValue() == null) {
                    this.d.LIZ(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC1402710mUs
            public final void e7() {
                this.e.setValue(new Object());
            }

            {
                new C983003m5();
                this.f = new C983003m5<>();
                this.g = new C983003m5<>();
                new C983003m5();
                new C983003m5();
            }
        };
        this.a = c1403090mVU;
        this.b = interfaceC1402970mVI;
        this.c = interfaceC1402710mUs;
        this.d = new C1403120mVX(this);
    }
}
