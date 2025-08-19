package X;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.toutiao.proxyserver.CancelException;
import com.toutiao.proxyserver.ContentLengthNotMatchException;
import com.toutiao.proxyserver.Preloader;
import com.toutiao.proxyserver.Proxy;
import com.toutiao.proxyserver.RandomAccessFileWrapper;
import com.toutiao.proxyserver.Request;
import com.toutiao.proxyserver.RequestException;
import com.toutiao.proxyserver.SocketWriteException;
import com.toutiao.proxyserver.exception.FileNotDeleteException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.13l5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20144013l5 extends AbstractRunnableC20146413lT {
    public CallbackRunnable _d_p;
    public final Socket p;
    public final InterfaceC20142213kn q;
    public final ExecutorService r;
    public volatile C20143913l4 s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4110t;
    public volatile boolean u;

    public final boolean LJIILJJIL() {
        if (this.i != null && this.i.LIZJ != null) {
            return TextUtils.equals(this.i.LIZJ.LJIIIIZZ, "music");
        }
        return false;
    }

    public final void LJIIIZ() {
        if (this.n.compareAndSet(0, 1)) {
            C20146513lU c20146513lU = this.f;
            this.f = null;
            if (c20146513lU != null) {
                Call<?> call = c20146513lU.LIZ;
                if (call != null) {
                    call.cancel();
                } else {
                    okhttp3.Call call2 = c20146513lU.LIZIZ;
                    if (call2 != null) {
                        call2.cancel();
                    }
                }
            }
        }
        LJIIJ();
    }

    public final void LJIIJ() {
        C20143913l4 c20143913l4 = this.s;
        this.s = null;
        if (c20143913l4 != null) {
            c20143913l4.LJIIIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel fetch task, ");
            sb.append(C13VE.LIZLLL(new RuntimeException()));
            C13VE.LJFF("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb), this.g);
        }
    }

    public final void LJIILLIIL() {
        if (C13VC.LIZIZ == 1) {
            final Preloader preloaderLIZIZ = Preloader.LIZIZ();
            preloaderLIZIZ.getClass();
            C20146313lS.LJII(new Runnable() { // from class: X.13kv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList arrayList = new ArrayList();
                    synchronized (preloaderLIZIZ.LIZ) {
                        int size = preloaderLIZIZ.LIZ.size();
                        for (int i = 0; i < size; i++) {
                            SparseArray<Map<String, C20143913l4>> sparseArray = preloaderLIZIZ.LIZ;
                            Map<String, C20143913l4> map = sparseArray.get(sparseArray.keyAt(i));
                            if (map != null) {
                                arrayList.addAll(map.values());
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C20143913l4 c20143913l4 = (C20143913l4) it.next();
                            c20143913l4.LJIIIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PreloadTask: ");
                            sb.append(c20143913l4);
                            sb.append(", canceled!!!");
                            C13VE.LJFF("TAG_PROXY_Preloader", StringBuilderCache.release(sb), null);
                        }
                        int size2 = preloaderLIZIZ.LIZ.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            SparseArray<Map<String, C20143913l4>> sparseArray2 = preloaderLIZIZ.LIZ;
                            Map<String, C20143913l4> map2 = sparseArray2.get(sparseArray2.keyAt(i2));
                            if (map2 != null) {
                                map2.clear();
                            }
                        }
                        preloaderLIZIZ.LIZIZ.clear();
                    }
                    Preloader preloader = preloaderLIZIZ;
                    preloader.getClass();
                    C20146313lS.LJIIIIZZ(new RunnableC20143313ky(preloader));
                }
            });
            return;
        }
        Preloader.LIZIZ().LIZ(LIZJ(), this.h);
    }

    public final boolean LJIILIIL() {
        C20144613lB c20144613lB = this.i.LIZJ;
        String strLIZ = Proxy.LIZ(c20144613lB.LIZIZ, c20144613lB.LIZJ, c20144613lB.LJIIIIZZ, c20144613lB.LJII);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auth-------rece>");
        sb.append(this.i.LIZJ.LIZLLL);
        C13VE.LIZIZ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("auth-------base>");
        sb2.append(strLIZ);
        C13VE.LIZIZ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb2), null);
        return strLIZ.equals(c20144613lB.LIZLLL);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        AbstractC20141513kg abstractC20141513kg;
        try {
            this.i = Request.LIZIZ(this.p.getInputStream());
            if (!LJIILIIL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Illegal url. Extra:");
                sb.append(this.i.LIZJ);
                C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb), null);
                return;
            }
            C13VE.LIZIZ("TAG_PROXY_ProxyTask", "-----legal------", null);
            OutputStream outputStream = this.p.getOutputStream();
            if (LJIILJJIL()) {
                abstractC20141513kg = Proxy.LIZIZ;
                this.i.LIZIZ.add(new C20146213lR("cache_scene", "music"));
                C20144913lE c20144913lE = C20145613lL.LIZ;
                c20144913lE.LIZIZ.incrementAndGet();
                if (c20144913lE.LIZIZ.get() > Proxy.LJIL) {
                    return;
                }
            } else {
                if (this.i.LIZJ.LIZ != 1) {
                    abstractC20141513kg = Proxy.LIZ;
                }
                C13VE.LIZJ("TAG_PROXY_ProxyTask", "cache is null", this.g);
            }
            if (abstractC20141513kg != null) {
                this.a = abstractC20141513kg;
                this.g = this.i.LIZJ.LIZIZ;
                this.h = this.i.LIZJ.LIZJ;
                this.j = new C20145513lK(this.i.LIZJ.LJII);
                this.e = this.i.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request from MediaPlayer:    ");
                sb2.append(this.i.toString());
                C13VE.LJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb2), this.g);
                C20144413l9 c20144413l9 = new C20144413l9(outputStream, this.i.LIZJ.LJ, this.g);
                InterfaceC20142213kn interfaceC20142213kn = this.q;
                if (interfaceC20142213kn != null) {
                    C20142013kl c20142013kl = (C20142013kl) interfaceC20142213kn;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("startExecute, ProxyTask: ");
                    sb3.append(this);
                    C13VE.LIZIZ("TAG_PROXY_ProxyServer", StringBuilderCache.release(sb3), null);
                    synchronized (c20142013kl.LIZ.LJII) {
                        Set<C20144013l5> set = c20142013kl.LIZ.LJII.get(LIZJ());
                        if (set != null) {
                            set.add(this);
                        }
                    }
                }
                try {
                    this.a.LIZIZ(this.h);
                    try {
                        LJIIJJI(c20144413l9);
                    } catch (CancelException e) {
                        C13VE.LIZJ("TAG_PROXY_ProxyTask", C13VE.LIZLLL(e), this.g);
                    }
                    if (this.f4110t) {
                        this.a.LIZ(this.g);
                    }
                    this.a.LIZLLL(this.h);
                    LJIIIZ();
                    C20146313lS.LIZIZ(this.p);
                    C13VE.LIZJ("TAG_PROXY_ProxyTask", "close socket vid: " + this.g + ", " + c20144413l9.LIZIZ, null);
                    InterfaceC20142213kn interfaceC20142213kn2 = this.q;
                    if (interfaceC20142213kn2 != null) {
                        ((C20142013kl) interfaceC20142213kn2).LIZ(this);
                        return;
                    }
                    return;
                } catch (FileNotDeleteException unused) {
                    C20146313lS.LIZIZ(this.p);
                    InterfaceC20142213kn interfaceC20142213kn3 = this.q;
                    if (interfaceC20142213kn3 != null) {
                        ((C20142013kl) interfaceC20142213kn3).LIZ(this);
                        return;
                    }
                    return;
                }
            }
            C13VE.LIZJ("TAG_PROXY_ProxyTask", "cache is null", this.g);
        } catch (Request.RequestParseException e2) {
            C20146313lS.LIZIZ(this.p);
            C13VE.LIZJ("TAG_PROXY_ProxyTask", C13VE.LIZLLL(e2), this.g);
        } catch (IOException e3) {
            C20146313lS.LIZIZ(this.p);
            C13VE.LIZJ("TAG_PROXY_ProxyTask", C13VE.LIZLLL(e3), this.g);
        }
    }

    public C20144013l5(C20144813lD c20144813lD) {
        super(null, c20144813lD.LIZ);
        this.u = true;
        this.r = c20144813lD.LIZIZ;
        this.p = c20144813lD.LIZJ;
        this.q = c20144813lD.LIZLLL;
    }

    public final void LJIIJJI(C20144413l9 c20144413l9) throws Throwable {
        C20145413lJ c20145413lJLIZIZ;
        C20145313lI c20145313lI = null;
        String str = null;
        boolean z = false;
        boolean z2 = true;
        while (this.j.LIZ()) {
            LIZ();
            if (z2 && Proxy.LJIJI && this.j.LIZ != null && this.j.LIZ.size() >= 2) {
                this.j.LIZIZ();
            }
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
                LJIIZILJ(c20144413l9, c20145413lJLIZIZ.LIZ);
                c20144413l9.LIZ();
                return;
            } catch (CancelException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CancelException: ");
                sb.append(C13VE.LIZLLL(e));
                C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb), this.g);
                Proxy.LIZJ(-1, "Task was cancel.", this.g);
                throw e;
            } catch (ContentLengthNotMatchException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ContentLengthNotMatchException: ");
                sb2.append(C13VE.LIZLLL(e2));
                C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb2), this.g);
                this.f4110t = true;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" ContentLengthNotMatchException: ");
                sb3.append(C13VE.LIZLLL(e2));
                Proxy.LIZJ(5, StringBuilderCache.release(sb3), this.g);
                return;
            } catch (RandomAccessFileWrapper.FileException e3) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("RandomAccessFileWrapper");
                sb4.append(C13VE.LIZLLL(e3));
                C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb4), this.g);
                this.u = false;
                c20145313lI = new C20145313lI(4, "RandomAccessFileWrapper.FileException", e3);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" RandomAccessFileWrapper.FileException：");
                sb5.append(C13VE.LIZLLL(e3));
                Proxy.LIZJ(4, StringBuilderCache.release(sb5), this.g);
                this.k++;
                z2 = false;
            } catch (RequestException e4) {
                if (!Proxy.LJIJ && c20145413lJLIZIZ.LIZIZ) {
                    c20145413lJLIZIZ.LIZJ.LIZJ.addLast(c20145413lJLIZIZ);
                    c20145413lJLIZIZ.LIZIZ = false;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("RequestException: ");
                sb6.append(C13VE.LIZLLL(e4));
                C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb6), this.g);
                int i = e4.errorCode;
                c20145313lI = new C20145313lI(i, "RequestException", e4);
                if (i == 416) {
                    this.f4110t = true;
                } else if (i == 403 && Proxy.LJIJ) {
                    z = true;
                }
                this.k++;
                z2 = false;
            } catch (SocketWriteException e5) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("SocketWriteException: ");
                sb7.append(C13VE.LIZLLL(e5));
                C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb7), this.g);
                return;
            } catch (IOException e6) {
                if (!"Canceled".equalsIgnoreCase(e6.getMessage())) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("IOException: ");
                    sb8.append(C13VE.LIZLLL(e6));
                    C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb8), this.g);
                    c20145313lI = new C20145313lI(2, "IOException", e6);
                }
                this.k++;
                z2 = false;
            } catch (Exception e7) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("OtherException: ");
                sb9.append(C13VE.LIZLLL(e7));
                C13VE.LIZJ("TAG_PROXY_ProxyTask", StringBuilderCache.release(sb9), this.g);
                c20145313lI = new C20145313lI(0, "OtherException", e7);
                this.k++;
                z2 = false;
            }
        }
        if (c20145313lI != null) {
            int i2 = c20145313lI.LIZ;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(c20145313lI.LIZIZ);
            sb10.append(C13VE.LIZLLL(c20145313lI.LIZJ));
            sb10.append(", url:");
            sb10.append(str);
            Proxy.LIZJ(i2, StringBuilderCache.release(sb10), this.g);
        } else {
            Proxy.LIZJ(6, "After retry all url, no exception...", this.g);
        }
        C13VE.LIZJ("TAG_PROXY_ProxyTask", "execute() called and return false", this.g);
        Proxy.LIZIZ(1, str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:13|(4:15|(1:17)|18|(1:20))|(2:22|(2:24|25))|27|(13:(19:29|(2:35|(2:44|(2:46|(2:48|(2:50|(1:52)(2:134|135))(2:136|137))(2:138|139))(2:140|141))(1:39))|53|153|54|150|55|148|56|57|(1:59)|60|(7:63|146|64|65|(4:67|(1:161)(2:69|(2:71|(1:164)(2:75|(4:80|2fe|88|168)(4:165|79|99|100)))(2:162|107))|108|109)(2:89|167)|90|61)|166|91|(2:93|94)|95|96|(3:155|113|117)(1:169))(2:40|(1:42))|148|56|57|(0)|60|(1:61)|166|91|(0)|95|96|(0)(0))|43|53|153|54|150|55) */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0431, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0433, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x043e, code lost:
    
        r16.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0441, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0442, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0443, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x043e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0420 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0286 A[Catch: all -> 0x0431, TryCatch #2 {all -> 0x0431, blocks: (B:55:0x0276, B:56:0x0279, B:57:0x027e, B:59:0x0286, B:60:0x0290, B:61:0x02b6, B:63:0x02ba, B:64:0x02c1, B:65:0x02c7, B:67:0x02d3, B:69:0x02d7, B:71:0x02db, B:73:0x02e3, B:75:0x02eb, B:99:0x039a, B:100:0x03d4, B:80:0x02f9, B:81:0x02fe, B:90:0x0338, B:106:0x03dc, B:107:0x03dd, B:108:0x03de, B:109:0x0418, B:89:0x0332, B:111:0x041a, B:112:0x041f, B:91:0x033f, B:93:0x0378, B:82:0x02ff, B:86:0x032a, B:87:0x0330, B:102:0x03d6, B:103:0x03d9), top: B:150:0x0276, inners: #0, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02ba A[Catch: all -> 0x0431, TRY_LEAVE, TryCatch #2 {all -> 0x0431, blocks: (B:55:0x0276, B:56:0x0279, B:57:0x027e, B:59:0x0286, B:60:0x0290, B:61:0x02b6, B:63:0x02ba, B:64:0x02c1, B:65:0x02c7, B:67:0x02d3, B:69:0x02d7, B:71:0x02db, B:73:0x02e3, B:75:0x02eb, B:99:0x039a, B:100:0x03d4, B:80:0x02f9, B:81:0x02fe, B:90:0x0338, B:106:0x03dc, B:107:0x03dd, B:108:0x03de, B:109:0x0418, B:89:0x0332, B:111:0x041a, B:112:0x041f, B:91:0x033f, B:93:0x0378, B:82:0x02ff, B:86:0x032a, B:87:0x0330, B:102:0x03d6, B:103:0x03d9), top: B:150:0x0276, inners: #0, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0378 A[Catch: all -> 0x0431, TRY_LEAVE, TryCatch #2 {all -> 0x0431, blocks: (B:55:0x0276, B:56:0x0279, B:57:0x027e, B:59:0x0286, B:60:0x0290, B:61:0x02b6, B:63:0x02ba, B:64:0x02c1, B:65:0x02c7, B:67:0x02d3, B:69:0x02d7, B:71:0x02db, B:73:0x02e3, B:75:0x02eb, B:99:0x039a, B:100:0x03d4, B:80:0x02f9, B:81:0x02fe, B:90:0x0338, B:106:0x03dc, B:107:0x03dd, B:108:0x03de, B:109:0x0418, B:89:0x0332, B:111:0x041a, B:112:0x041f, B:91:0x033f, B:93:0x0378, B:82:0x02ff, B:86:0x032a, B:87:0x0330, B:102:0x03d6, B:103:0x03d9), top: B:150:0x0276, inners: #0, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(X.C20144413l9 r25, final java.lang.String r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1169
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20144013l5.LJIIZILJ(X.13l9, java.lang.String):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(9:(31:439|88|(10:389|90|404|91|462|92|93|397|94|(2:96|(7:98|433|99|411|100|425|126)(3:105|425|126))(0))|464|170|(1:172)(1:173)|174|(23:(5:454|176|(5:178|447|179|400|181)(1:180)|182|(3:(7:423|185|186|(2:393|188)|456|193|477)(1:478)|194|479)(0))|233|451|234|402|235|(1:237)(1:238)|239|(3:473|241|(2:243|(1:245)))|417|252|414|253|254|(3:443|256|(1:258))|416|265|266|395|267|(1:269)|270|(3:409|272|273)(1:480))(0)|449|233|451|234|402|235|(0)(0)|239|(0)|417|252|414|253|254|(0)|416|265|266|395|267|(0)|270|(0)(0))|416|265|266|395|267|(0)|270|(0)(0))|417|252|414|253|254|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(22:(31:439|88|(10:389|90|404|91|462|92|93|397|94|(2:96|(7:98|433|99|411|100|425|126)(3:105|425|126))(0))|464|170|(1:172)(1:173)|174|(23:(5:454|176|(5:178|447|179|400|181)(1:180)|182|(3:(7:423|185|186|(2:393|188)|456|193|477)(1:478)|194|479)(0))|233|451|234|402|235|(1:237)(1:238)|239|(3:473|241|(2:243|(1:245)))|417|252|414|253|254|(3:443|256|(1:258))|416|265|266|395|267|(1:269)|270|(3:409|272|273)(1:480))(0)|449|233|451|234|402|235|(0)(0)|239|(0)|417|252|414|253|254|(0)|416|265|266|395|267|(0)|270|(0)(0))|451|234|402|235|(0)(0)|239|(0)|417|252|414|253|254|(0)|416|265|266|395|267|(0)|270|(0)(0))|464|170|(0)(0)|174|(0)(0)|449|233) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(31:439|88|(10:389|90|404|91|462|92|93|397|94|(2:96|(7:98|433|99|411|100|425|126)(3:105|425|126))(0))|464|170|(1:172)(1:173)|174|(23:(5:454|176|(5:178|447|179|400|181)(1:180)|182|(3:(7:423|185|186|(2:393|188)|456|193|477)(1:478)|194|479)(0))|233|451|234|402|235|(1:237)(1:238)|239|(3:473|241|(2:243|(1:245)))|417|252|414|253|254|(3:443|256|(1:258))|416|265|266|395|267|(1:269)|270|(3:409|272|273)(1:480))(0)|449|233|451|234|402|235|(0)(0)|239|(0)|417|252|414|253|254|(0)|416|265|266|395|267|(0)|270|(0)(0))|416|265|266|395|267|(0)|270|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x04df, code lost:
    
        r5 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x04e1, code lost:
    
        r5 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x04ee, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x04f4, code lost:
    
        r5 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x04f9, code lost:
    
        r5 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x032d A[Catch: all -> 0x04fe, Exception -> 0x0502, IOException -> 0x0505, TryCatch #60 {IOException -> 0x0505, Exception -> 0x0502, all -> 0x04fe, blocks: (B:170:0x031d, B:174:0x032f, B:173:0x032d), top: B:464:0x031d }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x055d A[Catch: all -> 0x0579, TryCatch #45 {all -> 0x0579, blocks: (B:347:0x0534, B:351:0x053d, B:352:0x0548, B:360:0x0551, B:362:0x055d, B:366:0x056d, B:367:0x0578), top: B:388:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0212 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0593 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x05ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x04d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0473 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0339 A[EXC_TOP_SPLITTER, LOOP:0: B:454:0x0339->B:479:?, LOOP_START, PHI: r4 r5
      0x0339: PHI (r4v36 ??) = (r4v35 ??), (r4v39 ??) binds: [B:175:0x0337, B:479:?] A[DONT_GENERATE, DONT_INLINE]
      0x0339: PHI (r5v58 com.toutiao.proxyserver.RandomAccessFileWrapper) = (r5v55 com.toutiao.proxyserver.RandomAccessFileWrapper), (r5v69 com.toutiao.proxyserver.RandomAccessFileWrapper) binds: [B:175:0x0337, B:479:?] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x044b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:480:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:482:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13, types: [java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r20v14 */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v18 */
    /* JADX WARN: Type inference failed for: r20v19 */
    /* JADX WARN: Type inference failed for: r20v3, types: [java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r32v0, types: [X.13l5, X.13lT] */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36, types: [X.13l7] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45, types: [X.13l7] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.13l7] */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r6v10, types: [X.13lW] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.13lW] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(X.C20144413l9 r33, java.lang.String r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20144013l5.LJIJ(X.13l9, java.lang.String):void");
    }

    public final byte[] LJIIL(C19843112de c19843112de, C20144413l9 c20144413l9, String str) throws IOException {
        if (c19843112de != null) {
            C13VE.LJ("TAG_PROXY_ProxyTask", "get header from db", this.g);
            return C20146313lS.LIZLLL(c19843112de, c20144413l9.LIZIZ).getBytes(C20146313lS.LIZIZ);
        }
        C20146713lW c20146713lWLIZIZ = LIZIZ(0, -1, str, "HEAD");
        C20146313lS.LIZ(c20146713lWLIZIZ, false, false);
        C19843112de c19843112deLJIIL = C20146313lS.LJIIL(c20146713lWLIZIZ, this.b, this.h, this.i.LIZJ.LIZ);
        C13VE.LJFF("TAG_PROXY_ProxyTask", "get header from network", this.g);
        return C20146313lS.LIZLLL(c19843112deLJIIL, c20144413l9.LIZIZ).getBytes(C20146313lS.LIZIZ);
    }

    public final void LJIILL(final int i, final int i2, final int i3, final int i4, final boolean z) {
        final InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
        if (interfaceC20059713Ua != null) {
            C20146313lS.LJIIIIZZ(new Runnable(interfaceC20059713Ua, z, i, i2, i3, i4) { // from class: X.13ko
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
