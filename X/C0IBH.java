package X;

import android.os.Looper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IBH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IBH {
    public final Object LIZ = new Object();
    public final Object LIZIZ = new Object();
    public final ConcurrentHashMap<Type, C0IBJ> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<C0IBK, Object> LIZLLL = new ConcurrentHashMap<>();
    public String LJ = null;

    public final void LIZJ(Object obj) {
        if (obj == null) {
            return;
        }
        synchronized (this.LIZ) {
            Iterator<C0IBK> it = this.LIZLLL.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C0IBK next = it.next();
                if (next.LIZ == obj) {
                    LIZJ(next);
                    this.LIZLLL.remove(next);
                    break;
                }
            }
        }
    }

    public final <Event> void LIZ(final Event event) {
        C0IBJ c0ibj;
        if (Looper.myLooper() != C442550HGw.LIZLLL(this.LJ)) {
            C442550HGw.LJ(new Runnable() { // from class: X.0IBT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZ(event);
                }
            }, this.LJ);
            return;
        }
        synchronized (this.LIZ) {
            c0ibj = this.LIZJ.get(event.getClass());
            if (c0ibj == null) {
                c0ibj = new C0IBJ();
                this.LIZJ.put(event.getClass(), c0ibj);
            }
        }
        c0ibj.LIZ = event;
        for (C0IBZ c0ibz : c0ibj.LIZIZ.keySet()) {
            if (c0ibz != null) {
                c0ibz.onCall(event);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <EVENT> void LIZIZ(boolean z, final C0IBZ<EVENT> c0ibz) {
        final Object obj;
        Type type = ((ParameterizedType) c0ibz.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0];
        synchronized (this.LIZ) {
            final C0IBJ c0ibj = this.LIZJ.get(type);
            if (c0ibj == null) {
                c0ibj = new C0IBJ();
                this.LIZJ.put(type, c0ibj);
            }
            c0ibj.LIZIZ.put(c0ibz, this.LIZIZ);
            this.LIZLLL.put((C0IBK) c0ibz, this.LIZIZ);
            if (z && (obj = c0ibj.LIZ) != null) {
                C442550HGw.LJ(new Runnable() { // from class: X.0IBI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<C0IBZ> it = c0ibj.LIZIZ.keySet().iterator();
                        while (it.hasNext()) {
                            if (c0ibz == it.next()) {
                                c0ibz.onCall(obj);
                                return;
                            }
                        }
                    }
                }, this.LJ);
            }
        }
    }
}
