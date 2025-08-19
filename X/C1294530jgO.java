package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0jgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294530jgO {
    public final C1294540jgP LIZ;
    public final boolean[] LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ C1294520jgN LIZLLL;

    public final void LIZ() {
        this.LIZLLL.LIZ(this, false);
    }

    public final OutputStream LIZIZ(int i) {
        final FileOutputStream fileOutputStream;
        FilterOutputStream filterOutputStream;
        if (i >= 0) {
            C1294520jgN c1294520jgN = this.LIZLLL;
            if (i < c1294520jgN.g) {
                synchronized (c1294520jgN) {
                    C1294540jgP c1294540jgP = this.LIZ;
                    if (c1294540jgP.LIZLLL == this) {
                        if (!c1294540jgP.LIZJ) {
                            this.LIZIZ[i] = true;
                        }
                        File fileLIZIZ = c1294540jgP.LIZIZ(i);
                        try {
                            fileOutputStream = new FileOutputStream(fileLIZIZ);
                        } catch (FileNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.dis4.lru.dis18", "neoutstr1", "java/io/FileNotFoundException", ProfileManager.VERSION);
                            this.LIZLLL.a.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(fileLIZIZ);
                            } catch (FileNotFoundException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.fr.bas.netx.ca.dis4.lru.dis18", "neoutstr1", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                return C1294520jgN.p;
                            }
                        }
                        filterOutputStream = new FilterOutputStream(fileOutputStream) { // from class: X.0jHG
                            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                            public final void close() throws IOException {
                                try {
                                    ((FilterOutputStream) this).out.close();
                                } catch (IOException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.fr.bas.netx.ca.dis4.lru.dis19", "clo", "java/io/IOException", ProfileManager.VERSION);
                                    this.a.LIZJ = true;
                                }
                            }

                            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
                            public final void flush() throws IOException {
                                try {
                                    ((FilterOutputStream) this).out.flush();
                                } catch (IOException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.fr.bas.netx.ca.dis4.lru.dis19", "flu", "java/io/IOException", ProfileManager.VERSION);
                                    this.a.LIZJ = true;
                                }
                            }

                            @Override // java.io.FilterOutputStream, java.io.OutputStream
                            public final void write(int i2) throws IOException {
                                try {
                                    ((FilterOutputStream) this).out.write(i2);
                                } catch (IOException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.fr.bas.netx.ca.dis4.lru.dis19", "wr", "java/io/IOException", ProfileManager.VERSION);
                                    this.a.LIZJ = true;
                                }
                            }

                            @Override // java.io.FilterOutputStream, java.io.OutputStream
                            public final void write(byte[] bArr, int i2, int i3) throws IOException {
                                try {
                                    ((FilterOutputStream) this).out.write(bArr, i2, i3);
                                } catch (IOException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.fr.bas.netx.ca.dis4.lru.dis19", "wr", "java/io/IOException", ProfileManager.VERSION);
                                    this.a.LIZJ = true;
                                }
                            }
                        };
                    } else {
                        throw new IllegalStateException();
                    }
                }
                return filterOutputStream;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index ");
        sb.append(i);
        sb.append(" to be greater than 0 and less than the maximum value count of ");
        sb.append(this.LIZLLL.g);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C1294530jgO(C1294520jgN c1294520jgN, C1294540jgP c1294540jgP) {
        boolean[] zArr;
        this.LIZLLL = c1294520jgN;
        this.LIZ = c1294540jgP;
        if (c1294540jgP.LIZJ) {
            zArr = null;
        } else {
            zArr = new boolean[c1294520jgN.g];
        }
        this.LIZIZ = zArr;
    }
}
