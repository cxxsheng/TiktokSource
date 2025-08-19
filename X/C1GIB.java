package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;

/* renamed from: X.1GIB, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GIB extends C1GIA {
    public final C21285418Bl LIZJ = new C21285418Bl();

    @Override // X.C1GIA
    public final void LIZJ(C1GI8 c1gi8) {
        if (!LIZIZ(c1gi8)) {
            return;
        }
        try {
            String str = (String) c1gi8.LJI.LIZLLL(c1gi8);
            if (str == null) {
                return;
            }
            String[] strArrSplit = str.split("/");
            C21285418Bl c21285418Bl = this.LIZJ;
            for (int i = 0; i < strArrSplit.length; i++) {
                if (!c21285418Bl.LIZIZ.isEmpty()) {
                    Iterator<C1GI3> it = c21285418Bl.LIZIZ.iterator();
                    while (it.hasNext()) {
                        C1GI3 next = it.next();
                        next.LJ(c1gi8, c1gi8.LJI);
                        next.LIZJ(c1gi8);
                    }
                }
                if (c21285418Bl.LIZ.containsKey(strArrSplit[i])) {
                    c21285418Bl = c21285418Bl.LIZ.get(strArrSplit[i]);
                } else {
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rul3.fff.nod.TrieGraphNode", "doTraversal", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1GIA
    public final void LJ(C1GI8 c1gi8, C1GIA c1gia) {
        c1gi8.LIZ(this).LIZ = true;
        c1gi8.LJI = c1gia;
    }
}
