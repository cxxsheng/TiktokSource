package X;

import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.conn.ConnectTimeoutException;

/* renamed from: X.1Bfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214841Bfb {
    public static int LIZ(InterfaceC2214851Bfc interfaceC2214851Bfc, Throwable th) {
        int i;
        if (interfaceC2214851Bfc != null) {
            interfaceC2214851Bfc.LIZIZ();
        }
        if (th instanceof ConnectTimeoutException) {
            return -13;
        }
        if (th instanceof SocketTimeoutException) {
            i = -14;
        } else {
            if (!(th instanceof SocketException)) {
                if (!(th instanceof SSLPeerUnverifiedException)) {
                    if (!(th instanceof IOException)) {
                        if (!(th instanceof SSLHandshakeException)) {
                            if (th instanceof UnknownHostException) {
                                return -16;
                            }
                            return -1;
                        }
                        return -21;
                    }
                } else {
                    return -21;
                }
            }
            i = -15;
        }
        if (interfaceC2214851Bfc == null || interfaceC2214851Bfc.LJ()) {
            return i;
        }
        return -12;
    }
}
