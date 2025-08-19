package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FXD, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FXD implements C1FXH {
    public final C1FXA a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    @Override // X.C1FXH
    public final boolean LIZLLL() {
        return this.c;
    }

    @Override // X.C1FXH
    public final boolean LJ() {
        return this.b;
    }

    @Override // X.C1FXH
    public final int getBgColor() {
        return this.d;
    }

    @Override // X.C1FXH
    public final int getGravity() {
        return this.g;
    }

    @Override // X.C1FXH
    public final void setXOffset(int i) {
        this.e = 0;
    }

    @Override // X.C1FXH
    public final void setYOffset(int i) {
        this.f = 0;
    }

    public C1FXD(C1FXG popupWindow) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        this.a = popupWindow;
        this.b = true;
    }
}
