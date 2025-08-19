package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1GvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351961GvH {
    public int LIZ;
    public final InterfaceC2352011GvM LIZIZ;
    public final ArrayList<RunnableC2351951GvG> LIZJ = new ArrayList<>(32);

    public final RunnableC2351951GvG LIZ(Runnable runnable) {
        if (runnable == null) {
            return null;
        }
        Iterator<RunnableC2351951GvG> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            RunnableC2351951GvG next = it.next();
            if (next != null && next.a == runnable) {
                this.LIZJ.remove(next);
                return next;
            }
        }
        return null;
    }

    public C2351961GvH(String str, int i, C2351991GvK c2351991GvK) {
        this.LIZ = -1;
        this.LIZ = i;
        this.LIZIZ = c2351991GvK;
    }
}
