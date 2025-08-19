package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Fjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319461Fjx {
    public static C2319461Fjx LJ;
    public int LIZ;
    public boolean LIZIZ = true;
    public final List<InterfaceC2319481Fjz> LIZJ = new ArrayList();
    public boolean LIZLLL = false;

    public static C2319461Fjx LIZ() {
        if (LJ == null) {
            synchronized (C2319461Fjx.class) {
                if (LJ == null) {
                    LJ = new C2319461Fjx();
                }
            }
        }
        return LJ;
    }
}
