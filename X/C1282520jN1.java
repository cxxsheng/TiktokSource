package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282520jN1 {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final InterfaceC1282620jNB LIZLLL;
    public C1281950jM6 LJ;
    public InterfaceC1282470jMw LJFF;
    public C1282330jMi LJI;
    public InterfaceC1282470jMw LJII;
    public InterfaceC1282470jMw LJIIIIZZ;
    public InterfaceC1282470jMw LJIIIZ;
    public InterfaceC1282470jMw LJIIJ;
    public InterfaceC1282470jMw LJIIJJI;

    public final synchronized void LIZIZ() {
        LIZ(this.LJII);
    }

    public C1282520jN1(InterfaceC1282620jNB interfaceC1282620jNB) {
        this.LIZLLL = interfaceC1282620jNB;
    }

    public final void LIZ(InterfaceC1282470jMw interfaceC1282470jMw) {
        boolean z;
        if (this.LIZ && this.LIZIZ) {
            this.LJFF = interfaceC1282470jMw;
            C1282330jMi c1282330jMi = this.LJI;
            InterfaceC1282620jNB interfaceC1282620jNB = this.LIZLLL;
            if (interfaceC1282620jNB != null && interfaceC1282620jNB.isForeground()) {
                z = false;
            } else {
                z = true;
            }
            interfaceC1282470jMw.LIZIZ(c1282330jMi, z);
            if (C1284350jPy.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("change cpu exception detect state: ");
                sb.append(this.LJFF);
                C1284320jPv.LIZLLL("APM-CPU", StringBuilderCache.release(sb));
            }
        }
    }
}
