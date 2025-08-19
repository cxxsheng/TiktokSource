package X;

import android.os.Message;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1GvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2351931GvE extends AbstractC2351911GvC {
    public int LJ;
    public final long LJFF;

    @Override // X.AbstractC2351911GvC
    public final void LIZIZ() {
        this.LJ = -1;
        LJI();
    }

    @Override // X.AbstractC2351911GvC
    public final void LJFF() {
        this.LJ = -1;
        LJI();
    }

    public final void LJI() {
        RunnableC2351951GvG runnableC2351951GvG;
        if (this.LJ != -1) {
            return;
        }
        RunnableC2351951GvG runnableC2351951GvG2 = null;
        for (Map.Entry<Integer, C2351961GvH> entry : this.LIZIZ.entrySet()) {
            if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                if (!this.LIZLLL.contains(Integer.valueOf(entry.getKey().intValue()))) {
                    C2351961GvH value = entry.getValue();
                    if (value.LIZJ.size() > 0 && (runnableC2351951GvG = value.LIZJ.get(0)) != null && (runnableC2351951GvG2 == null || runnableC2351951GvG2.c > runnableC2351951GvG.c)) {
                        runnableC2351951GvG2 = runnableC2351951GvG;
                    }
                }
            }
        }
        LJII(runnableC2351951GvG2);
    }

    @Override // X.AbstractC2351911GvC
    public final void LJ(int i) {
        LJI();
    }

    @Override // X.AbstractC2351911GvC
    public final boolean LIZJ(RunnableC2351951GvG runnableC2351951GvG) {
        LJI();
        return true;
    }

    @Override // X.AbstractC2351911GvC
    public final boolean LIZLLL(RunnableC2351951GvG runnableC2351951GvG) {
        if (this.LJ == runnableC2351951GvG.hashCode()) {
            this.LJ = -1;
            LJI();
            return true;
        }
        return true;
    }

    public void LJII(RunnableC2351951GvG runnableC2351951GvG) {
        Message messageLIZ;
        if (runnableC2351951GvG != null && (messageLIZ = LIZ(runnableC2351951GvG)) != null) {
            getClass();
            this.LJ = runnableC2351951GvG.hashCode();
            this.LIZ.sendMessageAtTime(messageLIZ, runnableC2351951GvG.c + this.LJFF);
        }
    }

    public C2351931GvE(HandlerC2267081Dhf handlerC2267081Dhf, HashMap map, C2352001GvL c2352001GvL, long j) {
        super(handlerC2267081Dhf, map, c2352001GvL);
        this.LJ = -1;
        this.LJFF = j <= 0 ? 0L : j;
    }
}
