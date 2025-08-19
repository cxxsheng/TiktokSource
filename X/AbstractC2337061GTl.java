package X;

import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1GTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2337061GTl implements InterfaceC2337141GTt {
    public static final C2337161GTv Companion = new C2337161GTv();
    public int sampleRate;

    @JvmStatic
    public static final boolean shouldSendAPData(int i) {
        Companion.getClass();
        return C2337161GTv.LIZ(i);
    }

    @Override // X.InterfaceC2337141GTt
    public List<InterfaceC856650XcK> taskFactories() {
        return null;
    }

    @Override // X.InterfaceC2337141GTt
    public InterfaceC856650XcK taskFactory() {
        return null;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final C1G2H getCommonInfo() {
        C1098500eaD c1098500eaDLIZIZ;
        C20467014w5 c20467014w5LIZ;
        String pageName;
        C1G2H c1g2h = new C1G2H();
        InterfaceC2337071GTm interfaceC2337071GTm = C2337121GTr.LIZ;
        String strLIZJ = null;
        if (interfaceC2337071GTm != null) {
            c1098500eaDLIZIZ = interfaceC2337071GTm.LIZIZ();
        } else {
            c1098500eaDLIZIZ = null;
        }
        c1g2h.LIZJ(c1098500eaDLIZIZ);
        InterfaceC2337071GTm interfaceC2337071GTm2 = C2337121GTr.LIZ;
        if (interfaceC2337071GTm2 != null) {
            c20467014w5LIZ = interfaceC2337071GTm2.LIZ();
        } else {
            c20467014w5LIZ = null;
        }
        c1g2h.LIZLLL(c20467014w5LIZ);
        InterfaceC2337071GTm interfaceC2337071GTm3 = C2337121GTr.LIZ;
        if (interfaceC2337071GTm3 != null) {
            pageName = interfaceC2337071GTm3.getPageName();
        } else {
            pageName = null;
        }
        c1g2h.LJ(pageName);
        InterfaceC2337071GTm interfaceC2337071GTm4 = C2337121GTr.LIZ;
        if (interfaceC2337071GTm4 != null) {
            strLIZJ = interfaceC2337071GTm4.LIZJ();
        }
        c1g2h.LIZIZ(strLIZJ);
        return c1g2h;
    }

    @Override // X.InterfaceC2337141GTt
    public void install(int i) {
        this.sampleRate = i;
    }

    public final void setSampleRate(int i) {
        this.sampleRate = i;
    }
}
