package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906350ZaI {
    public final C903530ZPw LIZ;

    public final C906450ZaS LIZ() {
        C902110ZKk c902110ZKk = this.LIZ.LJI;
        if (c902110ZKk != null) {
            C906450ZaS c906450ZaS = new C906450ZaS();
            c906450ZaS.LIZ = String.valueOf(c902110ZKk.LIZIZ);
            c906450ZaS.LIZIZ = c902110ZKk.LIZ;
            return c906450ZaS;
        }
        return null;
    }

    public C906350ZaI(C903530ZPw real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }
}
