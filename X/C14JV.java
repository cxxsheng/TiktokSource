package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* renamed from: X.14JV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14JV implements SharedPreferences {
    public static final Object l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public static long f4150m = 0;
    public static volatile boolean n = false;
    public final File a;
    public final String b;
    public final File c;
    public final Object d;
    public final Object e;
    public Map<String, Object> f;
    public int g;
    public boolean h;
    public final WeakHashMap<SharedPreferences.OnSharedPreferenceChangeListener, Object> i;
    public long j;
    public long k;

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        synchronized (this.d) {
            LIZ();
        }
        return new C14JR(this);
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        HashMap map;
        synchronized (this.d) {
            LIZ();
            map = new HashMap(this.f);
        }
        return map;
    }

    public final void LIZ() throws InterruptedException {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.h) {
            C14JZ.LIZIZ.get().LIZ();
        }
        while (true) {
            z = this.h;
            if (z) {
                break;
            }
            try {
                this.d.wait();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.SharedPreferencesImpl", "awaitLoadedLocked", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() && !n && C997103oM.LIZ.LJ && boolValueOf != null && !boolValueOf.booleanValue() && applicationContext != null && ProcessUtils.isMainProcess(applicationContext)) {
            f4150m += System.currentTimeMillis() - jCurrentTimeMillis;
        }
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this.d) {
            this.i.put(onSharedPreferenceChangeListener, l);
        }
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this.d) {
            this.i.remove(onSharedPreferenceChangeListener);
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        boolean zContainsKey;
        synchronized (this.d) {
            LIZ();
            zContainsKey = this.f.containsKey(str);
        }
        return zContainsKey;
    }

    public static FileOutputStream LIZIZ(File file) {
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.SharedPreferencesImpl", "createFileOutputStream", "java/io/FileNotFoundException", ProfileManager.VERSION);
            if (!file.getParentFile().mkdir()) {
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sp.SharedPreferencesImpl", "createFileOutputStream", "java/io/FileNotFoundException", ProfileManager.VERSION);
                return null;
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        synchronized (this.d) {
            LIZ();
            try {
                Boolean bool = (Boolean) this.f.get(str);
                if (bool != null) {
                    z = bool.booleanValue();
                }
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.SharedPreferencesImpl", "gboo", "java/lang/ClassCastException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return z;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        synchronized (this.d) {
            LIZ();
            try {
                Float f2 = (Float) this.f.get(str);
                if (f2 != null) {
                    f = f2.floatValue();
                }
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.SharedPreferencesImpl", "gfl", "java/lang/ClassCastException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return f;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        synchronized (this.d) {
            LIZ();
            try {
                Integer num = (Integer) this.f.get(str);
                if (num != null) {
                    i = num.intValue();
                }
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.SharedPreferencesImpl", "gint3", "java/lang/ClassCastException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return i;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        synchronized (this.d) {
            LIZ();
            try {
                Long l2 = (Long) this.f.get(str);
                if (l2 != null) {
                    j = l2.longValue();
                }
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.SharedPreferencesImpl", "glon", "java/lang/ClassCastException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        String str3;
        synchronized (this.d) {
            LIZ();
            try {
                str3 = (String) this.f.get(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.SharedPreferencesImpl", "gstr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                str3 = null;
            }
            if (str3 != null) {
                str2 = str3;
            }
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        Set<String> set2;
        synchronized (this.d) {
            LIZ();
            try {
                set2 = (Set) this.f.get(str);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.SharedPreferencesImpl", "getStringSet", "java/lang/ClassCastException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                set2 = null;
            }
            if (set2 != null) {
                set = set2;
            }
        }
        return set;
    }

    public C14JV(String str, File file) {
        Object obj = new Object();
        this.d = obj;
        this.e = new Object();
        this.g = 0;
        this.h = false;
        this.i = new WeakHashMap<>();
        this.a = file;
        this.b = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getPath());
        sb.append(".bak");
        this.c = new File(StringBuilderCache.release(sb));
        this.h = false;
        this.f = null;
        synchronized (obj) {
            this.h = false;
        }
        ThreadMethodProxy.start(new TransmitThread() { // from class: X.14JW
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 243
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C14JW.LIZLLL():void");
            }

            {
                super("SharedPreferencesImpl-load");
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
    
        if (r0 == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C14JS r9, boolean r10) throws java.lang.Throwable {
        /*
            r8 = this;
            java.io.File r0 = r8.a
            boolean r0 = r0.exists()
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L50
            long r2 = r8.k
            long r0 = r9.LIZ
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 >= 0) goto L29
            if (r10 != 0) goto L31
            java.lang.Object r7 = r8.d
            monitor-enter(r7)
            long r2 = r8.j     // Catch: java.lang.Throwable -> L24
            long r0 = r9.LIZ     // Catch: java.lang.Throwable -> L24
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 != 0) goto L21
            r0 = 1
            goto L22
        L21:
            r0 = 0
        L22:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L24
            throw r0
        L27:
            if (r0 != 0) goto L31
        L29:
            r9.LJFF = r4
            java.util.concurrent.CountDownLatch r0 = r9.LJ
            r0.countDown()
            return
        L31:
            java.io.File r0 = r8.c
            boolean r0 = r0.exists()
            if (r0 != 0) goto L4b
            java.io.File r1 = r8.a
            java.io.File r0 = r8.c
            boolean r0 = r1.renameTo(r0)
            if (r0 != 0) goto L50
            r9.LJFF = r5
            java.util.concurrent.CountDownLatch r0 = r9.LJ
            r0.countDown()
            return
        L4b:
            java.io.File r0 = r8.a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r0)
        L50:
            java.io.File r0 = r8.a     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            java.io.FileOutputStream r7 = LIZIZ(r0)     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            if (r7 != 0) goto L60
            r9.LJFF = r5     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            java.util.concurrent.CountDownLatch r0 = r9.LJ     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            r0.countDown()     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            return
        L60:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r9.LIZLLL     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            X.C21759519z4.LIZJ(r0, r7)     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            boolean r0 = X.C14JP.LIZIZ()     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            if (r0 != 0) goto L7f
            java.io.FileDescriptor r0 = r7.getFD()     // Catch: java.lang.Exception -> L73
            r0.sync()     // Catch: java.lang.Exception -> L73
            goto L7f
        L73:
            r6 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sp.SharedPreferencesImpl"
            java.lang.String r2 = "wrtfi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
        L7f:
            r7.close()     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            java.io.File r0 = r8.c     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r0)     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            long r0 = r9.LIZ     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            r8.k = r0     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            r9.LJFF = r4     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            java.util.concurrent.CountDownLatch r0 = r9.LJ     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            r0.countDown()     // Catch: java.io.IOException -> L93 org.xmlpull.v1.XmlPullParserException -> La5
            return
        L93:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sp.SharedPreferencesImpl"
            java.lang.String r2 = "wrtfi"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.io.File r0 = r8.a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r0)
            goto Lb6
        La5:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sp.SharedPreferencesImpl"
            java.lang.String r2 = "wrtfi"
            java.lang.String r1 = "org/xmlpull/v1/XmlPullParserException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.io.File r0 = r8.a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r0)
        Lb6:
            r9.LJFF = r5
            java.util.concurrent.CountDownLatch r0 = r9.LJ
            r0.countDown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14JV.LIZLLL(X.14JS, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.14JX] */
    public final void LIZJ(final C14JS c14js, final C14JQ c14jq, final List list) {
        final boolean z;
        boolean z2 = false;
        if (c14jq == null) {
            z = true;
        } else {
            z = false;
        }
        ?? r4 = new Runnable() { // from class: X.14JX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (this.e.e) {
                    this.e.LIZLLL(c14js, z);
                }
                synchronized (this.e.d) {
                    C14JV c14jv = this.e;
                    c14jv.g--;
                }
                Runnable runnable = c14jq;
                if (runnable != null) {
                    runnable.run();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 > 100) {
                    String str = this.e.b;
                    if (list != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("sp_apply_cost_time", jCurrentTimeMillis2);
                            jSONObject.put("sp_file_name", str);
                            TerminalMonitor.monitorCommonLog("sp_apply_cost", "sp_apply_cost", jSONObject);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.sha41", "mospcosinapp1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        };
        if (z) {
            synchronized (this.d) {
                if (this.g == 1) {
                    z2 = true;
                }
            }
            if (z2) {
                r4.run();
                return;
            }
        }
        C14JP.LIZJ(r4, !z);
    }
}
