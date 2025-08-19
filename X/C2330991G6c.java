package X;

import O.O;
import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.hotfix.common.event.Event;
import com.bytedance.hotfix.runtime.Options;
import com.bytedance.hotfix.runtime.PatchEventReporter;
import com.bytedance.hotfix.runtime.PatchedClassInfo;
import com.bytedance.hotfix.runtime.exception.SoLoadException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* renamed from: X.1G6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330991G6c {
    public static final Object LJIILIIL = new Object();
    public static final Object LJIILJJIL = new Object();
    public final C2331091G6m LIZ;
    public final Options LIZIZ;
    public final C2331011G6e LIZJ;
    public final C2331031G6g LIZLLL;
    public final Application LJ;
    public final C0IH6 LJFF;
    public List<InterfaceC2331141G6r> LJI;
    public final ConcurrentHashMap<C2331051G6i, C2331001G6d> LJII = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C2331061G6j> LJIIIIZZ = new ConcurrentHashMap<>();
    public final List<InterfaceC2330981G6b> LJIIIZ = new ArrayList();
    public final boolean LJIIJ;
    public ExecutorService LJIIJJI;
    public final String LJIIL;

    public final void LJI() {
        List<InterfaceC2331141G6r> list = this.LJI;
        if (list != null && ((ArrayList) list).size() > 0) {
            Iterator it = ((ArrayList) this.LJI).iterator();
            while (it.hasNext()) {
                ((InterfaceC2331141G6r) it.next()).onChanged();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r7 = this;
            java.lang.Object r6 = X.C2330991G6c.LJIILJJIL
            monitor-enter(r6)
            X.1G6g r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> Ld0
            java.util.Set r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Ld0
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> Ld0
        Ld:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto L67
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Throwable -> Ld0
            X.1G6i r3 = (X.C2331051G6i) r3     // Catch: java.lang.Throwable -> Ld0
            X.1G6g r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r1 = r0.LIZ     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r0 = r3.LJIIJJI     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto L60
            java.io.File r0 = r3.LIZ()     // Catch: java.lang.Throwable -> Ld0
            boolean r2 = X.C444720HPf.LJ(r0)     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = r3.LIZJ     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto L47
            java.io.File r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto L3e
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r0 = r3.LJ     // Catch: java.lang.Throwable -> Ld0
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Ld0
            r3.LIZLLL = r1     // Catch: java.lang.Throwable -> Ld0
        L3e:
            java.io.File r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = X.C444720HPf.LJ(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto L47
            r2 = 0
        L47:
            boolean r0 = r3.LJFF     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto L64
            java.io.File r0 = r3.LJI     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto L58
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Ld0
            java.lang.String r0 = r3.LJII     // Catch: java.lang.Throwable -> Ld0
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Ld0
            r3.LJI = r1     // Catch: java.lang.Throwable -> Ld0
        L58:
            java.io.File r0 = r3.LJI     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = X.C444720HPf.LJ(r0)     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto L64
        L60:
            r4.remove()     // Catch: java.lang.Throwable -> Ld0
            goto Ld
        L64:
            if (r2 == 0) goto L60
            goto Ld
        L67:
            java.util.concurrent.ConcurrentHashMap<X.1G6i, X.1G6d> r0 = r7.LJII     // Catch: java.lang.Throwable -> Ld0
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> Ld0
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> Ld0
        L71:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> Ld0
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> Ld0
            java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Throwable -> Ld0
            X.1G6d r2 = (X.C2331001G6d) r2     // Catch: java.lang.Throwable -> Ld0
            if (r2 == 0) goto L71
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> Ld0
            X.1G6i r1 = (X.C2331051G6i) r1     // Catch: java.lang.Throwable -> Ld0
            X.1G6g r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> Ld0
            java.util.Set r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Ld0
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto L71
            r7.LJII(r2)     // Catch: java.lang.Throwable -> Ld0
            r3.remove()     // Catch: java.lang.Throwable -> Ld0
            goto L71
        L9e:
            X.1G6g r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> Ld0
            java.util.Set r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> Ld0
            java.util.Iterator r5 = r0.iterator()     // Catch: java.lang.Throwable -> Ld0
        La8:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> Ld0
            if (r0 == 0) goto Lce
            java.lang.Object r4 = r5.next()     // Catch: java.lang.Throwable -> Ld0
            X.1G6i r4 = (X.C2331051G6i) r4     // Catch: java.lang.Throwable -> Ld0
            java.util.concurrent.ConcurrentHashMap<X.1G6i, X.1G6d> r0 = r7.LJII     // Catch: java.lang.Throwable -> Ld0
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> Ld0
            X.1G6d r0 = (X.C2331001G6d) r0     // Catch: java.lang.Throwable -> Ld0
            if (r0 != 0) goto La8
            java.util.concurrent.ConcurrentHashMap<X.1G6i, X.1G6d> r3 = r7.LJII     // Catch: java.lang.Throwable -> Ld0
            com.bytedance.hotfix.runtime.Options r2 = r7.LIZIZ     // Catch: java.lang.Throwable -> Ld0
            X.1G6m r1 = r7.LIZ     // Catch: java.lang.Throwable -> Ld0
            X.0IH6 r0 = r7.LJFF     // Catch: java.lang.Throwable -> Ld0
            X.1G6d r0 = X.C2331001G6d.LIZIZ(r4, r2, r1, r0)     // Catch: java.lang.Throwable -> Ld0
            r3.put(r4, r0)     // Catch: java.lang.Throwable -> Ld0
            goto La8
        Lce:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ld0
            return
        Ld0:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Ld0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2330991G6c.LIZJ():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1G6m] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.Closeable] */
    public final void LJIIIZ() throws Throwable {
        String strLIZIZ;
        C0IH9 c0ih9;
        if (this.LJIIJ) {
            C2331031G6g c2331031G6g = this.LIZLLL;
            C2331011G6e c2331011G6e = this.LIZJ;
            try {
                strLIZIZ = C2331041G6h.LIZIZ(c2331031G6g);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.hot3.ru.par3.LocalRecordParser$JsonParser", "tj", "org/json/JSONException", ProfileManager.VERSION);
                C2331081G6l.LIZJ("LocalRecordParser", O.C("to json error. ", c2331031G6g.toString()), e);
            }
            if (TextUtils.equals("{}", strLIZIZ)) {
                strLIZIZ = "";
            }
            File fileLIZ = c2331011G6e.LIZ.LIZ();
            ?? fileOutputStream = c2331011G6e.LIZ;
            if (fileOutputStream.LIZLLL == null) {
                fileOutputStream.LIZLLL = new File(fileOutputStream.LIZIZ(), "public.lock");
            }
            File file = fileOutputStream.LIZLLL;
            C0IH9 c0ih92 = null;
            try {
                try {
                    C444720HPf.LIZJ(fileLIZ);
                    fileOutputStream = new FileOutputStream(fileLIZ);
                    try {
                        try {
                            c0ih9 = new C0IH9(file);
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (c0ih92 != null) {
                        }
                        C439670H5u.LIZ(fileOutputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.hot3.ru.par3.LocalRecordParser", "wr", "java/io/IOException", ProfileManager.VERSION);
                    C2331081G6l.LIZJ("LocalRecordParser", "close lock helper failed.(write)", e3);
                }
            } catch (IOException e4) {
                e = e4;
                fileOutputStream = 0;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = 0;
                C439670H5u.LIZ(fileOutputStream);
                throw th;
            }
            try {
                fileOutputStream.write(strLIZIZ.getBytes());
                c0ih9.close();
                fileOutputStream = fileOutputStream;
            } catch (IOException e5) {
                e = e5;
                c0ih92 = c0ih9;
                CatcherTrace.reportThrowable(e, "c.b.hot3.ru.par3.LocalRecordParser", "wr", "java/io/IOException", ProfileManager.VERSION);
                C2331081G6l.LIZJ("LocalRecordParser", "write local record failed. ", e);
                if (c0ih92 != null) {
                    c0ih92.close();
                    fileOutputStream = fileOutputStream;
                }
                C439670H5u.LIZ(fileOutputStream);
            } catch (Throwable th3) {
                th = th3;
                c0ih92 = c0ih9;
                try {
                    c0ih92.close();
                } catch (IOException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.hot3.ru.par3.LocalRecordParser", "wr", "java/io/IOException", ProfileManager.VERSION);
                    C2331081G6l.LIZJ("LocalRecordParser", "close lock helper failed.(write)", e6);
                }
                C439670H5u.LIZ(fileOutputStream);
                throw th;
            }
            C439670H5u.LIZ(fileOutputStream);
        }
    }

    public static C1G6Z LJFF(C2331001G6d c2331001G6d) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load in fake ");
        sb.append(c2331001G6d.LIZJ.toString());
        C2331081G6l.LIZLLL("PatchManager", StringBuilderCache.release(sb));
        c2331001G6d.LIZ = 0;
        c2331001G6d.LIZIZ = true;
        return new C1G6Z(null, true);
    }

    public final boolean LIZIZ(C2331061G6j c2331061G6j) {
        synchronized (LJIILJJIL) {
            Iterator<C2331051G6i> it = this.LJII.keySet().iterator();
            while (it.hasNext()) {
                if (c2331061G6j.LIZ(it.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void LIZ(boolean z) {
        String str;
        synchronized (LJIILJJIL) {
            Object[] objArr = new Object[1];
            if (this.LJIIJ) {
                str = "main";
            } else {
                str = "sub";
            }
            objArr[0] = str;
            C2331081G6l.LIZLLL("PatchManager", String.format("clear all patches in %s process.", objArr));
            this.LIZLLL.LIZIZ().clear();
            LIZJ();
            if (this.LJIIJ) {
                LJIIIZ();
                C2331091G6m c2331091G6m = this.LIZ;
                if (c2331091G6m.LJ == null) {
                    c2331091G6m.LJ = new File(c2331091G6m.LIZIZ(), "install");
                }
                C444720HPf.LIZIZ(c2331091G6m.LJ);
                if (z) {
                    LJI();
                }
            }
        }
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            synchronized (LJIILJJIL) {
                C2331031G6g c2331031G6gLIZ = this.LIZJ.LIZ();
                if (!TextUtils.equals(this.LIZLLL.LIZ(), c2331031G6gLIZ.LIZ())) {
                    this.LIZLLL.LIZ = c2331031G6gLIZ.LIZ();
                }
                Set<C2331051G6i> setLIZIZ = this.LIZLLL.LIZIZ();
                Iterator<C2331051G6i> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    if (!c2331031G6gLIZ.LIZIZ().contains(it.next())) {
                        it.remove();
                    }
                }
                setLIZIZ.addAll(c2331031G6gLIZ.LIZIZ());
            }
        }
        LIZJ();
        Iterator<Map.Entry<C2331051G6i, C2331001G6d>> it2 = this.LJII.entrySet().iterator();
        while (it2.hasNext()) {
            final C2331001G6d value = it2.next().getValue();
            if (value != null && !value.LIZIZ) {
                if (z && value.LIZJ.LJFF) {
                    LJFF(value);
                } else {
                    C2331051G6i c2331051G6i = value.LIZJ;
                    if (!this.LJIIJ && !c2331051G6i.LJIILIIL) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the patch doesn't support sub process ");
                        sb.append(c2331051G6i.toString());
                        C2331081G6l.LIZLLL("PatchManager", StringBuilderCache.release(sb));
                    } else {
                        if (c2331051G6i.LJFF) {
                            try {
                                C2331101G6n c2331101G6n = value.LJFF;
                                C2307731FEq c2307731FEq = c2331101G6n.LIZLLL.LJ;
                                if (c2307731FEq != null && c2307731FEq.LIZJ()) {
                                    c2331101G6n.LIZJ.LIZ(c2307731FEq);
                                }
                            } catch (SoLoadException e) {
                                CatcherTrace.reportThrowable(e, "c.b.hot3.ru.PatchManager", "postLoadTask", "com/bytedance/hotfix/runtime/exception/SoLoadException", ProfileManager.VERSION);
                            }
                        }
                        if (!c2331051G6i.LJIIL) {
                            LJ(value);
                        } else {
                            if (this.LJIIJJI == null) {
                                this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                            }
                            this.LJIIJJI.execute(new Runnable() { // from class: X.1G6Y
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.b.LJ(value);
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    public final synchronized C1G6Z LJ(C2331001G6d c2331001G6d) {
        if (c2331001G6d.LIZIZ) {
            C2331081G6l.LIZLLL("PatchManager", O.C("already load ", c2331001G6d.LIZJ.toString()));
            return new C1G6Z(null, true);
        }
        C2331081G6l.LIZLLL("PatchManager", O.C("start load patch ", c2331001G6d.LIZJ.toString()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            c2331001G6d.LIZ();
            c2331001G6d.LIZ = 0;
            c2331001G6d.LIZIZ = true;
            C2331081G6l.LIZLLL("PatchManager", O.C("load patch success", c2331001G6d.LIZJ.toString()));
            Event eventLIZIZ = PatchEventReporter.LIZIZ(c2331001G6d.LIZJ, true);
            eventLIZIZ.LIZLLL = jCurrentTimeMillis;
            eventLIZIZ.LJFF = true;
            eventLIZIZ.LJIIIIZZ();
            LJIIIIZZ(c2331001G6d, true);
            return new C1G6Z(null, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.hot3.ru.PatchManager", "loadPatch", "java/lang/Throwable", ProfileManager.VERSION);
            C2331081G6l.LIZJ("PatchManager", O.C("load patch failed ", c2331001G6d.LIZJ.toString()), th);
            Event eventLIZIZ2 = PatchEventReporter.LIZIZ(c2331001G6d.LIZJ, false);
            eventLIZIZ2.LIZLLL = jCurrentTimeMillis;
            eventLIZIZ2.LJII = th;
            eventLIZIZ2.LJIIIIZZ();
            c2331001G6d.LIZ = 1;
            LJIIIIZZ(c2331001G6d, false);
            return new C1G6Z(th, false);
        }
    }

    public final void LJII(C2331001G6d c2331001G6d) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start offline patch ");
        sb.append(c2331001G6d.LIZJ.toString());
        C2331081G6l.LIZLLL("PatchManager", StringBuilderCache.release(sb));
        C2331101G6n c2331101G6n = c2331001G6d.LJFF;
        C2331021G6f c2331021G6f = c2331101G6n.LIZIZ;
        C2331071G6k c2331071G6k = c2331021G6f.LIZIZ;
        if (c2331071G6k != null && c2331071G6k.LIZIZ) {
            List<PatchedClassInfo> list = c2331071G6k.LJFF;
            if (list != null && list.size() != 0) {
                try {
                    Iterator<PatchedClassInfo> it = list.iterator();
                    while (it.hasNext()) {
                        String strTrim = it.next().patchedClassName.trim();
                        Field fieldLIZ = C2331021G6f.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(C2331021G6f.class.getClassLoader(), strTrim));
                        if (fieldLIZ == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("can  not find: ChangeQuickRedirect in in class ");
                            sb2.append(strTrim);
                            sb2.append(", offline skipped.");
                            C2331081G6l.LJ("JavaLoader", StringBuilderCache.release(sb2));
                        } else {
                            if (!fieldLIZ.isAccessible()) {
                                fieldLIZ.setAccessible(true);
                            }
                            fieldLIZ.set(null, null);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.hot3.ru.loa6.JavaLoader", BuiltinFetcher.BUILTIN_DIR, "java/lang/Exception", ProfileManager.VERSION);
                    C2331081G6l.LIZJ("JavaLoader", String.format("offline java patch %s failed.", c2331021G6f.LIZIZ.LIZJ.getAbsolutePath()), e);
                }
                c2331021G6f.LIZIZ.LIZIZ = false;
            } else {
                c2331021G6f.LIZIZ.LIZIZ = false;
            }
        }
        c2331101G6n.LIZJ.getClass();
        if (this.LJIIJ) {
            C444720HPf.LIZIZ(c2331001G6d.LIZJ.LIZ());
        }
    }

    public final void LJIIIIZZ(C2331001G6d c2331001G6d, boolean z) {
        try {
            synchronized (this.LJIIIZ) {
                Iterator it = ((ArrayList) this.LJIIIZ).iterator();
                while (it.hasNext()) {
                    InterfaceC2330981G6b interfaceC2330981G6b = (InterfaceC2330981G6b) it.next();
                    if (interfaceC2330981G6b != null) {
                        interfaceC2330981G6b.LIZJ();
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.hot3.ru.PatchManager", "onPatchResult", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C2330991G6c(Application application, C2331091G6m c2331091G6m, Options options, C0IH6 c0ih6, String str, boolean z) {
        this.LJ = application;
        this.LIZ = c2331091G6m;
        this.LIZIZ = options;
        this.LJFF = c0ih6;
        this.LJIIJ = z;
        this.LJIIL = str;
        C2331011G6e c2331011G6e = new C2331011G6e(c2331091G6m);
        this.LIZJ = c2331011G6e;
        this.LIZLLL = c2331011G6e.LIZ();
    }
}
