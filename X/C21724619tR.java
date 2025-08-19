package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.19tR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21724619tR {
    public volatile boolean LIZ;
    public final CopyOnWriteArrayList<InterfaceC21729419uD> LIZJ = new CopyOnWriteArrayList<>();
    public final C21723819tJ LIZLLL = new C21723819tJ(this);
    public final LinkedList<Activity> LIZIZ = new LinkedList<>();

    public final Activity LIZ() {
        try {
            if (this.LIZIZ.isEmpty()) {
                return null;
            }
            return this.LIZIZ.getLast();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.h.AppFrontBackHelper", "getTopActivity", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZIZ(Activity activity) {
        Iterator<InterfaceC21729419uD> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            InterfaceC21729419uD next = it.next();
            if (next != null) {
                next.onFront(activity);
            }
        }
        this.LIZ = true;
    }
}
