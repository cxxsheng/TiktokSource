package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.internal.http.RouteException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* renamed from: X.1A76, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A76 {
    public final C2178341A6z LIZ;
    public final C1A77 LIZIZ;
    public C1A6E LIZJ;
    public C1A75 LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public InterfaceC2178391A7e LJI;

    public final String toString() {
        return this.LIZ.toString();
    }

    public final void LIZ(IOException iOException) throws IOException {
        synchronized (this.LIZIZ) {
            C1A6E c1a6e = this.LIZJ;
            if (c1a6e != null) {
                C1A75 c1a75 = this.LIZLLL;
                if (c1a75.LJI == 0) {
                    c1a6e.LIZ(c1a75.LIZ, iOException);
                } else {
                    this.LIZJ = null;
                }
            }
        }
        LIZIZ(true, false, true);
    }

    public final void LJ(InterfaceC2178391A7e interfaceC2178391A7e) throws IOException {
        synchronized (this.LIZIZ) {
            if (interfaceC2178391A7e != null) {
                if (interfaceC2178391A7e == this.LJI) {
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("expected ");
            sb.append(this.LJI);
            sb.append(" but was ");
            sb.append(interfaceC2178391A7e);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        LIZIZ(false, false, true);
    }

    public C1A76(C1A77 c1a77, C2178341A6z c2178341A6z) {
        this.LIZIZ = c1a77;
        this.LIZ = c2178341A6z;
    }

    public final void LIZIZ(boolean z, boolean z2, boolean z3) throws IOException {
        C1A75 c1a75;
        C1A75 c1a752;
        synchronized (this.LIZIZ) {
            c1a75 = null;
            if (z3) {
                this.LJI = null;
            }
            if (z2) {
                this.LJ = true;
            }
            C1A75 c1a753 = this.LIZLLL;
            if (c1a753 != null) {
                if (z) {
                    c1a753.LJIIJ = true;
                }
                if (this.LJI == null && (this.LJ || c1a753.LJIIJ)) {
                    int size = ((ArrayList) c1a753.LJIIIZ).size();
                    for (int i = 0; i < size; i++) {
                        if (((Reference) ((ArrayList) c1a753.LJIIIZ).get(i)).get() == this) {
                            ((ArrayList) c1a753.LJIIIZ).remove(i);
                            C1A75 c1a754 = this.LIZLLL;
                            if (c1a754.LJI > 0) {
                                this.LIZJ = null;
                            }
                            if (((ArrayList) c1a754.LJIIIZ).isEmpty()) {
                                this.LIZLLL.LJIIJJI = System.nanoTime();
                                C1A79 c1a79 = C1A7B.LIZIZ;
                                C1A77 c1a77 = this.LIZIZ;
                                C1A75 c1a755 = this.LIZLLL;
                                c1a79.getClass();
                                c1a77.getClass();
                                if (!c1a755.LJIIJ && c1a77.LIZIZ != 0) {
                                    c1a77.notifyAll();
                                    c1a752 = null;
                                    this.LIZLLL = null;
                                    c1a75 = c1a752;
                                } else {
                                    ((ArrayDeque) c1a77.LJ).remove(c1a755);
                                    c1a752 = this.LIZLLL;
                                    this.LIZLLL = null;
                                    c1a75 = c1a752;
                                }
                            } else {
                                c1a752 = null;
                                this.LIZLLL = null;
                                c1a75 = c1a752;
                            }
                        }
                    }
                    throw new IllegalStateException();
                }
            }
        }
        if (c1a75 != null) {
            C1292090jcS.LIZLLL(c1a75.LIZJ);
        }
    }

    public final C1A75 LIZJ(int i, int i2, int i3, boolean z) throws Throwable {
        Socket socketCreateSocket;
        synchronized (this.LIZIZ) {
            if (!this.LJ) {
                if (this.LJI == null) {
                    if (!this.LJFF) {
                        C1A75 c1a75 = this.LIZLLL;
                        if (c1a75 != null && !c1a75.LJIIJ) {
                            return c1a75;
                        }
                        C1A75 c1a75LIZ = C1A7B.LIZIZ.LIZ(this.LIZIZ, this.LIZ, this);
                        if (c1a75LIZ != null) {
                            this.LIZLLL = c1a75LIZ;
                            return c1a75LIZ;
                        }
                        if (this.LIZJ == null) {
                            C2178341A6z c2178341A6z = this.LIZ;
                            C1A79 c1a79 = C1A7B.LIZIZ;
                            C1A77 c1a77 = this.LIZIZ;
                            c1a79.getClass();
                            this.LIZJ = new C1A6E(c2178341A6z, c1a77.LJFF);
                        }
                        C1A75 c1a752 = new C1A75(this.LIZJ.LIZIZ());
                        ((ArrayList) c1a752.LJIIIZ).add(new WeakReference(this));
                        synchronized (this.LIZIZ) {
                            C1A79 c1a792 = C1A7B.LIZIZ;
                            C1A77 c1a772 = this.LIZIZ;
                            c1a792.getClass();
                            if (((ArrayDeque) c1a772.LJ).isEmpty()) {
                                c1a772.LIZ.execute(c1a772.LIZLLL);
                            }
                            ((ArrayDeque) c1a772.LJ).add(c1a752);
                            this.LIZLLL = c1a752;
                            if (this.LJFF) {
                                throw new IOException("Canceled");
                            }
                        }
                        List<C2395101Iif> list = this.LIZ.LJFF;
                        if (c1a752.LJ == null) {
                            C1A78 c1a78 = new C1A78(list);
                            C1A70 c1a70 = c1a752.LIZ;
                            Proxy proxy = c1a70.LIZIZ;
                            C2178341A6z c2178341A6z2 = c1a70.LIZ;
                            if (c2178341A6z2.LJIIIIZZ == null && !list.contains(C2395101Iif.LJI)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("CLEARTEXT communication not supported: ");
                                sb.append(list);
                                throw new RouteException(new UnknownServiceException(StringBuilderCache.release(sb)));
                            }
                            RouteException routeException = null;
                            while (c1a752.LJ == null) {
                                try {
                                    if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.HTTP) {
                                        socketCreateSocket = new Socket(proxy);
                                    } else {
                                        socketCreateSocket = c2178341A6z2.LIZJ.createSocket();
                                    }
                                    c1a752.LIZIZ = socketCreateSocket;
                                    c1a752.LIZ(i, i2, i3, c1a78);
                                } catch (IOException e) {
                                    C1292090jcS.LIZLLL(c1a752.LIZJ);
                                    C1292090jcS.LIZLLL(c1a752.LIZIZ);
                                    c1a752.LIZJ = null;
                                    c1a752.LIZIZ = null;
                                    c1a752.LJII = null;
                                    c1a752.LJIIIIZZ = null;
                                    c1a752.LIZLLL = null;
                                    c1a752.LJ = null;
                                    if (routeException == null) {
                                        routeException = new RouteException(e);
                                    } else {
                                        routeException.addConnectException(e);
                                    }
                                    if (z) {
                                        c1a78.LIZLLL = true;
                                        if (c1a78.LIZJ) {
                                            if (!(e instanceof ProtocolException)) {
                                                if (!(e instanceof InterruptedIOException)) {
                                                    boolean z2 = e instanceof SSLHandshakeException;
                                                    if (z2 && (e.getCause() instanceof CertificateException)) {
                                                        throw routeException;
                                                    }
                                                    if (e instanceof SSLPeerUnverifiedException) {
                                                        throw routeException;
                                                    }
                                                    if (z2) {
                                                        continue;
                                                    } else if (!(e instanceof SSLProtocolException)) {
                                                        throw routeException;
                                                    }
                                                } else {
                                                    throw routeException;
                                                }
                                            } else {
                                                throw routeException;
                                            }
                                        } else {
                                            throw routeException;
                                        }
                                    } else {
                                        throw routeException;
                                    }
                                }
                            }
                            C1A79 c1a793 = C1A7B.LIZIZ;
                            C1A77 c1a773 = this.LIZIZ;
                            c1a793.getClass();
                            c1a773.LJFF.LIZ(c1a752.LIZ);
                            return c1a752;
                        }
                        throw new IllegalStateException("already connected");
                    }
                    throw new IOException("Canceled");
                }
                throw new IllegalStateException("stream != null");
            }
            throw new IllegalStateException("released");
        }
    }

    public final C1A75 LIZLLL(int i, int i2, int i3, boolean z, boolean z2) throws Throwable {
        while (true) {
            C1A75 c1a75LIZJ = LIZJ(i, i2, i3, z);
            synchronized (this.LIZIZ) {
                if (c1a75LIZJ.LJI != 0) {
                    if (!c1a75LIZJ.LIZJ.isClosed() && !c1a75LIZJ.LIZJ.isInputShutdown() && !c1a75LIZJ.LIZJ.isOutputShutdown()) {
                        if (c1a75LIZJ.LJFF != null || !z2) {
                            break;
                        }
                        try {
                            int soTimeout = c1a75LIZJ.LIZJ.getSoTimeout();
                            try {
                                c1a75LIZJ.LIZJ.setSoTimeout(1);
                                if (c1a75LIZJ.LJII.exhausted()) {
                                    c1a75LIZJ.LIZJ.setSoTimeout(soTimeout);
                                } else {
                                    c1a75LIZJ.LIZJ.setSoTimeout(soTimeout);
                                    return c1a75LIZJ;
                                }
                            } catch (Throwable th) {
                                c1a75LIZJ.LIZJ.setSoTimeout(soTimeout);
                                throw th;
                            }
                        } catch (SocketTimeoutException unused) {
                            return c1a75LIZJ;
                        } catch (IOException unused2) {
                            continue;
                        }
                    }
                    LIZIZ(true, false, true);
                } else {
                    return c1a75LIZJ;
                }
            }
        }
    }
}
