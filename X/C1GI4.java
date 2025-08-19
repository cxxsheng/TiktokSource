package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.1GI4, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1GI4 extends C1GIA {
    public final Collection<String> LIZJ;

    public abstract boolean LJI(String str, String str2);

    public C1GI4(Collection<String> collection) {
        this.LIZJ = collection;
    }

    @Override // X.C1GIA
    public final boolean LIZIZ(C1GI8 c1gi8) {
        if (super.LIZIZ(c1gi8) && c1gi8.LIZ(this).LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.C1GIA
    public final void LJ(C1GI8 c1gi8, C1GIA c1gia) {
        c1gi8.LIZ(this).LIZ = true;
        C1GI6 c1gi6LIZ = c1gi8.LIZ(this);
        try {
            String str = (String) c1gia.LIZLLL(c1gi8);
            Iterator<String> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                if (LJI(str, it.next())) {
                    c1gi6LIZ.LIZIZ = true;
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rul3.fff.nod.StringOperationGraphNode", "onVisit", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
