package X;

import com.bytedance.scalpel.bigjson.network.IJsonApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jB5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275120jB5 {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final RunnableC1275070jB0 LIZJ = new Runnable() { // from class: X.0jB0
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (!C1275120jB5.LIZ) {
                return;
            }
            C1275050jAy.LIZ.getClass();
            ArrayList arrayList = new ArrayList();
            CopyOnWriteArrayList<C1275060jAz> copyOnWriteArrayList = C1275050jAy.LJ;
            arrayList.addAll(copyOnWriteArrayList);
            copyOnWriteArrayList.clear();
            if (!arrayList.isEmpty()) {
                IJsonApi.LIZ.getClass();
                IJsonApi.Companion.LIZ(arrayList);
                C0ITO.LIZ.LIZ().postDelayed(this, 30000L);
                return;
            }
            C1275120jB5.LIZIZ = false;
        }
    };
}
