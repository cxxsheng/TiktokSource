package X;

import com.bytedance.crash.jni.NativeBridge;

/* renamed from: X.0ix4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266430ix4 extends AbstractC1266050iwS {
    public static C1266430ix4 LJII;

    @Override // X.AbstractC1266050iwS
    public final void LIZ() {
    }

    @Override // X.AbstractC1266050iwS
    public final boolean LIZIZ() {
        return NativeBridge.LJJIJIIJI();
    }

    public static C1266430ix4 LJ() {
        if (LJII == null) {
            synchronized (C1266430ix4.class) {
                if (LJII == null) {
                    LJII = new C1266430ix4();
                }
            }
        }
        return LJII;
    }
}
