package X;

import androidx.fragment.app.Fragment;

/* renamed from: X.14OG, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OG implements InterfaceC819180Vy5 {
    public static volatile C14OG a;

    @Override // X.InterfaceC819180Vy5
    public final Fragment createLiveFeedFragment() {
        return C14OE.a.createLiveFeedFragment();
    }

    public static InterfaceC819180Vy5 LIZIZ() {
        if (a == null) {
            synchronized (C939470aRi.class) {
                if (a == null) {
                    a = new C14OG();
                }
            }
        }
        return a;
    }
}
