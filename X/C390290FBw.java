package X;

import androidx.compose.ui.text.font.AndroidFontLoader;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* renamed from: X.0FBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390290FBw implements InterfaceC376370EiW {
    public final InterfaceC376330EiS LIZ;
    public final C0FC5 LIZIZ;
    public final C0FC4 LIZJ;
    public final C390300FBx LIZLLL;
    public final C0FC9 LJ;
    public final Function1<C390310FBy, Object> LJFF;

    public final InterfaceC376350EiU LIZIZ(C390310FBy c390310FBy) {
        C0FC4 c0fc4 = this.LIZJ;
        ALambdaS481S0200000_8 aLambdaS481S0200000_8 = new ALambdaS481S0200000_8(this, c390310FBy, 36);
        synchronized (c0fc4.LIZ) {
            InterfaceC376350EiU interfaceC376350EiULIZ = c0fc4.LIZIZ.LIZ(c390310FBy);
            if (interfaceC376350EiULIZ != null) {
                if (interfaceC376350EiULIZ.LJIIJJI()) {
                    return interfaceC376350EiULIZ;
                }
                c0fc4.LIZIZ.LIZJ(c390310FBy);
            }
            try {
                InterfaceC376350EiU interfaceC376350EiU = (InterfaceC376350EiU) aLambdaS481S0200000_8.invoke(new ALambdaS481S0200000_8(c0fc4, c390310FBy, 37));
                synchronized (c0fc4.LIZ) {
                    if (c0fc4.LIZIZ.LIZ(c390310FBy) == null && interfaceC376350EiU.LJIIJJI()) {
                        c0fc4.LIZIZ.LIZIZ(c390310FBy, interfaceC376350EiU);
                    }
                }
                return interfaceC376350EiU;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    public C390290FBw(AndroidFontLoader androidFontLoader, C0FBV c0fbv) {
        C0FC4 c0fc4 = C0FC6.LIZ;
        C390300FBx c390300FBx = new C390300FBx(C0FC6.LIZIZ);
        C0FC9 c0fc9 = new C0FC9();
        this.LIZ = androidFontLoader;
        this.LIZIZ = c0fbv;
        this.LIZJ = c0fc4;
        this.LIZLLL = c390300FBx;
        this.LJ = c0fc9;
        this.LJFF = new ALambdaS892S0100000_8(this, 84);
    }

    @Override // X.InterfaceC376370EiW
    public final InterfaceC376350EiU LIZ(C0FOV c0fov, C387540F1h c387540F1h, int i, int i2) {
        this.LIZIZ.LIZJ(c0fov);
        C387540F1h c387540F1hLIZIZ = this.LIZIZ.LIZIZ(c387540F1h);
        this.LIZIZ.LIZ(i);
        this.LIZIZ.LIZLLL(i2);
        this.LIZ.getCacheKey();
        return LIZIZ(new C390310FBy(c0fov, c387540F1hLIZIZ, i, i2, null));
    }
}
