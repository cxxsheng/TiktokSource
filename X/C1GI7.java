package X;

import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: X.1GI7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GI7 extends C1GIA {
    public final HashSet<C1GIA> LIZJ;

    public C1GI7() {
        new ArrayList();
        this.LIZJ = new HashSet<>();
    }

    @Override // X.C1GIA
    public final Object LIZLLL(C1GI8 c1gi8) {
        return Boolean.TRUE;
    }

    @Override // X.C1GIA
    public final boolean LIZIZ(C1GI8 c1gi8) {
        C1GI6 c1gi6LIZ = c1gi8.LIZ(this);
        if (super.LIZIZ(c1gi8) && c1gi6LIZ.LIZJ.size() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1GIA
    public final void LJ(C1GI8 c1gi8, C1GIA c1gia) {
        C1GI6 c1gi6LIZ = c1gi8.LIZ(this);
        c1gi6LIZ.LIZ = true;
        c1gi6LIZ.LIZJ.remove(c1gia);
    }
}
