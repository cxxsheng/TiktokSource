package X;

import Y.ARunnableS83S0300000_27;
import com.bytedance.jarvis.base.exception.UninitializedException;
import com.bytedance.jarvis.experiencemap.config.Config;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0ioT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261100ioT {
    public final AbstractC1261110ioU LIZ;
    public volatile InterfaceC1261170ioa LIZIZ;

    public C1261100ioT(final int i) {
        Config config = C1261340ior.LJIIJ.LJII;
        if (config != null && config.getReportMode() > 0) {
            final C1261130ioW c1261130ioW = new C1261130ioW(this);
            this.LIZ = new AbstractC1261110ioU(i, c1261130ioW) { // from class: X.0ioS
                public int LIZJ;
                public final C1261580ipF[] LIZLLL;

                @Override // X.AbstractC1261110ioU
                public final C1261580ipF[] LIZIZ() {
                    synchronized (this.LIZLLL) {
                        int i2 = this.LIZJ;
                        if (i2 == 0) {
                            return null;
                        }
                        C1261580ipF[] c1261580ipFArr = new C1261580ipF[i2];
                        System.arraycopy(this.LIZLLL, 0, c1261580ipFArr, 0, i2);
                        LIZLLL(false);
                        return c1261580ipFArr;
                    }
                }

                @Override // X.AbstractC1261110ioU
                public final C1261580ipF[] LIZJ() {
                    C1261580ipF[] c1261580ipFArr;
                    synchronized (this.LIZLLL) {
                        int i2 = this.LIZ;
                        c1261580ipFArr = new C1261580ipF[i2];
                        int i3 = this.LIZJ;
                        int i4 = i2 - i3;
                        if (i4 <= 1) {
                            System.arraycopy(this.LIZLLL, 0, c1261580ipFArr, 0, i2);
                        } else {
                            System.arraycopy(this.LIZLLL, i3, c1261580ipFArr, 0, i4);
                            System.arraycopy(this.LIZLLL, 0, c1261580ipFArr, i4, this.LIZJ);
                        }
                        LIZLLL(true);
                    }
                    return c1261580ipFArr;
                }

                public final void LIZLLL(boolean z) {
                    synchronized (this.LIZLLL) {
                        if (z) {
                            Arrays.fill(this.LIZLLL, (Object) null);
                            this.LIZJ = 0;
                        } else {
                            this.LIZJ = 0;
                        }
                    }
                }

                @Override // X.AbstractC1261110ioU
                public final void LIZ(C1261580ipF c1261580ipF) {
                    C1261580ipF[] c1261580ipFArrLIZIZ;
                    Config config2;
                    synchronized (this.LIZLLL) {
                        C1261580ipF[] c1261580ipFArr = this.LIZLLL;
                        int i2 = this.LIZJ;
                        int i3 = i2 + 1;
                        this.LIZJ = i3;
                        c1261580ipFArr[i2] = c1261580ipF;
                        if (i3 >= this.LIZ) {
                            if (this.LIZIZ != null && (config2 = C1261340ior.LJIIJ.LJII) != null && config2.getReportMode() >= 2) {
                                c1261580ipFArrLIZIZ = LIZIZ();
                            } else {
                                c1261580ipFArrLIZIZ = null;
                            }
                            LIZLLL(false);
                        } else {
                            c1261580ipFArrLIZIZ = null;
                        }
                    }
                    InterfaceC1261140ioX interfaceC1261140ioX = this.LIZIZ;
                    if (interfaceC1261140ioX != null && c1261580ipFArrLIZIZ != null) {
                        C1261130ioW c1261130ioW2 = (C1261130ioW) interfaceC1261140ioX;
                        if (c1261130ioW2.LIZ.LIZIZ != null) {
                            C1261240ioh.LIZ("buffer is full, do auto report", new Object[0]);
                            InterfaceC1261170ioa interfaceC1261170ioa = c1261130ioW2.LIZ.LIZIZ;
                            List listAsList = Arrays.asList(c1261580ipFArrLIZIZ);
                            interfaceC1261170ioa.getClass();
                            InterfaceC1260370inI interfaceC1260370inI = C1260330inE.LIZ;
                            if (interfaceC1260370inI != null) {
                                C440470H8w.LIZ.execute(new ARunnableS83S0300000_27(interfaceC1260370inI, listAsList, null, 4));
                                return;
                            }
                            throw new UninitializedException("Deliver");
                        }
                    }
                }

                {
                    super(i, c1261130ioW);
                    this.LIZLLL = new C1261580ipF[i];
                }
            };
        } else {
            this.LIZ = new AbstractC1261110ioU(i) { // from class: X.0ioV
                @Override // X.AbstractC1261110ioU
                public final void LIZ(C1261580ipF c1261580ipF) {
                }

                @Override // X.AbstractC1261110ioU
                public final C1261580ipF[] LIZIZ() {
                    return null;
                }

                @Override // X.AbstractC1261110ioU
                public final C1261580ipF[] LIZJ() {
                    return null;
                }
            };
        }
    }
}
