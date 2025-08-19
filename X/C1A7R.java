package X;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Okio;
import okio.Sink;

/* renamed from: X.1A7R, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7R {
    public final C1A7M LIZ;
    public final boolean[] LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ C1A7I LIZLLL;

    public final void LIZ() {
        synchronized (this.LIZLLL) {
            this.LIZLLL.LIZIZ(this, false);
        }
    }

    public final void LIZIZ() {
        synchronized (this.LIZLLL) {
            if (this.LIZJ) {
                this.LIZLLL.LIZIZ(this, false);
                this.LIZLLL.LJIILLIIL(this.LIZ);
            } else {
                this.LIZLLL.LIZIZ(this, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.File[]] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v4, types: [okio.Sink] */
    public final Sink LIZJ(int i) {
        final Sink sink;
        C2178541A7t c2178541A7t;
        synchronized (this.LIZLLL) {
            C1A7M c1a7m = this.LIZ;
            if (c1a7m.LJFF == this) {
                if (!c1a7m.LJ) {
                    this.LIZIZ[i] = true;
                }
                ?? Sink = c1a7m.LIZLLL[i];
                try {
                    ((C2178361A7b) this.LIZLLL.a).getClass();
                    try {
                        Sink = Okio.sink((File) Sink);
                        sink = Sink;
                    } catch (FileNotFoundException unused) {
                        Sink.getParentFile().mkdirs();
                        sink = Okio.sink((File) Sink);
                    }
                    c2178541A7t = new C2178541A7t(sink) { // from class: X.1A7s
                        @Override // X.C2178541A7t
                        public final void onException(IOException iOException) {
                            synchronized (this.b.LIZLLL) {
                                this.b.LIZJ = true;
                            }
                        }
                    };
                } catch (FileNotFoundException unused2) {
                    return C1A7I.f4555t;
                }
            } else {
                throw new IllegalStateException();
            }
        }
        return c2178541A7t;
    }

    public C1A7R(C1A7I c1a7i, C1A7M c1a7m) {
        boolean[] zArr;
        this.LIZLLL = c1a7i;
        this.LIZ = c1a7m;
        if (c1a7m.LJ) {
            zArr = null;
        } else {
            zArr = new boolean[c1a7i.h];
        }
        this.LIZIZ = zArr;
    }
}
