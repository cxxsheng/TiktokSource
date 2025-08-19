package X;

import com.bytedance.mira.MiraPluginEventListener;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0HqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457700HqP {
    public static volatile C457700HqP LJIIJ;
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public C458800HsB LIZLLL;
    public C0HD5 LJ;
    public final List<InterfaceC457680HqN> LJFF = Collections.emptyList();
    public final List<InterfaceC457720HqR> LJI = Collections.emptyList();
    public List<MiraPluginEventListener> LJII = Collections.emptyList();
    public List<InterfaceC459070Hsc> LJIIIIZZ = Collections.emptyList();
    public List<InterfaceC458960HsR> LJIIIZ = Collections.emptyList();

    public static C457700HqP LIZ() {
        if (LJIIJ == null) {
            synchronized (C457700HqP.class) {
                if (LJIIJ == null) {
                    LJIIJ = new C457700HqP();
                }
            }
        }
        return LJIIJ;
    }
}
