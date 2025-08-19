package X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.13Be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20010713Be {
    public final String LIZ;
    public final InterfaceC200076139z LIZIZ;
    public final InterfaceC20011313Bk LIZJ;
    public final C13A2 LIZLLL;
    public final C13C5 LJ;
    public final C13AW LJFF;
    public final C13C6 LJI;
    public ExecutorService LJII;

    public final ExecutorService LIZ() {
        ExecutorService executorService = this.LJII;
        if (executorService != null) {
            return executorService;
        }
        C13C5 c13c5 = this.LJ;
        if (c13c5 != null) {
            c13c5.getClass();
            ExecutorService executorServiceLIZ = C20010613Bd.LIZ;
            if (executorServiceLIZ == null) {
                if (C20011713Bo.LIZIZ != null) {
                    synchronized (C20010613Bd.class) {
                        if (C20010613Bd.LIZ == null) {
                            ExecutorService executorServiceLIZ2 = C20011713Bo.LIZIZ.LIZ();
                            C20010613Bd.LIZ = executorServiceLIZ2;
                            if (executorServiceLIZ2 == null) {
                                C20010613Bd.LIZ = C20010413Bb.LIZ();
                            }
                        }
                    }
                    executorServiceLIZ = C20010613Bd.LIZ;
                } else {
                    executorServiceLIZ = C20010413Bb.LIZ();
                }
            }
            this.LJII = executorServiceLIZ;
        }
        return this.LJII;
    }

    public C20010713Be(C20010913Bg c20010913Bg) {
        String str = c20010913Bg.LIZ;
        if (str != null) {
            InterfaceC200076139z interfaceC200076139z = c20010913Bg.LIZIZ;
            if (interfaceC200076139z != null) {
                InterfaceC20011313Bk interfaceC20011313Bk = c20010913Bg.LIZJ;
                if (interfaceC20011313Bk != null) {
                    this.LIZ = str;
                    this.LIZIZ = interfaceC200076139z;
                    this.LIZJ = interfaceC20011313Bk;
                    this.LIZLLL = c20010913Bg.LIZLLL;
                    this.LJFF = c20010913Bg.LJFF;
                    this.LJII = c20010913Bg.LJII;
                    this.LJ = c20010913Bg.LJ;
                    this.LJI = c20010913Bg.LJI;
                    return;
                }
                throw new RuntimeException("must implement IConfigParser");
            }
            throw new RuntimeException("must implement IFileDownloader");
        }
        throw new RuntimeException("must specified cache path");
    }
}
