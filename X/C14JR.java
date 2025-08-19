package X;

import android.content.SharedPreferences;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.14JR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14JR implements SharedPreferences.Editor {
    public final Object LIZ = new Object();
    public final Map<String, Object> LIZIZ = new HashMap();
    public boolean LIZJ = false;
    public final /* synthetic */ C14JV LIZLLL;

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        synchronized (this.LIZ) {
            this.LIZJ = true;
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        C14JS c14jsLIZ = LIZ();
        this.LIZLLL.LIZJ(c14jsLIZ, null, null);
        try {
            c14jsLIZ.LJ.await();
            LIZIZ(c14jsLIZ);
            return c14jsLIZ.LJFF;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.sha75", "com11", "java/lang/InterruptedException", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.14JQ] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.14JT, java.lang.Object] */
    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        List listEmptyList;
        try {
            listEmptyList = new ArrayList(((HashMap) this.LIZIZ).keySet());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.sha75", "app1", "java/lang/Exception", ProfileManager.VERSION);
            listEmptyList = Collections.emptyList();
        }
        final C14JS c14jsLIZ = LIZ();
        final ?? r2 = new Runnable() { // from class: X.14JT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                try {
                    c14jsLIZ.LJ.await();
                } catch (InterruptedException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sp.SharedPreferencesImpl$EditorImpl$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        };
        synchronized (C14JP.LIZ) {
            C14JP.LIZJ.add(r2);
        }
        this.LIZLLL.LIZJ(c14jsLIZ, new Runnable() { // from class: X.14JQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r2.run();
                Runnable runnable = r2;
                synchronized (C14JP.LIZ) {
                    C14JP.LIZJ.remove(runnable);
                }
            }
        }, listEmptyList);
        LIZIZ(c14jsLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd A[Catch: all -> 0x00e0, TryCatch #0 {, blocks: (B:16:0x0046, B:18:0x004a, B:20:0x0054, B:22:0x005e, B:23:0x0061, B:24:0x006d, B:26:0x0073, B:29:0x0087, B:31:0x0091, B:33:0x009b, B:36:0x00a2, B:41:0x00bd, B:37:0x00aa, B:39:0x00b4, B:43:0x00c2, B:45:0x00cb, B:46:0x00d4, B:47:0x00d8), top: B:57:0x0046, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C14JS LIZ() {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14JR.LIZ():X.14JS");
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        synchronized (this.LIZ) {
            ((HashMap) this.LIZIZ).put(str, this);
        }
        return this;
    }

    public C14JR(C14JV c14jv) {
        this.LIZLLL = c14jv;
    }

    public final void LIZIZ(final C14JS c14js) {
        List<String> list;
        if (c14js.LIZJ != null && (list = c14js.LIZIZ) != null && list.size() != 0) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                for (int size = c14js.LIZIZ.size() - 1; size >= 0; size--) {
                    String str = c14js.LIZIZ.get(size);
                    for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : c14js.LIZJ) {
                        if (onSharedPreferenceChangeListener != null) {
                            onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.LIZLLL, str);
                        }
                    }
                }
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SharedPreferencesImpl$EditorImpl_notifyListeners");
            transmitHandler.post(new Runnable() { // from class: X.14JU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZIZ(c14js);
                }
            });
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z) {
        synchronized (this.LIZ) {
            ((HashMap) this.LIZIZ).put(str, Boolean.valueOf(z));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f) {
        synchronized (this.LIZ) {
            ((HashMap) this.LIZIZ).put(str, Float.valueOf(f));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i) {
        synchronized (this.LIZ) {
            ((HashMap) this.LIZIZ).put(str, Integer.valueOf(i));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        synchronized (this.LIZ) {
            ((HashMap) this.LIZIZ).put(str, Long.valueOf(j));
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        synchronized (this.LIZ) {
            ((HashMap) this.LIZIZ).put(str, str2);
            if (str2 != null && str2.length() > 500) {
                C0LPP.LIZ(this.LIZLLL.b, str, str2);
            }
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        HashSet hashSet;
        synchronized (this.LIZ) {
            Map<String, Object> map = this.LIZIZ;
            if (set == null) {
                hashSet = null;
            } else {
                hashSet = new HashSet(set);
            }
            ((HashMap) map).put(str, hashSet);
        }
        return this;
    }
}
