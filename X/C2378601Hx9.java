package X;

import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2378601Hx9 {
    public String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public List<C2378671HxG> LIZLLL;
    public Error LJ;

    public final boolean LIZ() {
        long jMin;
        C2378671HxG c2378671HxG;
        long j = this.LIZJ;
        if (j > 0) {
            jMin = Math.min(j, this.LIZIZ);
        } else {
            jMin = this.LIZIZ;
        }
        List<C2378671HxG> list = this.LIZLLL;
        if (list != null) {
            c2378671HxG = (C2378671HxG) ((ArrayList) list).get(((ArrayList) list).size() - 1);
        } else {
            c2378671HxG = null;
        }
        if (this.LJ != null) {
            return true;
        }
        if (c2378671HxG != null && this.LIZIZ > 0 && 0 + c2378671HxG.LIZ >= jMin) {
            return true;
        }
        return false;
    }

    public final long LIZIZ() {
        List<C2378671HxG> list = this.LIZLLL;
        if (list != null && ((ArrayList) list).size() > 0) {
            return ((C2378671HxG) ((ArrayList) this.LIZLLL).get(((ArrayList) r1).size() - 1)).LIZ;
        }
        return 0L;
    }

    public final void LIZJ(long j) {
        if (this.LIZLLL == null) {
            this.LIZLLL = new ArrayList();
        }
        if (((ArrayList) this.LIZLLL).size() == 0) {
            ((ArrayList) this.LIZLLL).add(new C2378671HxG());
        }
        ((ArrayList) this.LIZLLL).get(0).getClass();
        ((C2378671HxG) ((ArrayList) this.LIZLLL).get(0)).LIZ = j;
    }
}
