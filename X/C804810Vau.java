package X;

import android.os.Bundle;

/* renamed from: X.0Vau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804810Vau extends AbstractC804820Vav {
    public long LJFF;

    @Override // X.AbstractC804820Vav
    public final String LIZIZ() {
        return "mobile";
    }

    @Override // X.AbstractC804820Vav
    public final String LIZJ() {
        return "mobile";
    }

    @Override // X.AbstractC804820Vav
    public final Bundle LJ() {
        return null;
    }

    @Override // X.AbstractC804820Vav
    public final Bundle LJI() {
        return null;
    }

    public C804810Vau() {
        this(-1);
    }

    @Override // X.AbstractC804820Vav
    public final String LIZ() {
        C0VY3 config;
        C0VYJ c0vyj;
        InterfaceC799790VIw interfaceC799790VIwLIZ = C0VY2.LIZ(InterfaceC799770VIu.class);
        if (!(interfaceC799790VIwLIZ instanceof InterfaceC804880Vb1)) {
            interfaceC799790VIwLIZ = null;
        }
        InterfaceC804880Vb1 interfaceC804880Vb1 = (InterfaceC804880Vb1) interfaceC799790VIwLIZ;
        if (interfaceC804880Vb1 == null || (config = interfaceC804880Vb1.getConfig()) == null || (c0vyj = config.LIZIZ) == null) {
            return null;
        }
        return c0vyj.LIZ;
    }

    @Override // X.AbstractC804820Vav
    public final Bundle LJFF() {
        Bundle bundleLJFF = super.LJFF();
        if (bundleLJFF != null) {
            bundleLJFF.putString("scripExpiresIn", String.valueOf((this.LJFF - System.currentTimeMillis()) / 1000));
            return bundleLJFF;
        }
        return null;
    }

    public C804810Vau(int i) {
        super(i);
        this.LJFF = -1L;
    }
}
