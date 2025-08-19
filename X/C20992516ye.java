package X;

import java.util.HashMap;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.16ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20992516ye {
    public static final /* synthetic */ int LIZJ = 0;
    public final InterfaceC20901816k1 LIZ;
    public final HashMap<Integer, InterfaceC20993316ym> LIZIZ;

    public final C0P9U LIZIZ(int i) {
        InterfaceC20993316ym interfaceC20993316ym = this.LIZIZ.get(Integer.valueOf(i));
        if (interfaceC20993316ym != null) {
            return interfaceC20993316ym.LIZ();
        }
        return new C0P9U(0, 0, 0);
    }

    public C20992516ye(final C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
        HashMap<Integer, InterfaceC20993316ym> map = new HashMap<>();
        this.LIZIZ = map;
        map.put(1, new InterfaceC20993316ym(c20900616jp) { // from class: X.16yg
            public final InterfaceC20901816k1 LIZ;

            @Override // X.InterfaceC20993316ym
            public final C0P9U LIZ() {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 != null && interfaceC20901816k1.D0() != null) {
                    return C20992216yb.LIZJ(1);
                }
                return new C0P9U(0, 0, 0);
            }

            @Override // X.InterfaceC20993316ym
            public final InterfaceC20993016yj LIZIZ() {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 == null || interfaceC20901816k1.D0() == null) {
                    return null;
                }
                return C20992216yb.LIZIZ(1);
            }

            {
                this.LIZ = c20900616jp;
            }

            @Override // X.InterfaceC20993316ym
            public final C0P9U LIZJ(int i, int i2) {
                C20992216yb c20992216ybD0;
                HashMap map2;
                C0P9U c0p9u;
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                Object objLIZLLL = null;
                if (interfaceC20901816k1 != null) {
                    c20992216ybD0 = interfaceC20901816k1.D0();
                } else {
                    c20992216ybD0 = null;
                }
                if (c20992216ybD0 != null) {
                    objLIZLLL = C20992216yb.LIZLLL(1);
                }
                if ((objLIZLLL instanceof HashMap) && (map2 = (HashMap) objLIZLLL) != null && (c0p9u = (C0P9U) map2.get(Integer.valueOf(i))) != null) {
                    return c0p9u;
                }
                int iLIZ = C20992316yc.LIZ.LIZ();
                if (i2 == 2) {
                    if (i != 0) {
                        if (i != 1) {
                            return new C0P9U(0, 0, 0);
                        }
                        return new C0P9U(0, iLIZ, 0);
                    }
                    return new C0P9U(0, -iLIZ, 0);
                }
                return new C0P9U(0, 0, 0);
            }
        });
        map.put(2, new InterfaceC20993316ym(c20900616jp) { // from class: X.16yf
            public final InterfaceC20901816k1 LIZ;

            @Override // X.InterfaceC20993316ym
            public final C0P9U LIZ() {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 != null && interfaceC20901816k1.D0() != null) {
                    return C20992216yb.LIZJ(2);
                }
                return new C0P9U(0, 0, 0);
            }

            @Override // X.InterfaceC20993316ym
            public final InterfaceC20993016yj LIZIZ() {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 == null || interfaceC20901816k1.D0() == null) {
                    return null;
                }
                return C20992216yb.LIZIZ(2);
            }

            {
                this.LIZ = c20900616jp;
            }

            @Override // X.InterfaceC20993316ym
            public final C0P9U LIZJ(int i, int i2) {
                C20992216yb c20992216ybD0;
                HashMap map2;
                HashMap map3;
                C0P9U c0p9u;
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                Object objLIZLLL = null;
                if (interfaceC20901816k1 != null) {
                    c20992216ybD0 = interfaceC20901816k1.D0();
                } else {
                    c20992216ybD0 = null;
                }
                if (c20992216ybD0 != null) {
                    objLIZLLL = C20992216yb.LIZLLL(2);
                }
                if ((objLIZLLL instanceof HashMap) && (map2 = (HashMap) objLIZLLL) != null && (map3 = (HashMap) map2.get(Integer.valueOf(i2))) != null && (c0p9u = (C0P9U) map3.get(Integer.valueOf(i))) != null) {
                    return c0p9u;
                }
                int iLIZ = C20992316yc.LIZ.LIZ();
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            return new C0P9U(0, 0, 0);
                        }
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        return new C0P9U(0, 0, 0);
                                    }
                                    int i3 = -iLIZ;
                                    return new C0P9U(i3, i3, 0);
                                }
                                return new C0P9U(-iLIZ, iLIZ, 0);
                            }
                            return new C0P9U(iLIZ, iLIZ, 0);
                        }
                        return new C0P9U(iLIZ, -iLIZ, 0);
                    }
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                return new C0P9U(0, iLIZ, 0);
                            }
                            return new C0P9U((-iLIZ) / 2, iLIZ, 0);
                        }
                        return new C0P9U(iLIZ / 2, iLIZ, 0);
                    }
                    return new C0P9U(0, -iLIZ, 0);
                }
                if (i != 0) {
                    if (i != 1) {
                        return new C0P9U(0, 0, 0);
                    }
                    return new C0P9U(0, iLIZ, 0);
                }
                return new C0P9U(0, -iLIZ, 0);
            }
        });
        map.put(3, new InterfaceC20993316ym(c20900616jp) { // from class: X.16yd
            public final InterfaceC20901816k1 LIZ;

            @Override // X.InterfaceC20993316ym
            public final C0P9U LIZ() {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 != null && interfaceC20901816k1.D0() != null) {
                    return C20992216yb.LIZJ(3);
                }
                return new C0P9U(0, 0, 0);
            }

            @Override // X.InterfaceC20993316ym
            public final InterfaceC20993016yj LIZIZ() {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 == null || interfaceC20901816k1.D0() == null) {
                    return null;
                }
                return C20992216yb.LIZIZ(3);
            }

            {
                this.LIZ = c20900616jp;
            }

            @Override // X.InterfaceC20993316ym
            public final C0P9U LIZJ(int i, int i2) {
                C20992216yb c20992216ybD0;
                HashMap map2;
                C0P9U c0p9u;
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                Object objLIZLLL = null;
                if (interfaceC20901816k1 != null) {
                    c20992216ybD0 = interfaceC20901816k1.D0();
                } else {
                    c20992216ybD0 = null;
                }
                if (c20992216ybD0 != null) {
                    objLIZLLL = C20992216yb.LIZLLL(3);
                }
                if ((objLIZLLL instanceof HashMap) && (map2 = (HashMap) objLIZLLL) != null && (c0p9u = (C0P9U) map2.get(Integer.valueOf(i))) != null) {
                    return c0p9u;
                }
                int iLIZ = C20992316yc.LIZ.LIZ();
                if (i2 == 4) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    return new C0P9U(0, 0, 0);
                                }
                                return new C0P9U(-iLIZ, iLIZ, 0);
                            }
                            return new C0P9U(0, iLIZ, 0);
                        }
                        return new C0P9U(iLIZ, iLIZ, 0);
                    }
                    return new C0P9U(0, -iLIZ, 0);
                }
                return new C0P9U(0, 0, 0);
            }
        });
        map.put(4, new InterfaceC20993316ym(c20900616jp) { // from class: X.16yh
            public final InterfaceC20901816k1 LIZ;

            @Override // X.InterfaceC20993316ym
            public final C0P9U LIZ() {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 != null && interfaceC20901816k1.D0() != null) {
                    return C20992216yb.LIZJ(4);
                }
                return new C0P9U(0, 0, 0);
            }

            @Override // X.InterfaceC20993316ym
            public final InterfaceC20993016yj LIZIZ() {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 == null || interfaceC20901816k1.D0() == null) {
                    return null;
                }
                return C20992216yb.LIZIZ(4);
            }

            {
                this.LIZ = c20900616jp;
            }

            @Override // X.InterfaceC20993316ym
            public final C0P9U LIZJ(int i, int i2) {
                C20992216yb c20992216ybD0;
                HashMap map2;
                C0P9U c0p9u;
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                Object objLIZLLL = null;
                if (interfaceC20901816k1 != null) {
                    c20992216ybD0 = interfaceC20901816k1.D0();
                } else {
                    c20992216ybD0 = null;
                }
                if (c20992216ybD0 != null) {
                    objLIZLLL = C20992216yb.LIZLLL(4);
                }
                if ((objLIZLLL instanceof HashMap) && (map2 = (HashMap) objLIZLLL) != null && (c0p9u = (C0P9U) map2.get(Integer.valueOf(i))) != null) {
                    return c0p9u;
                }
                int iLIZ = C20992316yc.LIZ.LIZ();
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        return new C0P9U(0, 0, 0);
                                    }
                                    return new C0P9U((-iLIZ) / 2, iLIZ * 2, 0);
                                }
                                return new C0P9U((-iLIZ) / 2, iLIZ, 0);
                            }
                            int i3 = -iLIZ;
                            return new C0P9U(i3, i3, 0);
                        }
                        return new C0P9U(-iLIZ, -(iLIZ * 2), 0);
                    }
                    return new C0P9U(iLIZ / 2, iLIZ, 0);
                }
                return new C0P9U(iLIZ, -iLIZ, 0);
            }
        });
    }

    public final InterfaceC20993016yj LIZ(int i) {
        InterfaceC20993316ym interfaceC20993316ym = this.LIZIZ.get(Integer.valueOf(i));
        if (interfaceC20993316ym != null) {
            return interfaceC20993316ym.LIZIZ();
        }
        Object obj = null;
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC20993016yj.class), null);
        if (!(objLIZJ instanceof InterfaceC20993016yj)) {
            objLIZJ = null;
        }
        InterfaceC20993016yj interfaceC20993016yj = (InterfaceC20993016yj) objLIZJ;
        if (interfaceC20993016yj == null) {
            return null;
        }
        Object objLIZJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7I.class), new C0P6R(1.0f, 0.0f, 0.0f));
        if (!(objLIZJ2 instanceof C0P7I)) {
            objLIZJ2 = null;
        }
        interfaceC20993016yj.LLLFFI((C0P7I) objLIZJ2);
        Object objLIZJ3 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7I.class), new C0P6R(0.0f, 1.0f, 0.0f));
        if (!(objLIZJ3 instanceof C0P7I)) {
            objLIZJ3 = null;
        }
        interfaceC20993016yj.LJJIJIIJI((C0P7I) objLIZJ3);
        Object objLIZJ4 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7I.class), new C0P6R(0.0f, 0.0f, 1.0f));
        if (objLIZJ4 instanceof C0P7I) {
            obj = objLIZJ4;
        }
        interfaceC20993016yj.LLLF((C0P7I) obj);
        return interfaceC20993016yj;
    }

    public final C0P9U LIZJ(int i, int i2, int i3) {
        InterfaceC20993316ym interfaceC20993316ym = this.LIZIZ.get(Integer.valueOf(i));
        if (interfaceC20993316ym != null) {
            return interfaceC20993316ym.LIZJ(i2, i3);
        }
        return new C0P9U(0, 0, 0);
    }
}
