package X;

import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1941, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class AnonymousClass1941 {
    public final C215201193s LIZ;
    public Runnable LIZIZ;

    public abstract void LIZ();

    public boolean LIZIZ() {
        return this instanceof C215204193v;
    }

    public void LIZJ() {
    }

    public void LJ() {
    }

    public void LIZLLL() {
        Runnable runnable = this.LIZIZ;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this.LIZ.LIZ, runnable);
        }
        this.LIZIZ = null;
    }

    public AnonymousClass1941(C215201193s stateContext) {
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        this.LIZ = stateContext;
    }
}
