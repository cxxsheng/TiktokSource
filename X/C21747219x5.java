package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* renamed from: X.19x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21747219x5<T> extends AbstractC21747619x9<AbstractC21746619wz, C21748119xE<T>> {
    public C21748719xK LJ;

    public C21747219x5(List<C21748119xE<T>> list, long j, ExecutorService executorService) {
        super(list, j, executorService);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(AbstractC21746619wz abstractC21746619wz, C21714619rp c21714619rp, C21748719xK c21748719xK) throws Throwable {
        InputStream inputStreamOpenStream;
        this.LJ = c21748719xK;
        C21740719w2 c21740719w2 = new C21740719w2(c21714619rp);
        LIZIZ(this.LIZ, abstractC21746619wz, this.LIZLLL);
        while (!this.LIZLLL.isEmpty()) {
            InterfaceC21748419xH interfaceC21748419xH = (InterfaceC21748419xH) ((LinkedList) this.LIZLLL).poll();
            try {
                if (interfaceC21748419xH.getMetaData() == null) {
                    inputStreamOpenStream = interfaceC21748419xH.openStream();
                    try {
                        AbstractC21747619x9.LIZ(inputStreamOpenStream, c21740719w2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parallel uncompress write copy stream");
                        sb.append(interfaceC21748419xH.getLength());
                        StringBuilderCache.release(sb);
                    } catch (Throwable th) {
                        th = th;
                        C21744919wi.LIZ(inputStreamOpenStream);
                        if (interfaceC21748419xH != null) {
                            interfaceC21748419xH.destroy();
                        }
                        throw th;
                    }
                } else {
                    inputStreamOpenStream = interfaceC21748419xH.openStream();
                    AbstractC21747619x9.LIZ(inputStreamOpenStream, c21740719w2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parallel uncompress write uncompress stream");
                    sb2.append(interfaceC21748419xH.getLength());
                    StringBuilderCache.release(sb2);
                }
                C21744919wi.LIZ(inputStreamOpenStream);
                interfaceC21748419xH.destroy();
            } catch (Throwable th2) {
                th = th2;
                inputStreamOpenStream = null;
            }
        }
        c21740719w2.flush();
    }

    public final void LIZIZ(List<C21748119xE<T>> list, AbstractC21746619wz abstractC21746619wz, Queue<InterfaceC21748419xH<C21748119xE<T>>> queue) {
        final boolean z;
        if (list != null) {
            long jLIZIZ = 0;
            for (final C21748119xE<T> c21748119xE : list) {
                long jLIZIZ2 = c21748119xE.LIZIZ() - jLIZIZ;
                if (jLIZIZ2 > 0) {
                    final C21746419wx c21746419wxLJ = abstractC21746619wz.LJ(jLIZIZ, jLIZIZ2);
                    ((LinkedList) queue).offer(new InterfaceC21748419xH(c21746419wxLJ) { // from class: X.19xF
                        public final AbstractC21746619wz LIZ;
                        public InputStream LIZIZ;

                        @Override // X.InterfaceC21748419xH
                        public final Object getMetaData() {
                            return null;
                        }

                        @Override // X.InterfaceC21748419xH
                        public final AbstractC21746619wz LIZ() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC21748419xH
                        public final long getLength() {
                            return this.LIZ.LIZIZ();
                        }

                        @Override // X.InterfaceC21748419xH
                        public final void destroy() throws IOException {
                            C21744919wi.LIZ(this.LIZIZ);
                            C21744919wi.LIZ(this.LIZ);
                        }

                        @Override // X.InterfaceC21748419xH
                        public final InputStream openStream() {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.LIZ.LIZJ());
                            this.LIZIZ = bufferedInputStream;
                            return bufferedInputStream;
                        }

                        {
                            this.LIZ = c21746419wxLJ;
                        }
                    });
                    this.LJ.getClass();
                }
                long jLIZ = c21748119xE.LIZ();
                long j = this.LIZIZ;
                if (j >= jLIZ && jLIZ <= 2147483647L) {
                    this.LIZIZ = j - jLIZ;
                    z = true;
                } else {
                    z = false;
                }
                final C21746419wx c21746419wxLJ2 = abstractC21746619wz.LJ(c21748119xE.LIZIZ(), c21748119xE.LIZ());
                AbstractRunnableC21747419x7<AbstractC21746619wz, T> abstractRunnableC21747419x7 = new AbstractRunnableC21747419x7<AbstractC21746619wz, T>(c21748119xE, c21746419wxLJ2, z) { // from class: X.19xB
                    public CallbackRunnable _d_p;
                    public final C21748319xG i;

                    {
                        C21748319xG c21748319xG = new C21748319xG();
                        this.i = c21748319xG;
                        if (true != c21748319xG.LIZ) {
                            C21749119xO c21749119xO = c21748319xG.LIZIZ;
                            if (c21749119xO != null) {
                                c21749119xO.LIZ();
                                c21748319xG.LIZIZ = null;
                            }
                            c21748319xG.LIZ = true;
                        }
                        c21748319xG.LIZJ = true;
                    }

                    @Override // X.AbstractRunnableC21747419x7
                    public final void LIZ(Object obj, AbstractC21746619wz abstractC21746619wz2, OutputStream outputStream) throws IOException {
                        try {
                            InputStream inputStreamLIZJ = abstractC21746619wz2.LIZJ();
                            try {
                                this.i.LIZ(inputStreamLIZJ, outputStream);
                                outputStream.flush();
                                if (inputStreamLIZJ != null) {
                                    inputStreamLIZJ.close();
                                }
                            } finally {
                            }
                        } catch (IOException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            this.h = e;
                        }
                    }
                };
                this.LJ.getClass();
                this.LIZJ.submit(abstractRunnableC21747419x7);
                ((LinkedList) this.LIZLLL).offer(new C21747519x8(abstractRunnableC21747419x7));
                this.LJ.getClass();
                jLIZIZ = c21748119xE.LIZIZ() + c21748119xE.LIZ();
            }
            long jLIZIZ3 = abstractC21746619wz.LIZIZ() - jLIZIZ;
            if (jLIZIZ3 > 0) {
                final C21746419wx c21746419wxLJ3 = abstractC21746619wz.LJ(jLIZIZ, jLIZIZ3);
                ((LinkedList) queue).offer(new InterfaceC21748419xH(c21746419wxLJ3) { // from class: X.19xF
                    public final AbstractC21746619wz LIZ;
                    public InputStream LIZIZ;

                    @Override // X.InterfaceC21748419xH
                    public final Object getMetaData() {
                        return null;
                    }

                    @Override // X.InterfaceC21748419xH
                    public final AbstractC21746619wz LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC21748419xH
                    public final long getLength() {
                        return this.LIZ.LIZIZ();
                    }

                    @Override // X.InterfaceC21748419xH
                    public final void destroy() throws IOException {
                        C21744919wi.LIZ(this.LIZIZ);
                        C21744919wi.LIZ(this.LIZ);
                    }

                    @Override // X.InterfaceC21748419xH
                    public final InputStream openStream() {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.LIZ.LIZJ());
                        this.LIZIZ = bufferedInputStream;
                        return bufferedInputStream;
                    }

                    {
                        this.LIZ = c21746419wxLJ3;
                    }
                });
            }
            this.LJ.getClass();
        }
    }
}
