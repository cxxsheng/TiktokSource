package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.19x7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractRunnableC21747419x7<In, P> implements Runnable {
    public CallbackRunnable _d_p;
    public final In a;
    public final boolean b;
    public final int c;
    public File d;
    public final P e;
    public final CountDownLatch f = new CountDownLatch(1);
    public byte[] g;
    public Throwable h;

    public abstract void LIZ(P p, In in, OutputStream outputStream);

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        OutputStream fileOutputStream;
        File fileCreateTempFile;
        try {
            if (this.b) {
                if (this.c > 0) {
                    fileOutputStream = new ByteArrayOutputStream(this.c);
                } else {
                    fileOutputStream = new ByteArrayOutputStream(1024);
                }
            } else {
                if (C21749419xR.LIZ != null) {
                    fileCreateTempFile = C21744619wf.LIZIZ("compress", "tmp");
                } else {
                    fileCreateTempFile = File.createTempFile("compress", "tmp", null);
                }
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                this.d = fileCreateTempFile;
            }
            try {
                LIZ(this.e, this.a, fileOutputStream);
                if (fileOutputStream instanceof ByteArrayOutputStream) {
                    this.g = ((ByteArrayOutputStream) fileOutputStream).toByteArray();
                } else if (fileOutputStream instanceof C18SO) {
                    synchronized (((C18SO) fileOutputStream)) {
                    }
                    this.g = null;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    this.h = th;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                        } catch (IOException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    C21744919wi.LIZ(fileOutputStream);
                    this.f.countDown();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractRunnableC21747419x7(Object obj, int i, Object obj2, boolean z) {
        this.e = obj;
        this.a = obj2;
        this.c = i;
        this.b = z;
    }
}
