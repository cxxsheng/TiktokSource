package X;

/* renamed from: X.0Pk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657600Pk3 {
    public C657610Pk4 LIZ;
    public final /* synthetic */ C657580Pk1 LIZIZ;

    public C657600Pk3(C657580Pk1 c657580Pk1) {
        this.LIZIZ = c657580Pk1;
    }

    public final void LIZ(long j, Object obj) {
        C657580Pk1 c657580Pk1 = this.LIZIZ;
        C657610Pk4 c657610Pk4 = c657580Pk1.LJI;
        if (c657610Pk4 == null) {
            c657610Pk4 = new C657610Pk4();
        } else {
            c657580Pk1.LJI = c657610Pk4.LIZ;
            c657610Pk4.LIZ = null;
        }
        c657610Pk4.LIZIZ = j;
        c657610Pk4.LIZJ = obj;
        c657610Pk4.LIZLLL = null;
        C657610Pk4 c657610Pk42 = this.LIZ;
        if (c657610Pk42 == null) {
            this.LIZ = c657610Pk4;
            return;
        }
        if (j < c657610Pk42.LIZIZ) {
            c657610Pk4.LIZ = c657610Pk42;
            this.LIZ = c657610Pk4;
            return;
        }
        while (true) {
            C657610Pk4 c657610Pk43 = c657610Pk42.LIZ;
            if (c657610Pk43 == null) {
                break;
            }
            if (j < c657610Pk43.LIZIZ) {
                c657610Pk4.LIZ = c657610Pk43;
                break;
            }
            c657610Pk42 = c657610Pk43;
        }
        c657610Pk42.LIZ = c657610Pk4;
    }
}
