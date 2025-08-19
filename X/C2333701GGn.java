package X;

import Y.ARunnableS181S0200000_50;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.RemovalNotification;
import com.ss.android.ugc.aweme.awemeservice.cache.AwemeLruMemoryMaxSizeExp;
import com.ss.android.ugc.aweme.awemeservice.cache.AwemeLruMemoryWeakWriteDiskOff;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333701GGn implements InterfaceC2333811GGy<String> {
    public final Cache<String, Aweme> LIZ;
    public final Cache<String, Aweme> LIZIZ;
    public final C1294300jg1 LIZJ;
    public final Map<String, Object> LIZLLL;
    public final C2333711GGo LJ = new C2333711GGo();
    public final ExecutorService LJFF;

    @Override // X.InterfaceC2333811GGy
    public final Collection<Aweme> values() {
        return this.LIZ.asMap().values();
    }

    @Override // X.InterfaceC2333811GGy
    public final void clear() {
        try {
            FileUtils.LJIIIZ(LJFF(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe11", "cle", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC2333811GGy
    public final C2333711GGo stats() {
        long j;
        this.LJ.LIZ = this.LIZ.size();
        this.LJ.LIZIZ = this.LIZIZ.size();
        C1294300jg1 c1294300jg1 = this.LIZJ;
        if (c1294300jg1 != null) {
            C2333711GGo c2333711GGo = this.LJ;
            synchronized (c1294300jg1) {
                j = c1294300jg1.g;
            }
            c2333711GGo.LIZLLL = j;
        }
        if (this.LIZLLL != null) {
            this.LJ.LIZJ = r0.size();
        }
        return this.LJ;
    }

    public C2333701GGn() {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "AwemeLruMemoryAndDiskCache";
        this.LJFF = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(((Number) AwemeLruMemoryMaxSizeExp.LIZ.getValue()).intValue());
        cacheBuilderNewBuilder.LIZJ(new InterfaceC2333601GGd() { // from class: X.1GGs
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2333601GGd
            public final void onRemoval(RemovalNotification removalNotification) throws Throwable {
                C2333701GGn c2333701GGn = this.a;
                c2333701GGn.LIZIZ.put(removalNotification.getKey(), removalNotification.getValue());
                c2333701GGn.LJI((Aweme) removalNotification.getValue(), (String) removalNotification.getKey(), removalNotification.getCause().name());
            }
        });
        this.LIZ = cacheBuilderNewBuilder.build();
        CacheBuilder<Object, Object> cacheBuilderNewBuilder2 = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder2.LIZLLL();
        cacheBuilderNewBuilder2.maximumSize(200L);
        cacheBuilderNewBuilder2.LIZJ(new InterfaceC2333601GGd() { // from class: X.1GGr
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2333601GGd
            public final void onRemoval(RemovalNotification removalNotification) throws Throwable {
                C2333701GGn c2333701GGn = this.a;
                c2333701GGn.getClass();
                if (!((Boolean) AwemeLruMemoryWeakWriteDiskOff.LIZ.getValue()).booleanValue() && removalNotification.getValue() != 0) {
                    c2333701GGn.LJI((Aweme) removalNotification.getValue(), (String) removalNotification.getKey(), removalNotification.getCause().name());
                }
            }
        });
        this.LIZIZ = cacheBuilderNewBuilder2.build();
        try {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            File fileLJFF = LJFF(appContextManager.getApplicationContext());
            if (fileLJFF.exists()) {
                FileUtils.LJIIIZ(fileLJFF.getAbsolutePath());
            }
            C1294300jg1 c1294300jg1LJIIL = C1294300jg1.LJIIL(fileLJFF, (int) appContextManager.getVersionCode(), 52428800L);
            this.LIZJ = c1294300jg1LJIIL;
            this.LIZLLL = (Map) JavaCalls.getField(c1294300jg1LJIIL, "lruEntries");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe11", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC2333811GGy
    public final void LIZ(List<String> list) {
        this.LJFF.execute(new ARunnableS181S0200000_50(this, list, 14));
    }

    @Override // X.InterfaceC2333811GGy
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final boolean containsKey(String str) {
        try {
            if (this.LIZ.getIfPresent(str) == null && this.LIZIZ.getIfPresent(str) == null) {
                if (!LJ(str)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe11", "con11k", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final File LJFF(Context context) {
        String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append(File.separator);
        sb.append("awemeCache");
        return new File(StringBuilderCache.release(sb));
    }

    public final boolean LJ(String str) {
        Object obj;
        C1294300jg1 c1294300jg1 = this.LIZJ;
        boolean z = false;
        if (c1294300jg1 == null || c1294300jg1.h == null) {
            return false;
        }
        if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isContainsKeyWithLruEntries()) {
            Map<String, Object> map = this.LIZLLL;
            if (map == null || (obj = map.get(str)) == null) {
                return false;
            }
            return ((Boolean) JavaCalls.getField(obj, "readable")).booleanValue();
        }
        try {
            C1294230jfu c1294230jfuLJI = this.LIZJ.LJI(str);
            if (c1294230jfuLJI != null) {
                z = true;
                c1294230jfuLJI.close();
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe11", "con11kfdis3ca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC2333811GGy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.Aweme get(java.lang.String r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r12 = (java.lang.String) r12
            com.google.common.cache.Cache<java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r11.LIZ
            java.lang.Object r7 = r0.getIfPresent(r12)
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7
            if (r7 != 0) goto L20
            com.google.common.cache.Cache<java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r11.LIZIZ
            java.lang.Object r7 = r0.getIfPresent(r12)
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7
            if (r7 == 0) goto L20
            com.google.common.cache.Cache<java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r11.LIZ
            r0.put(r12, r7)
            com.google.common.cache.Cache<java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r11.LIZIZ
            r0.invalidate(r12)
        L20:
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            r8 = 0
            java.lang.String r4 = "c.s.a.u.aw.awe5.ca.awe11"
            if (r7 != 0) goto Lbf
            X.0jg1 r10 = r11.LIZJ
            r9 = 0
            if (r10 == 0) goto L73
            X.1GGo r7 = r11.LJ
            long r0 = r7.LJ
            r2 = 1
            long r0 = r0 + r2
            r7.LJ = r0
            X.0jfu r0 = r10.LJI(r12)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            if (r0 != 0) goto L3e
            goto L70
        L3e:
            java.io.InputStream[] r0 = r0.a     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r0 = r0[r8]     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.Object r7 = r2.readObject()     // Catch: java.lang.Exception -> L58 java.lang.Throwable -> L6a
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7     // Catch: java.lang.Exception -> L58 java.lang.Throwable -> L6a
            com.bytedance.common.utility.io.IOUtils.close(r2)
            if (r7 == 0) goto L74
            com.google.common.cache.Cache<java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r11.LIZ
            r0.put(r12, r7)
            goto L74
        L58:
            r1 = move-exception
            goto L5e
        L5a:
            r0 = move-exception
            goto L6c
        L5c:
            r1 = move-exception
            r2 = r9
        L5e:
            java.lang.String r0 = "gfdis3ca"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r5, r6)     // Catch: java.lang.Throwable -> L6a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L6a
            com.bytedance.common.utility.io.IOUtils.close(r2)
            goto L73
        L6a:
            r0 = move-exception
            r9 = r2
        L6c:
            com.bytedance.common.utility.io.IOUtils.close(r9)
            throw r0
        L70:
            com.bytedance.common.utility.io.IOUtils.close(r9)
        L73:
            r7 = r9
        L74:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get Aweme from diskCache， awemeId = "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "AwemeLruCache"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            if (r7 != 0) goto Lbf
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb6
            r3.<init>()     // Catch: java.lang.Exception -> Lb6
            java.lang.Throwable r0 = new java.lang.Throwable     // Catch: java.lang.Exception -> Lb6
            r0.<init>()     // Catch: java.lang.Exception -> Lb6
            java.lang.String r2 = android.util.Log.getStackTraceString(r0)     // Catch: java.lang.Exception -> Lb6
            int r1 = r2.length()     // Catch: java.lang.Exception -> Lb6
            r0 = 4096(0x1000, float:5.74E-42)
            if (r1 <= r0) goto La6
            java.lang.String r2 = r2.substring(r8, r0)     // Catch: java.lang.Exception -> Lb6
        La6:
            java.lang.String r0 = "error_stack"
            r3.put(r0, r2)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = "aid"
            r3.put(r0, r12)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = "aweme_manager_get_aweme_is_null"
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorCommonLog(r0, r3)     // Catch: java.lang.Exception -> Lb6
            return r7
        Lb6:
            r1 = move-exception
            java.lang.String r0 = "log22awbidisnu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        Lbf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2333701GGn.get(java.lang.Object):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    @Override // X.InterfaceC2333811GGy
    public final void LIZIZ(Aweme aweme, Object obj) {
        this.LIZ.put(obj, aweme);
    }

    @Override // X.InterfaceC2333811GGy
    public final boolean LIZJ(String str, int i) {
        return containsKey(str);
    }

    public final void LJI(final Aweme aweme, final String str, final String str2) throws Throwable {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && !ABManager.getInstance().getBooleanValue(true, "enable_async_put_aweme_disk_cache", 31744, true)) {
            LJII(aweme, str, str2);
        } else {
            this.LJFF.submit(new Runnable() { // from class: X.0UYC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    try {
                        this.d.LJII(aweme, str, str2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.AwemeLruMemoryAndDiskCache$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LJII(Aweme aweme, String str, String reason) throws Throwable {
        ObjectOutputStream objectOutputStream;
        C1294280jfz c1294280jfzLJFF;
        if (this.LIZJ == null) {
            return;
        }
        C2333711GGo c2333711GGo = this.LJ;
        c2333711GGo.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(reason, "finalize")) {
            c2333711GGo.LJI++;
        } else {
            c2333711GGo.LJFF++;
        }
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                c1294280jfzLJFF = this.LIZJ.LJFF(str);
                objectOutputStream = new ObjectOutputStream(c1294280jfzLJFF.LIZJ());
            } catch (Throwable th) {
                th = th;
                objectOutputStream = objectOutputStream2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            objectOutputStream.writeObject(aweme);
            c1294280jfzLJFF.LIZIZ();
            IOUtils.close(objectOutputStream);
        } catch (Exception e2) {
            e = e2;
            objectOutputStream2 = objectOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.ca.awe11", "putdis3ca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IOUtils.close(objectOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(objectOutputStream);
            throw th;
        }
    }
}
