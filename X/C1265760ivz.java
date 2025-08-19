package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ivz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265760ivz {
    public static final char[] LIZIZ = {'t', 'r', 'u', 'e'};
    public static final char[] LIZJ = {'f', 'a', 'l', 's', 'e'};
    public final AbstractC1266210iwi LIZ;

    public final void LJI() {
        this.LIZ.LJFF();
    }

    public final void LIZ(char c) {
        this.LIZ.LIZ(c);
    }

    public final void LIZIZ(int i) {
        this.LIZ.LIZIZ(i);
    }

    public final void LIZJ(long j) {
        this.LIZ.LIZJ(j);
    }

    public final void LIZLLL(String str) {
        if (str != null) {
            this.LIZ.LIZLLL(str);
        }
    }

    public C1265760ivz(final String str) {
        AbstractC1266210iwi c1266250iwm;
        try {
            c1266250iwm = new C1266250iwm(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.t.StringDumper", "createDumper", "java/lang/Throwable", ProfileManager.VERSION);
            c1266250iwm = new AbstractC1266210iwi(str) { // from class: X.0iwk
                @Override // X.AbstractC1266210iwi
                public final void LJFF() {
                    this.LIZ.release();
                }

                @Override // X.AbstractC1266210iwi
                public final void LIZIZ(int i) {
                    this.LIZ.LIZ(i);
                }

                @Override // X.AbstractC1266210iwi
                public final void LIZJ(long j) {
                    this.LIZ.LIZIZ(j);
                }

                @Override // X.AbstractC1266210iwi
                public final void LIZLLL(String str2) {
                    this.LIZ.LIZLLL(str2);
                }

                @Override // X.AbstractC1266210iwi
                public final void LJ(char[] cArr) {
                    this.LIZ.LIZJ(cArr, cArr.length);
                }

                @Override // X.AbstractC1266210iwi
                public final void LIZ(char c) {
                    this.LIZ.LIZLLL(String.valueOf(c));
                }

                {
                    InterfaceC1266420ix3 c1266240iwl;
                    long jLJJJLZIJ = NativeBridge.LJJJLZIJ(0, str);
                    if (jLJJJLZIJ != 0) {
                        c1266240iwl = new C1266220iwj(jLJJJLZIJ);
                    } else {
                        c1266240iwl = new C1266240iwl(str);
                    }
                    this.LIZ = c1266240iwl;
                }
            };
        }
        this.LIZ = c1266250iwm;
    }

    public final void LJFF(boolean z) {
        if (z) {
            this.LIZ.LJ(LIZIZ);
        } else {
            this.LIZ.LJ(LIZJ);
        }
    }

    public final void LJ(Throwable th) {
        LIZLLL(th.getClass().getName());
        String localizedMessage = th.getLocalizedMessage();
        if (localizedMessage != null) {
            this.LIZ.LIZ(':');
            this.LIZ.LIZ(' ');
            LIZLLL(localizedMessage);
        }
    }
}
