package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CRT, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CRT implements C1CRK {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final HashMap<String, Integer> LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ;

    @Override // X.C1CRK
    public final void LJIIIIZZ() {
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LIZIZ++;
    }

    @Override // X.C1CRK
    public final void LIZ(long j) {
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LJI += j;
    }

    @Override // X.C1CRK
    public final void LIZIZ(long j) {
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LJFF += j;
    }

    @Override // X.C1CRK
    public final void LIZJ(long j) {
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LJ += j;
    }

    @Override // X.C1CRK
    public final void LJI(long j) {
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LJII += j;
    }

    public C1CRT(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZLLL = new HashMap<>();
    }

    @Override // X.C1CRK
    public final void LJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!this.LJIIIIZZ) {
            return;
        }
        this.LIZJ++;
        if (this.LIZLLL.containsKey(from)) {
            HashMap<String, Integer> map = this.LIZLLL;
            Integer num = map.get(from);
            Intrinsics.checkNotNull(num);
            map.put(from, Integer.valueOf(num.intValue() + 1));
            return;
        }
        this.LIZLLL.put(from, 1);
    }
}
