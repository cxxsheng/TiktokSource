package X;

import android.content.Context;

/* renamed from: X.0aRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939470aRi implements InterfaceC939460aRh {
    public static volatile C939470aRi a;

    @Override // X.InterfaceC939460aRh
    public final Context getContext() {
        return C1621630sBy.LJI();
    }

    public static InterfaceC939460aRh LIZIZ() {
        if (a == null) {
            synchronized (C939470aRi.class) {
                if (a == null) {
                    a = new C939470aRi();
                }
            }
        }
        return a;
    }
}
