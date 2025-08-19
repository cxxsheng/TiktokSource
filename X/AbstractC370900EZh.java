package X;

import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0EZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC370900EZh implements InterfaceC386920EzX {
    public final C370920EZj a;

    public abstract void LJ(C371010EZs c371010EZs, CoroutineScope coroutineScope);

    public abstract void LJI(C371010EZs c371010EZs);

    public AbstractC370900EZh(boolean z, AnonymousClass0974 anonymousClass0974) {
        this.a = new C370920EZj(z, anonymousClass0974);
    }

    public final void LJFF(InterfaceC388360F4l interfaceC388360F4l, float f, long j) {
        float fLJJLIIIJJIZ;
        C370920EZj c370920EZj = this.a;
        c370920EZj.getClass();
        if (Float.isNaN(f)) {
            fLJJLIIIJJIZ = C0EYS.LIZ(interfaceC388360F4l, c370920EZj.LIZ, interfaceC388360F4l.LIZIZ());
        } else {
            fLJJLIIIJJIZ = interfaceC388360F4l.LJJLIIIJJIZ(f);
        }
        float fFloatValue = c370920EZj.LIZJ.LIZLLL().floatValue();
        if (fFloatValue > 0.0f) {
            long jLIZIZ = C0FBA.LIZIZ(j, fFloatValue);
            if (c370920EZj.LIZ) {
                float fLIZLLL = C387000Ezf.LIZLLL(interfaceC388360F4l.LIZIZ());
                float fLIZIZ = C387000Ezf.LIZIZ(interfaceC388360F4l.LIZIZ());
                C389950FAo c389950FAoLJJIJ = interfaceC388360F4l.LJJIJ();
                long jLIZIZ2 = c389950FAoLJJIJ.LIZIZ();
                c389950FAoLJJIJ.getCanvas().save();
                c389950FAoLJJIJ.LIZ.LIZIZ(0.0f, 0.0f, fLIZLLL, fLIZIZ, 1);
                C388380F4n.LIZIZ(interfaceC388360F4l, jLIZIZ, fLJJLIIIJJIZ, 0L, 0.0f, null, 124);
                c389950FAoLJJIJ.getCanvas().restore();
                c389950FAoLJJIJ.LIZ(jLIZIZ2);
                return;
            }
            C388380F4n.LIZIZ(interfaceC388360F4l, jLIZIZ, fLJJLIIIJJIZ, 0L, 0.0f, null, 124);
        }
    }
}
