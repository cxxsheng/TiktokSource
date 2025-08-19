package X;

import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.0zIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894850zIe implements Closeable {
    public final Object a = new Object();
    public final List<C1894870zIg> b = new ArrayList();
    public final ScheduledExecutorService c;
    public boolean d;
    public boolean e;

    public final C1894860zIf LIZ() {
        C1894860zIf c1894860zIf;
        synchronized (this.a) {
            LIZJ();
            c1894860zIf = new C1894860zIf(this);
        }
        return c1894860zIf;
    }

    public final boolean LIZIZ() {
        boolean z;
        synchronized (this.a) {
            LIZJ();
            z = this.d;
        }
        return z;
    }

    public final void LIZJ() {
        if (!this.e) {
        } else {
            throw new IllegalStateException("Object already closed");
        }
    }

    public C1894850zIe() {
        C438660H1x c438660H1x = C438660H1x.LIZLLL;
        this.c = ThreadPoolHelper.getScheduledExecutor();
    }

    public final void cancel() {
        synchronized (this.a) {
            LIZJ();
            if (this.d) {
                return;
            }
            this.d = true;
            Iterator it = new ArrayList(this.b).iterator();
            while (it.hasNext()) {
                ((C1894870zIg) it.next()).LIZ();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            if (this.e) {
                return;
            }
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                ((C1894870zIg) it.next()).close();
            }
            ((ArrayList) this.b).clear();
            this.e = true;
        }
    }

    public final String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", C1894850zIe.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(LIZIZ()));
    }

    public final void LIZLLL(C1894870zIg c1894870zIg) {
        synchronized (this.a) {
            LIZJ();
            ((ArrayList) this.b).remove(c1894870zIg);
        }
    }
}
