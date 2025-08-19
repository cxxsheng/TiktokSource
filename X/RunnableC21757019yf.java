package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import org.nanohttpd.protocols.http.NanoHTTPD;

/* renamed from: X.19yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21757019yf implements Runnable {
    public CallbackRunnable _d_p;
    public final NanoHTTPD a;
    public final int b;
    public IOException c;
    public boolean d;

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        InetSocketAddress inetSocketAddress;
        try {
            ServerSocket myServerSocket = this.a.getMyServerSocket();
            if (this.a.hostname != null) {
                NanoHTTPD nanoHTTPD = this.a;
                inetSocketAddress = new InetSocketAddress(nanoHTTPD.hostname, nanoHTTPD.myPort);
            } else {
                inetSocketAddress = new InetSocketAddress(this.a.myPort);
            }
            myServerSocket.bind(inetSocketAddress);
            this.d = true;
            do {
                try {
                    Socket socketAccept = this.a.getMyServerSocket().accept();
                    int i = this.b;
                    if (i > 0) {
                        socketAccept.setSoTimeout(i);
                    }
                    InputStream inputStream = socketAccept.getInputStream();
                    NanoHTTPD nanoHTTPD2 = this.a;
                    ((C21419418lJ) nanoHTTPD2.asyncRunner).LIZIZ(nanoHTTPD2.createClientHandler(socketAccept, inputStream));
                } catch (IOException e) {
                    NanoHTTPD.LOG.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                }
            } while (!this.a.getMyServerSocket().isClosed());
        } catch (IOException e2) {
            this.c = e2;
        }
    }

    public RunnableC21757019yf(NanoHTTPD nanoHTTPD, int i) {
        this.a = nanoHTTPD;
        this.b = i;
    }
}
