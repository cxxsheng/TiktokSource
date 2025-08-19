package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.helper.ambient.listener.SearchAmbientListenerHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0IUV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IUV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchAmbientListenerHelper a;
    public final /* synthetic */ Function1<C0IUX, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0IUV(SearchAmbientListenerHelper searchAmbientListenerHelper, Function1<? super C0IUX, Unit> function1) {
        this.a = searchAmbientListenerHelper;
        this.b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Set<C0IUX> set = this.a.LIZ;
            Function1<C0IUX, Unit> function1 = this.b;
            Iterator<C0IUX> it = set.iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.h.amb.lis2.SearchAmbientListenerHelper$notifyAllListenersInMainThread$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
