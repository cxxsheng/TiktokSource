package X;

import androidx.core.util.Preconditions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.1A2K, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A2K implements Runnable {
    public CallbackRunnable _d_p;
    public final List<C1A2N> a;
    public final int b;

    @Override // java.lang.Runnable
    public final void run() {
        int size = ((ArrayList) this.a).size();
        int i = 0;
        if (this.b != 1) {
            while (i < size) {
                ((C1A2N) ((ArrayList) this.a).get(i)).LIZ();
                i++;
            }
        } else {
            while (i < size) {
                ((C1A2N) ((ArrayList) this.a).get(i)).LIZIZ();
                i++;
            }
        }
    }

    public C1A2K(Collection<C1A2N> collection, int i, Throwable th) {
        Preconditions.checkNotNull(collection, "initCallbacks cannot be null");
        this.a = new ArrayList(collection);
        this.b = i;
    }
}
