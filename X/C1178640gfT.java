package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178640gfT implements C0Z8M {
    public static final C1178640gfT a = new C1178640gfT();
    public static boolean b;
    public static boolean c;
    public static long d;
    public static long e;

    public final void LIZJ() {
        c = false;
    }

    @Override // X.C0Z8M
    public final String Wb() {
        return "ALL_SCENE";
    }

    public final void LIZIZ() {
        d = 0L;
        e = 0L;
        c = false;
    }

    public final synchronized void LIZ() {
        if (b) {
            return;
        }
        b = true;
        C0Z8G c0z8g = C0Z8G.LIZ;
        C0Z8G.LJIIIIZZ(this);
    }

    @Override // X.C0Z8M
    public final void XF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.C0Z8M
    public final void ZQ(C0Z8H data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z8M
    public final void t5(C0Z8H data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (c) {
            d += data.LJIIIZ;
        }
    }

    @Override // X.C0Z8M
    public final void uU(C0Z8F record) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (c) {
            e += record.LIZJ;
        }
    }
}
