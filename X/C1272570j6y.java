package X;

import android.os.Debug;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0j6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272570j6y {
    public static C1272570j6y LIZIZ;
    public final ArrayList<InterfaceC1272590j70> LIZ = new ArrayList<>();

    public static C1272570j6y LIZ() {
        if (LIZIZ == null) {
            synchronized (C1272570j6y.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1272570j6y();
                }
            }
        }
        return LIZIZ;
    }

    public final synchronized void LIZIZ() {
        if (this.LIZ.isEmpty()) {
            return;
        }
        LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.0j6z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
                long nativeHeapSize = Debug.getNativeHeapSize();
                Debug.getPss();
                float fFreeMemory = ((Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) * 1.0f) / Runtime.getRuntime().totalMemory();
                Iterator<InterfaceC1272590j70> it = this.a.LIZ.iterator();
                while (it.hasNext()) {
                    InterfaceC1272590j70 next = it.next();
                    if (next != null) {
                        next.LJIJI(jFreeMemory, fFreeMemory, nativeHeapSize);
                    }
                }
            }
        });
    }
}
