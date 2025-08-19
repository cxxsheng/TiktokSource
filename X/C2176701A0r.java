package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1A0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2176701A0r {
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final String LIZIZ;
    public volatile C2176711A0s LIZJ;
    public final C2176741A0v LIZLLL;

    public final synchronized void LIZ() {
        if (this.LIZ.decrementAndGet() <= 0) {
            this.LIZJ = null;
        }
    }

    public C2176701A0r(String str, C2176741A0v c2176741A0v) {
        str.getClass();
        this.LIZIZ = str;
        c2176741A0v.getClass();
        this.LIZLLL = c2176741A0v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(C2176691A0q c2176691A0q, Socket socket) {
        C2176711A0s c2176711A0s;
        synchronized (this) {
            if (this.LIZJ == null) {
                String str = this.LIZIZ;
                C2176741A0v c2176741A0v = this.LIZLLL;
                final C2176721A0t c2176721A0t = new C2176721A0t(str, c2176741A0v.LIZ, c2176741A0v.LIZIZ);
                c2176711A0s = new Object(c2176721A0t) { // from class: X.1A0s
                    public final C2176721A0t LIZ;

                    {
                        this.LIZ = c2176721A0t;
                    }

                    public final void LIZ(C2176691A0q c2176691A0q2, Socket socket2) throws IOException {
                        String str2;
                        boolean z;
                        long j;
                        boolean z2;
                        String str3;
                        String str4;
                        String str5;
                        String str6;
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket2.getOutputStream());
                        C2176721A0t c2176721A0t2 = this.LIZ;
                        synchronized (c2176721A0t2) {
                            if (TextUtils.isEmpty(c2176721A0t2.LIZIZ.LIZJ)) {
                                c2176721A0t2.LIZIZ();
                            }
                            str2 = c2176721A0t2.LIZIZ.LIZJ;
                        }
                        boolean z3 = !TextUtils.isEmpty(str2);
                        long jLIZJ = this.LIZ.LIZJ();
                        if (jLIZJ >= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean z4 = c2176691A0q2.LIZJ;
                        if (z4) {
                            j = jLIZJ - c2176691A0q2.LIZIZ;
                        } else {
                            j = jLIZJ;
                        }
                        if (z && z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        if (c2176691A0q2.LIZJ) {
                            str3 = "HTTP/1.1 206 PARTIAL CONTENT\n";
                        } else {
                            str3 = "HTTP/1.1 200 OK\n";
                        }
                        sb.append(str3);
                        sb.append("Accept-Ranges: bytes\n");
                        if (z) {
                            str4 = String.format(Locale.US, "Content-Length: %d\n", Long.valueOf(j));
                        } else {
                            str4 = "";
                        }
                        sb.append(str4);
                        if (z2) {
                            str5 = String.format(Locale.US, "Content-Range: bytes %d-%d/%d\n", Long.valueOf(c2176691A0q2.LIZIZ), Long.valueOf(jLIZJ - 1), Long.valueOf(jLIZJ));
                        } else {
                            str5 = "";
                        }
                        sb.append(str5);
                        if (z3) {
                            str6 = String.format(Locale.US, "Content-Type: %s\n", str2);
                        } else {
                            str6 = "";
                        }
                        sb.append(str6);
                        sb.append("\n");
                        bufferedOutputStream.write(StringBuilderCache.release(sb).getBytes("UTF-8"));
                        long j2 = c2176691A0q2.LIZIZ;
                        C2176721A0t c2176721A0t3 = new C2176721A0t(this.LIZ);
                        try {
                            c2176721A0t3.LIZLLL((int) j2);
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int iLJFF = c2176721A0t3.LJFF(bArr);
                                if (iLJFF != -1) {
                                    bufferedOutputStream.write(bArr, 0, iLJFF);
                                } else {
                                    bufferedOutputStream.flush();
                                    return;
                                }
                            }
                        } finally {
                            c2176721A0t3.LIZ();
                        }
                    }
                };
            } else {
                c2176711A0s = this.LIZJ;
            }
            this.LIZJ = c2176711A0s;
        }
        try {
            this.LIZ.incrementAndGet();
            LIZ(c2176691A0q, socket);
        } finally {
            LIZ();
        }
    }
}
