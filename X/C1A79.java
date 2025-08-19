package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1A79, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A79 extends C1A7B {
    public final C1A75 LIZ(C1A77 c1a77, C2178341A6z c2178341A6z, C1A76 c1a76) {
        int i;
        Iterator it = ((ArrayDeque) c1a77.LJ).iterator();
        while (it.hasNext()) {
            C1A75 c1a75 = (C1A75) it.next();
            int size = ((ArrayList) c1a75.LJIIIZ).size();
            C1A8G c1a8g = c1a75.LJFF;
            if (c1a8g != null) {
                synchronized (c1a8g) {
                    C1A8U c1a8u = c1a8g.n;
                    if ((c1a8u.LIZ & 16) != 0) {
                        i = c1a8u.LIZLLL[4];
                    } else {
                        i = UserPublishActiveness.INVALID_VALUE;
                    }
                }
            } else {
                i = 1;
            }
            if (size < i && c2178341A6z.equals(c1a75.LIZ.LIZ) && !c1a75.LJIIJ) {
                c1a76.getClass();
                ((ArrayList) c1a75.LJIIIZ).add(new WeakReference(c1a76));
                return c1a75;
            }
        }
        return null;
    }
}
