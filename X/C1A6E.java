package X;

import com.squareup.okhttp.HttpUrl;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1A6E, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A6E {
    public final C2178341A6z LIZ;
    public final C1A6F LIZIZ;
    public Proxy LIZJ;
    public List<Proxy> LIZLLL;
    public int LJ;
    public int LJI;
    public List<InetSocketAddress> LJFF = Collections.emptyList();
    public final List<C1A70> LJII = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:46:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1A70 LIZIZ() throws java.net.SocketException, java.net.UnknownHostException {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A6E.LIZIZ():X.1A70");
    }

    public final void LIZ(C1A70 c1a70, IOException iOException) {
        C2178341A6z c2178341A6z;
        ProxySelector proxySelector;
        if (c1a70.LIZIZ.type() != Proxy.Type.DIRECT && (proxySelector = (c2178341A6z = this.LIZ).LJI) != null) {
            proxySelector.connectFailed(c2178341A6z.LIZ.LJIILL(), c1a70.LIZIZ.address(), iOException);
        }
        C1A6F c1a6f = this.LIZIZ;
        synchronized (c1a6f) {
            c1a6f.LIZ.add(c1a70);
        }
    }

    public C1A6E(C2178341A6z c2178341A6z, C1A6F c1a6f) {
        this.LIZLLL = Collections.emptyList();
        this.LIZ = c2178341A6z;
        this.LIZIZ = c1a6f;
        HttpUrl httpUrl = c2178341A6z.LIZ;
        Proxy proxy = c2178341A6z.LJII;
        if (proxy != null) {
            this.LIZLLL = Collections.singletonList(proxy);
        } else {
            this.LIZLLL = new ArrayList();
            List<Proxy> listSelect = c2178341A6z.LJI.select(httpUrl.LJIILL());
            if (listSelect != null) {
                this.LIZLLL.addAll(listSelect);
            }
            this.LIZLLL.removeAll(Collections.singleton(Proxy.NO_PROXY));
            this.LIZLLL.add(Proxy.NO_PROXY);
        }
        this.LJ = 0;
    }
}
