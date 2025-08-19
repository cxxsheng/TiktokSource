package X;

import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0OWD, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OWD implements TickListener {
    public C0OWF b;
    public final List<WeakReference<TickListener>> a = new CopyOnWriteArrayList();
    public Boolean c = Boolean.TRUE;

    public final void LIZ() {
        ((CopyOnWriteArrayList) this.a).clear();
        C0OWF c0owf = this.b;
        this.b = null;
        if (c0owf != null) {
            synchronized (c0owf) {
                c0owf.a = true;
                c0owf.b = false;
                QmiHandler.removeMessages2(c0owf.c, 1);
            }
        }
    }

    public final void LIZIZ(TickListener tickListener) {
        if (tickListener == null) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) this.a).iterator();
        while (it.hasNext()) {
            if (tickListener == ((Reference) it.next()).get()) {
                return;
            }
        }
        ((CopyOnWriteArrayList) this.a).add(new WeakReference(tickListener));
    }

    public final void LIZJ(TickListener tickListener) {
        if (tickListener == null) {
            return;
        }
        for (int i = 0; i < ((CopyOnWriteArrayList) this.a).size(); i++) {
            if (((Reference) ((CopyOnWriteArrayList) this.a).get(i)).get() == tickListener) {
                if (i >= 0) {
                    ((CopyOnWriteArrayList) this.a).remove(i);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.common.TickListener
    public final boolean onTick(long j) {
        Iterator it = ((CopyOnWriteArrayList) this.a).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            TickListener tickListener = (TickListener) reference.get();
            if (tickListener == null || !tickListener.onTick(j)) {
                ((CopyOnWriteArrayList) this.a).remove(reference);
            }
        }
        return true;
    }
}
