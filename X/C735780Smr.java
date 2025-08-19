package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Smr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735780Smr implements C0SYX {
    public final C0SYV a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    @Override // X.C0SYX
    public final boolean LIZLLL() {
        return this.c;
    }

    @Override // X.C0SYX
    public final boolean LJ() {
        return this.b;
    }

    @Override // X.C0SYX
    public final int getBgColor() {
        return this.d;
    }

    @Override // X.C0SYX
    public final int getGravity() {
        return this.g;
    }

    @Override // X.C0SYX
    public final void setXOffset(int i) {
        this.e = 0;
    }

    @Override // X.C0SYX
    public final void setYOffset(int i) {
        this.f = 0;
    }

    public C735780Smr(AbstractC735750Smo popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.a = popupWindow;
        this.b = true;
    }
}
