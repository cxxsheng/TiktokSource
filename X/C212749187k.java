package X;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

/* renamed from: X.187k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212749187k implements Closeable {
    public static final InterfaceC212753187o d;
    public final InterfaceC212753187o a;
    public final Deque<Closeable> b = new ArrayDeque(4);
    public Throwable c;

    static {
        InterfaceC212753187o interfaceC212753187o;
        if (C212750187l.LIZIZ != null) {
            interfaceC212753187o = C212750187l.LIZ;
        } else {
            interfaceC212753187o = C212751187m.LIZ;
        }
        d = interfaceC212753187o;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Throwable th = this.c;
        while (!((ArrayDeque) this.b).isEmpty()) {
            Closeable closeable = (Closeable) ((ArrayDeque) this.b).removeFirst();
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.a.LIZ(closeable, th, th2);
                }
            }
        }
        if (this.c == null && th != null) {
            Throwables.propagateIfPossible(th, IOException.class);
            throw new AssertionError(th);
        }
    }

    public C212749187k(InterfaceC212753187o interfaceC212753187o) {
        Preconditions.checkNotNull(interfaceC212753187o);
        this.a = interfaceC212753187o;
    }
}
