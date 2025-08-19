package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13nR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20158613nR implements InterfaceC20158313nO, InterfaceC20158113nM {
    public C20158713nS LIZ;
    public final List<C20159213nX> LIZIZ;
    public final C20157413nF LIZJ;
    public final List<InterfaceC1280200jJH> LIZLLL;

    @Override // X.InterfaceC20158113nM
    public final void LIZ(C20158713nS c20158713nS) {
        this.LIZ = c20158713nS;
        InterfaceC1280200jJH interfaceC1280200jJH = new InterfaceC1280200jJH() { // from class: X.0jMn
            public boolean a;
            public final C1282390jMo b = new Object() { // from class: X.0jMo
            };

            /* JADX WARN: Removed duplicated region for block: B:22:0x00d1  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00e7  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
            @Override // X.InterfaceC1280200jJH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIIJ(int r14, X.C20156813n9 r15) {
                /*
                    Method dump skipped, instructions count: 497
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1282380jMn.LJJIIJ(int, X.13n9):void");
            }
        };
        Intrinsics.checkNotNull(interfaceC1280200jJH);
        LIZLLL(interfaceC1280200jJH);
    }

    public final void LIZLLL(InterfaceC1280200jJH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.LIZLLL) {
            if (!((ArrayList) this.LIZLLL).contains(listener)) {
                ((ArrayList) this.LIZLLL).add(listener);
            }
        }
    }

    @Override // X.InterfaceC20158313nO
    public final void LIZIZ(C20156813n9 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Iterator<C20159213nX> it = this.LIZIZ.iterator();
        int iLIZ = 0;
        while (it.hasNext()) {
            iLIZ |= it.next().LIZ(info);
        }
        synchronized (this.LIZLLL) {
            Iterator it2 = ((ArrayList) this.LIZLLL).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1280200jJH) it2.next()).LJJIIJ(iLIZ, info);
            }
        }
    }

    @Override // X.InterfaceC20158113nM
    public final void LIZJ(String str, C20158713nS c20158713nS) {
        this.LIZ = c20158713nS;
    }

    public C20158613nR(C20158513nQ config, C20157413nF c20157413nF) {
        Intrinsics.checkNotNullParameter(config, "config");
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZLLL = new ArrayList();
        this.LIZJ = c20157413nF;
        if (config.LJII) {
            arrayList.add(new C20159213nX() { // from class: X.13nT
                public final int LIZ;

                @Override // X.C20159213nX
                public final int LIZIZ() {
                    return this.LIZ;
                }

                {
                    InterfaceC1280200jJH.E3.getClass();
                    this.LIZ = 1;
                }

                @Override // X.C20159213nX
                public final int LIZ(C20156813n9 info) {
                    float f;
                    int i;
                    Intrinsics.checkNotNullParameter(info, "info");
                    C20158713nS c20158713nS = this.LIZIZ.LIZ;
                    if (c20158713nS != null) {
                        f = c20158713nS.LJII;
                        if (f > 0.0f) {
                            float f2 = info.LJII;
                            if (f2 > 0.0f && f2 > f) {
                                i = this.LIZ;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check cpu abnormal, now cpu speed:");
                        sb.append(info.LJII);
                        sb.append(", threshold:");
                        sb.append(f);
                        sb.append(", ret:");
                        sb.append(i);
                        C1282400jMp.LIZ(StringBuilderCache.release(sb));
                        return i;
                    }
                    f = -1.0f;
                    i = 0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("check cpu abnormal, now cpu speed:");
                    sb2.append(info.LJII);
                    sb2.append(", threshold:");
                    sb2.append(f);
                    sb2.append(", ret:");
                    sb2.append(i);
                    C1282400jMp.LIZ(StringBuilderCache.release(sb2));
                    return i;
                }
            });
        }
        if (config.LJIIIIZZ) {
            arrayList.add(new C20159213nX() { // from class: X.13nV
                public final int LIZ;

                @Override // X.C20159213nX
                public final int LIZIZ() {
                    return this.LIZ;
                }

                {
                    InterfaceC1280200jJH.E3.getClass();
                    this.LIZ = 2;
                }

                @Override // X.C20159213nX
                public final int LIZ(C20156813n9 info) {
                    float f;
                    int i;
                    Intrinsics.checkNotNullParameter(info, "info");
                    C20158713nS c20158713nS = this.LIZIZ.LIZ;
                    if (c20158713nS != null) {
                        f = c20158713nS.LJIIIIZZ;
                        if (f > 0.0f) {
                            float f2 = info.LJFF;
                            if (f2 > 0.0f && f2 > f) {
                                i = this.LIZ;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check thermal abnormal, now battery temp:");
                        sb.append(info.LJFF);
                        sb.append(", threshold:");
                        sb.append(f);
                        sb.append(", ret:");
                        sb.append(i);
                        C1282400jMp.LIZ(StringBuilderCache.release(sb));
                        return i;
                    }
                    f = -1.0f;
                    i = 0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("check thermal abnormal, now battery temp:");
                    sb2.append(info.LJFF);
                    sb2.append(", threshold:");
                    sb2.append(f);
                    sb2.append(", ret:");
                    sb2.append(i);
                    C1282400jMp.LIZ(StringBuilderCache.release(sb2));
                    return i;
                }
            });
        }
        if (config.LJIIIZ) {
            arrayList.add(new C20159213nX() { // from class: X.13nU
                public final int LIZ;

                @Override // X.C20159213nX
                public final int LIZIZ() {
                    return this.LIZ;
                }

                {
                    InterfaceC1280200jJH.E3.getClass();
                    this.LIZ = 4;
                }

                @Override // X.C20159213nX
                public final int LIZ(C20156813n9 info) {
                    float f;
                    int i;
                    Intrinsics.checkNotNullParameter(info, "info");
                    C20158713nS c20158713nS = this.LIZIZ.LIZ;
                    if (c20158713nS != null) {
                        f = c20158713nS.LJIIIZ;
                        if (f > 0.0f) {
                            float f2 = info.LIZJ;
                            if (f2 > 0.0f && f2 > f) {
                                i = this.LIZ;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("check current abnormal, now current:");
                        sb.append(info.LIZJ);
                        sb.append(", threshold:");
                        sb.append(f);
                        sb.append(", ret:");
                        sb.append(i);
                        C1282400jMp.LIZ(StringBuilderCache.release(sb));
                        return i;
                    }
                    f = -1.0f;
                    i = 0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("check current abnormal, now current:");
                    sb2.append(info.LIZJ);
                    sb2.append(", threshold:");
                    sb2.append(f);
                    sb2.append(", ret:");
                    sb2.append(i);
                    C1282400jMp.LIZ(StringBuilderCache.release(sb2));
                    return i;
                }
            });
        }
    }
}
