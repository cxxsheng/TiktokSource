package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386070EyA<T> implements InterfaceC386140EyH<T> {
    public final int LIZ;
    public final int LIZIZ;
    public final C0ESX LIZJ;

    public C386070EyA() {
        this(0, (C370860EZd) null, 7);
    }

    public final int hashCode() {
        return (((this.LIZ * 31) + this.LIZJ.hashCode()) * 31) + this.LIZIZ;
    }

    @Override // X.InterfaceC386140EyH, X.InterfaceC386000Ey3
    public final InterfaceC386150EyI LIZ(InterfaceC386270EyU interfaceC386270EyU) {
        return new C386190EyM(this.LIZ, this.LIZIZ, this.LIZJ);
    }

    @Override // X.InterfaceC386000Ey3
    public final InterfaceC386100EyD LIZ(InterfaceC386270EyU interfaceC386270EyU) {
        return new C386190EyM(this.LIZ, this.LIZIZ, this.LIZJ);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C386070EyA)) {
            return false;
        }
        C386070EyA c386070EyA = (C386070EyA) obj;
        if (c386070EyA.LIZ != this.LIZ || c386070EyA.LIZIZ != this.LIZIZ || !Intrinsics.areEqual(c386070EyA.LIZJ, this.LIZJ)) {
            return false;
        }
        return true;
    }

    public C386070EyA(int i, int i2, C0ESX c0esx) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c0esx;
    }

    public C386070EyA(int i, C370860EZd c370860EZd, int i2) {
        this((i2 & 1) != 0 ? 300 : i, 0, (i2 & 4) != 0 ? C370850EZc.LIZ : c370860EZd);
    }
}
