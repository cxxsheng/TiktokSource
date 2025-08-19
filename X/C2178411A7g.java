package X;

import com.squareup.okhttp.Cache;
import java.io.IOException;
import okio.ForwardingSink;
import okio.Sink;

/* renamed from: X.1A7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178411A7g implements InterfaceC1293980jfV {
    public final C1A7R LIZ;
    public final Sink LIZIZ;
    public boolean LIZJ;
    public final C2178461A7l LIZLLL;
    public final /* synthetic */ Cache LJ;

    public final void LIZ() throws IOException {
        synchronized (this.LJ) {
            if (this.LIZJ) {
                return;
            }
            this.LIZJ = true;
            this.LJ.writeAbortCount++;
            C1292090jcS.LIZJ(this.LIZIZ);
            try {
                this.LIZ.LIZ();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1A7l] */
    public C2178411A7g(Cache cache, final C1A7R c1a7r) {
        this.LJ = cache;
        this.LIZ = c1a7r;
        final Sink sinkLIZJ = c1a7r.LIZJ(1);
        this.LIZIZ = sinkLIZJ;
        this.LIZLLL = new ForwardingSink(sinkLIZJ) { // from class: X.1A7l
            @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                synchronized (this.b.LJ) {
                    C2178411A7g c2178411A7g = this.b;
                    if (c2178411A7g.LIZJ) {
                        return;
                    }
                    c2178411A7g.LIZJ = true;
                    c2178411A7g.LJ.writeSuccessCount++;
                    super.close();
                    c1a7r.LIZIZ();
                }
            }
        };
    }
}
