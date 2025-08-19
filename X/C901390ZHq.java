package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C901390ZHq implements C0ZHN {
    public C901330ZHk a;
    public C1183050gma b;
    public boolean c = true;

    @Override // X.C0ZHN
    public void LJFF() {
        this.c = false;
    }

    public final C901330ZHk LJIILLIIL() {
        C901330ZHk c901330ZHk = this.a;
        if (c901330ZHk != null) {
            return c901330ZHk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
        return null;
    }

    public final C1183050gma LJIJ() {
        C1183050gma c1183050gma = this.b;
        if (c1183050gma != null) {
            return c1183050gma;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sceneKey");
        return null;
    }

    @Override // X.C0ZHN
    public void LJIIJJI(C901330ZHk moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        if (this.a == null) {
            this.a = moduleContext;
        }
        if (this.b == null) {
            this.b = new C1183050gma(moduleContext.LIZIZ.hashCode());
        }
    }
}
