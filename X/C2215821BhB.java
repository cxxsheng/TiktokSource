package X;

import java.util.List;

/* renamed from: X.1BhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215821BhB {
    public final C2215831BhC LIZ;
    public final List<InterfaceC2215881BhH> LIZIZ;
    public final int LIZJ;

    public final C2215861BhF LIZ(C2215831BhC c2215831BhC) {
        return this.LIZIZ.get(this.LIZJ).LIZ(new C2215821BhB(c2215831BhC, this.LIZIZ, this.LIZJ + 1));
    }

    public C2215821BhB(C2215831BhC c2215831BhC, List<InterfaceC2215881BhH> list, int i) {
        this.LIZ = c2215831BhC;
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
