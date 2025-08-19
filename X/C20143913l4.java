package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.toutiao.proxyserver.CacheWriteException;
import com.toutiao.proxyserver.CancelException;
import com.toutiao.proxyserver.ContentLengthNotMatchException;
import com.toutiao.proxyserver.Proxy;
import com.toutiao.proxyserver.RandomAccessFileWrapper;
import com.toutiao.proxyserver.RequestException;
import com.toutiao.proxyserver.exception.FileNotDeleteException;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: X.13l4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20143913l4 extends AbstractRunnableC20146413lT {
    public CallbackRunnable _d_p;
    public int p;
    public final InterfaceC20143713l2 q;
    public final C20143913l4 r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Exception f4109t;
    public final C13TT u;
    public final int v;

    public final void LJIIIZ() {
        if (this.n.compareAndSet(0, 1)) {
            C20146513lU c20146513lU = this.f;
            this.f = null;
            if (c20146513lU != null) {
                Call<?> call = c20146513lU.LIZ;
                if (call != null) {
                    call.cancel();
                    return;
                }
                okhttp3.Call call2 = c20146513lU.LIZIZ;
                if (call2 == null) {
                    return;
                }
                call2.cancel();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Exception, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.toutiao.proxyserver.RequestException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.toutiao.proxyserver.RandomAccessFileWrapper$FileException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final void LJIIJJI() throws Throwable {
        C20145413lJ c20145413lJLIZIZ;
        final ?? e = 0;
        String str = null;
        boolean z = false;
        while (this.j.LIZ()) {
            LIZ();
            if (z) {
                c20145413lJLIZIZ = null;
                while (this.j.LIZ()) {
                    c20145413lJLIZIZ = this.j.LIZIZ();
                }
            } else {
                c20145413lJLIZIZ = this.j.LIZIZ();
            }
            try {
                str = c20145413lJLIZIZ.LIZ;
                this.l.set(0L);
                this.f4111m.set(0L);
                LJIIJ(this.g);
                LJIILIIL(c20145413lJLIZIZ.LIZ);
                Proxy.LIZIZ(0, c20145413lJLIZIZ.LIZ);
                if (this.s) {
                    AbstractRunnableC20146413lT.LJFF(this.v, this.a.LIZJ(this.h).getAbsolutePath(), this.g);
                    return;
                }
                return;
            } catch (CancelException e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CancelException: ");
                sb.append(C13VE.LIZLLL(e2));
                C13VE.LIZJ("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb), this.g);
                throw e2;
            } catch (ContentLengthNotMatchException e3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ContentLengthNotMatchException: ");
                sb2.append(C13VE.LIZLLL(e3));
                C13VE.LIZJ("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb2), this.g);
                this.f4109t = e3;
                return;
            } catch (RandomAccessFileWrapper.FileException e4) {
                e = e4;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("RandomAccessFileWrapper");
                sb3.append(C13VE.LIZLLL(e));
                C13VE.LIZJ("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb3), this.g);
                this.k++;
            } catch (RequestException e5) {
                e = e5;
                if (!Proxy.LJIJ && c20145413lJLIZIZ.LIZIZ) {
                    c20145413lJLIZIZ.LIZJ.LIZJ.addLast(c20145413lJLIZIZ);
                    c20145413lJLIZIZ.LIZIZ = false;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("RequestException: ");
                sb4.append(C13VE.LIZLLL(e));
                C13VE.LIZJ("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb4), this.g);
                if (e.errorCode == 403 && Proxy.LJIJ) {
                    z = true;
                }
                this.k++;
            } catch (IOException e6) {
                e = e;
                if (!"Canceled".equalsIgnoreCase(e6.getMessage())) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("IOException: ");
                    sb5.append(C13VE.LIZLLL(e6));
                    C13VE.LIZJ("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb5), this.g);
                    e = e6;
                }
                this.k++;
            } catch (Exception e7) {
                e = e7;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("OtherException: ");
                sb6.append(C13VE.LIZLLL(e));
                C13VE.LIZJ("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb6), this.g);
                this.k++;
            }
        }
        this.f4109t = e;
        Proxy.LIZIZ(1, str);
        if (this.s) {
            final int i = this.v;
            final String str2 = this.g;
            C20146313lS.LJIIIIZZ(new Runnable() { // from class: X.13kt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C20145313lI c20145313lI;
                    C13VI c13vi;
                    if (Proxy.LJFF != null) {
                        InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
                        Exception exc = e;
                        if (exc instanceof RequestException) {
                            c20145313lI = new C20145313lI(((RequestException) exc).errorCode, "RequestException", exc);
                        } else if (exc instanceof IOException) {
                            c20145313lI = new C20145313lI(2, "IOException", exc);
                        } else if (exc instanceof RandomAccessFileWrapper.FileException) {
                            c20145313lI = new C20145313lI(4, "RandomAccessFileWrapper.FileException", exc);
                        } else if (exc instanceof ContentLengthNotMatchException) {
                            c20145313lI = new C20145313lI(5, "ContentLengthNotMatchException", exc);
                        } else if (exc instanceof CacheWriteException) {
                            c20145313lI = new C20145313lI(15, "CacheWriteException", exc);
                        } else {
                            c20145313lI = new C20145313lI(16, "OtherException", exc);
                        }
                        int i2 = i;
                        String str3 = str2;
                        C13UT c13ut = (C13UT) interfaceC20059713Ua;
                        c13ut.getClass();
                        C20059413Tx.LIZIZ().isDebug();
                        WeakReference<C13VI> weakReference = c13ut.LIZ.LJIIL;
                        if (weakReference != null && (c13vi = weakReference.get()) != null) {
                            c13vi.LIZIZ(c20145313lI, i2, str3);
                        }
                    }
                }
            });
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C13TT c13tt;
        String str;
        try {
            if (this.j == null && (c13tt = this.u) != null) {
                String[] strArrLIZIZ = ((C13TR) c13tt).LIZIZ();
                if (strArrLIZIZ != null && strArrLIZIZ.length > 0) {
                    this.j = new C20145513lK(C20146313lS.LJFF(strArrLIZIZ));
                    C13TR c13tr = (C13TR) this.u;
                    if (c13tr.LIZ == null) {
                        c13tr.LIZIZ();
                    }
                    C20042513Nk c20042513Nk = c13tr.LIZ;
                    if (c20042513Nk != null) {
                        str = c20042513Nk.LIZJ;
                    } else {
                        str = null;
                    }
                    this.g = str;
                    this.h = C20063913Vq.LIZ(this.g);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lazy preload rawKey:");
                    sb.append(this.g);
                    sb.append(", key:");
                    sb.append(this.h);
                    C13VE.LJ("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb), null);
                    if (TextUtils.isEmpty(this.h)) {
                        return;
                    }
                    String strLIZ = C20063913Vq.LIZ(this.h);
                    File fileLJ = this.a.LJ(strLIZ);
                    int iLIZ = ((C13TR) this.u).LIZ();
                    if (iLIZ > 0) {
                        this.p = iLIZ;
                    }
                    if (fileLJ != null && fileLJ.length() >= this.p) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("lazy no need preload, file size: ");
                        sb2.append(fileLJ.length());
                        sb2.append(", need preload size: ");
                        sb2.append(this.p);
                        C13VE.LJ("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb2), null);
                        return;
                    }
                    if (C20141413kf.LIZIZ().LIZJ(LIZJ(), strLIZ)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("lazy has pending proxy task, skip preload for key: ");
                        sb3.append(this.h);
                        C13VE.LJFF("TAG_PROXY_DownloadTask", StringBuilderCache.release(sb3), null);
                        return;
                    }
                    InterfaceC20143713l2 interfaceC20143713l2 = this.q;
                    if (interfaceC20143713l2 != null) {
                        interfaceC20143713l2.LIZIZ(this);
                    }
                } else {
                    Proxy.LIZIZ(1, "lazy provide lazy url fail, provide empty urls.");
                    return;
                }
            }
            try {
                this.a.LIZIZ(this.h);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    LJIIJJI();
                } catch (CancelException e) {
                    C13VE.LJFF("TAG_PROXY_DownloadTask", C13VE.LIZLLL(e), this.g);
                    if (this.s) {
                        final int i = this.v;
                        final String str2 = this.g;
                        C20146313lS.LJIIIIZZ(new Runnable(i, str2) { // from class: X.13l3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (Proxy.LJFF != null) {
                                    Proxy.LJFF.getClass();
                                }
                            }
                        });
                    }
                }
                this.d.set(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.a.LIZLLL(this.h);
                InterfaceC20143713l2 interfaceC20143713l22 = this.q;
                if (interfaceC20143713l22 != null) {
                    interfaceC20143713l22.LIZ(this);
                }
            } catch (FileNotDeleteException unused) {
                InterfaceC20143713l2 interfaceC20143713l23 = this.q;
                if (interfaceC20143713l23 != null) {
                    interfaceC20143713l23.LIZ(this);
                }
            }
        } catch (Exception e2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("lazy provide lazy url fail:");
            sb4.append(e2.toString());
            Proxy.LIZIZ(1, StringBuilderCache.release(sb4));
        }
    }

    public C20143913l4(C20143213kx c20143213kx) {
        int i;
        super(c20143213kx.LJ, c20143213kx.LJFF);
        this.p = c20143213kx.LJII;
        this.q = c20143213kx.LJIIIZ;
        this.r = this;
        this.g = c20143213kx.LIZ;
        this.h = c20143213kx.LIZIZ;
        this.e = c20143213kx.LJI;
        this.j = c20143213kx.LIZJ;
        this.i = c20143213kx.LJIIIIZZ;
        this.s = c20143213kx.LJIIJ;
        this.u = c20143213kx.LIZLLL;
        if (!CollectionUtils.isEmpty(this.e)) {
            for (C20146213lR c20146213lR : this.e) {
                if (TextUtils.equals(c20146213lR.LIZ, "cache_scene") && TextUtils.equals(c20146213lR.LIZIZ, "music")) {
                    i = 1;
                    break;
                }
            }
            i = 0;
        } else {
            i = 0;
        }
        this.v = i;
    }

    public final void LJIIJ(final String str) {
        if (this.v == 1 && C20145613lL.LIZ.LIZ.get() == 2) {
            final C20141413kf c20141413kfLIZIZ = C20141413kf.LIZIZ();
            c20141413kfLIZIZ.getClass();
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancelProxyTask() called, rawKey = [");
                sb.append(str);
                sb.append("]");
                C13VE.LIZIZ("TAG_PROXY_ProxyServer", StringBuilderCache.release(sb), null);
                C20146313lS.LJII(new Runnable() { // from class: X.13ki
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean a = false;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C20144013l5 next;
                        synchronized (c20141413kfLIZIZ.LJII) {
                            Iterator<C20144013l5> it = c20141413kfLIZIZ.LJII.get(this.a ? 1 : 0).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (TextUtils.equals(str, next.g)) {
                                        it.remove();
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                        }
                        if (next != null) {
                            next.LJIIIZ();
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(37:391|30|(1:32)|40|(3:364|42|(6:403|44|(4:46|401|47|(3:49|362|50))|395|57|58))|83|347|84|(1:86)(1:87)|88|345|89|90|399|91|(3:353|93|(23:95|341|96|389|105|(1:(11:393|107|374|108|109|397|110|(2:372|112)|380|113|(2:408|115)(4:(6:368|117|384|118|(2:120|318)|124)|386|125|(4:130|382|131|409)(1:407))))(0)|376|207|(3:378|209|(2:211|(1:213)))|214|370|215|(1:219)|220|221|343|222|223|(1:225)(1:233)|226|(1:228)(1:232)|229|(3:355|234|235)(1:412)))|104|389|105|(0)(0)|376|207|(0)|214|370|215|(2:217|219)|220|221|343|222|223|(0)(0)|226|(0)(0)|229|(0)(0))|370|215|(0)|220|221|343|222|223|(0)(0)|226|(0)(0)|229|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x033b, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("download, more data received, currentCacheFileSize: ");
        r1.append(r2);
        r1.append(", max: ");
        r1.append(r27.p);
        r1.append(", rawKey: ");
        r1.append(r27.g);
        r1.append(", key: ");
        r1.append(r27.h);
        X.C13VE.LJFF("TAG_PROXY_DownloadTask", com.bytedance.memoryx.StringBuilderCache.release(r1), r27.g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0395, code lost:
    
        X.C20144513lA.LIZIZ().LJ();
        X.C20144513lA.LIZIZ().LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03a3, code lost:
    
        r10.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0473 A[Catch: all -> 0x04f6, Exception -> 0x04f8, IOException -> 0x04fa, TryCatch #57 {IOException -> 0x04fa, Exception -> 0x04f8, all -> 0x04f6, blocks: (B:215:0x046a, B:217:0x0473, B:219:0x047c, B:220:0x0484), top: B:370:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x056f A[Catch: all -> 0x0584, TryCatch #67 {all -> 0x0584, blocks: (B:294:0x054a, B:295:0x0557, B:303:0x0563, B:305:0x056f, B:306:0x0583), top: B:357:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0602 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x026b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x04f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0455 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x02ba A[EXC_TOP_SPLITTER, LOOP:0: B:393:0x02ba->B:409:?, LOOP_START, PHI: r6
      0x02ba: PHI (r6v33 X.13l7) = (r6v32 X.13l7), (r6v51 X.13l7) binds: [B:106:0x02b8, B:409:?] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:414:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0250 A[Catch: all -> 0x0532, Exception -> 0x0535, IOException -> 0x0538, TryCatch #41 {IOException -> 0x0538, blocks: (B:84:0x023d, B:88:0x0252, B:90:0x0262, B:87:0x0250), top: B:347:0x023d }] */
    /* JADX WARN: Type inference failed for: r0v99, types: [X.13lU] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4, types: [java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r18v6, types: [java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r18v7, types: [java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r27v0, types: [X.13l4, X.13lT] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v49, types: [X.13lU, java.lang.Exception, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.lang.String r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20143913l4.LJIILIIL(java.lang.String):void");
    }

    public final void LJIIL(int i, final int i2, final int i3, int i4, boolean z) {
        final InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
        if (interfaceC20059713Ua != null) {
            C20146313lS.LJIIIIZZ(new Runnable(interfaceC20059713Ua, i2, i3) { // from class: X.13ks
                public CallbackRunnable _d_p;
                public final /* synthetic */ InterfaceC20059713Ua a;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC20059713Ua interfaceC20059713Ua2 = this.a;
                    this.b.LIZJ();
                    interfaceC20059713Ua2.getClass();
                    C20059413Tx.LIZIZ().isDebug();
                }
            });
        }
    }
}
