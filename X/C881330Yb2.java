package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Yb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881330Yb2 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final List<WeakReference<InterfaceC881370Yb6>> LIZ = new ArrayList();

    public final void LIZ(int i, InterfaceC873680Y9b interfaceC873680Y9b) {
        try {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                InterfaceC881370Yb6 interfaceC881370Yb6 = (InterfaceC881370Yb6) ((WeakReference) it.next()).get();
                if (interfaceC881370Yb6 == null) {
                    it.remove();
                } else {
                    interfaceC881370Yb6.LIZ(interfaceC873680Y9b);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.dy.sea139", "ocur2pla2inmaith", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
