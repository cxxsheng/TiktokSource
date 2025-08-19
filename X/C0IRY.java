package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IRY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRY {
    public final C0IRX LIZ;
    public final C0IRU LIZIZ;
    public final C0IRQ LIZJ;

    public C0IRY(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = new C0IRX(keva);
        this.LIZIZ = new C0IRU(keva);
        this.LIZJ = new C0IRQ(keva);
    }

    public final void LIZ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (j <= 0) {
            return;
        }
        C0IRX c0irx = this.LIZ;
        c0irx.getClass();
        c0irx.LIZJ.LIZIZ(j, key);
        C0IRU c0iru = this.LIZIZ;
        c0iru.getClass();
        c0iru.LIZJ.LIZIZ(j, key);
        C0IRQ c0irq = this.LIZJ;
        c0irq.getClass();
        c0irq.LIZJ.LIZIZ(j, key);
    }
}
