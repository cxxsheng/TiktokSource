package X;

import android.content.Context;
import com.bytedance.squirtle.security.jump.api.ReturnType;

/* renamed from: X.0iAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1236570iAu implements InterfaceC1236460iAj {
    public C1236580iAv LIZ = new C1236580iAv(0, false);

    @Override // X.InterfaceC1236460iAj
    public final void LIZ(C1236580iAv c1236580iAv) {
        this.LIZ = c1236580iAv;
    }

    @Override // X.InterfaceC1236460iAj
    public C1236830iBK LIZIZ(Context context, C1236200iAJ c1236200iAJ, C1236380iAb c1236380iAb) {
        return new C1236830iBK(name(), ReturnType.PASS, this.LIZ.LIZIZ(), c1236200iAJ, 16);
    }
}
