package X;

import android.os.Handler;
import android.os.Message;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: X.1GvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2351911GvC {
    public final Handler LIZ;
    public final HashMap<Integer, C2351961GvH> LIZIZ;
    public final C2352001GvL LIZJ;
    public final HashSet<Integer> LIZLLL = new HashSet<>();

    public abstract void LIZIZ();

    public abstract boolean LIZJ(RunnableC2351951GvG runnableC2351951GvG);

    public abstract boolean LIZLLL(RunnableC2351951GvG runnableC2351951GvG);

    public abstract void LJ(int i);

    public abstract void LJFF();

    public final Message LIZ(RunnableC2351951GvG runnableC2351951GvG) {
        int i;
        if (runnableC2351951GvG == null || (i = runnableC2351951GvG.d) == -1) {
            return null;
        }
        Message messageObtain = Message.obtain(this.LIZ, runnableC2351951GvG);
        messageObtain.what = i;
        return messageObtain;
    }

    public AbstractC2351911GvC(HandlerC2267081Dhf handlerC2267081Dhf, HashMap map, C2352001GvL c2352001GvL) {
        this.LIZ = handlerC2267081Dhf;
        this.LIZIZ = map;
        this.LIZJ = c2352001GvL;
    }
}
