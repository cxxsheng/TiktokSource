package X;

import O.O;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0I9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466010I9c implements C0IE0 {
    public static final AtomicBoolean LJI = new AtomicBoolean(false);
    public volatile C466050I9g LIZ;
    public volatile C0I9X LIZIZ;
    public volatile C465950I8w LIZJ;
    public volatile C0IBH LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final InterfaceC466660IBp LJFF;

    @Override // X.C0IE0
    public final void LJI(C466030I9e c466030I9e) {
    }

    @Override // X.C0IE0
    public final C466030I9e LIZLLL() {
        if (this.LIZJ == null) {
            return null;
        }
        return LIZLLL();
    }

    @Override // X.C0IE0
    public final boolean LJFF() {
        if (this.LIZJ != null) {
            return this.LIZJ.LJIIJJI;
        }
        return false;
    }

    @Override // X.C0IE0
    public final String getDid() {
        if (this.LIZJ == null) {
            return null;
        }
        return LIZJ();
    }

    @Override // X.C0IE0
    public final boolean LIZJ() {
        C0I9Q.LIZ("install#activeManually");
        if (this.LIZIZ == null || this.LIZ == null) {
            return false;
        }
        C442550HGw.LJ(new Runnable() { // from class: X.0IAW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0I9X c0i9x = this.a.LIZIZ;
                if (c0i9x != null) {
                    C0I9Q.LIZ("dispatcher#activeManually");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - c0i9x.i >= 900000 && C435470Gve.LIZ(c0i9x.a.LIZJ)) {
                        c0i9x.i = jCurrentTimeMillis;
                        c0i9x.LIZ(new C0I9Z(c0i9x.a, c0i9x.e));
                        return;
                    }
                    return;
                }
                C0I9Q.LJ(new RuntimeException("active failed"));
            }
        }, this.LIZ.LIZ());
        return true;
    }

    public final void LJIILIIL() {
        if (!C466460IAv.LIZ(this.LIZ.LIZJ, this.LIZ).getBoolean("_install_started_v2", false)) {
            C466460IAv.LIZ(this.LIZ.LIZJ, this.LIZ).edit().putBoolean("_install_started_v2", true).apply();
        }
    }

    @Override // X.C0IE0
    public final void start() {
        if (this.LIZIZ != null && this.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("install#start aid : ");
            sb.append(this.LIZ.LIZ);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
            C442550HGw.LJ(new Runnable() { // from class: X.0IBR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIL(false);
                }
            }, this.LIZ.LIZ());
            LJIILIIL();
            return;
        }
        throw new RuntimeException("please init first");
    }

    public C466010I9c(C466190I9u c466190I9u) {
        this.LJFF = c466190I9u;
    }

    @Override // X.C0IE0
    public final void LIZIZ(final Account account) {
        if (this.LIZ == null) {
            return;
        }
        C442550HGw.LJ(new Runnable() { // from class: X.0I9A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.LIZ != null) {
                    this.b.LIZ.LJJI = account;
                }
                C0I99 c0i99 = (C0I99) C465940I8v.LIZ(C0I99.class, String.valueOf(this.b.LIZ.LIZ));
                if (c0i99 != null) {
                    c0i99.LIZIZ(account);
                }
            }
        }, this.LIZ.LIZ());
    }

    @Override // X.C0IE0
    public final boolean LJIIIIZZ(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (this.LIZJ != null) {
            C465950I8w c465950I8w = this.LIZJ;
            if (c465950I8w.LJIIJ && (jSONObject2 = c465950I8w.LJIIIIZZ) != null) {
                C440250H8a.LJ(jSONObject, jSONObject2);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0IE0
    public final void LIZ(final C0IBU c0ibu) {
        C0I9Q.LIZ("install#changeUriRuntimeAndReInstall");
        if (this.LIZIZ != null && this.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeUriRuntimeAndReInstall ");
            sb.append(c0ibu);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
            C442550HGw.LJ(new Runnable() { // from class: X.0IAb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.LJ.get()) {
                        this.b.LIZIZ.LJ(c0ibu, false, true);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not start yet,start it ");
                    sb2.append(c0ibu);
                    C0I9Q.LIZ(StringBuilderCache.release(sb2));
                    this.b.LIZIZ.LIZIZ(c0ibu, true);
                    this.b.LJIIL(true);
                    this.b.LJIILIIL();
                }
            }, this.LIZ.LIZ());
            return;
        }
        C0I9Q.LJ(new RuntimeException("not init yet"));
    }

    @Override // X.C0IE0
    public final void LJ(final C0IBU c0ibu) {
        C0I9Q.LIZ("install#clearInstallInfoWhenSwitchChildMode");
        if (this.LIZIZ != null && this.LIZ != null && this.LIZJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearInstallInfoWhenSwitchChildMode ");
            sb.append(c0ibu);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
            C442550HGw.LJ(new Runnable() { // from class: X.0I9n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZIZ.LIZIZ(c0ibu, false);
                    C465950I8w c465950I8w = this.b.LIZJ;
                    c465950I8w.getClass();
                    C0I99 c0i99 = (C0I99) C465940I8v.LIZ(C0I99.class, String.valueOf(c465950I8w.LJFF.LIZ));
                    if (c0i99 != null) {
                        c0i99.clearAll();
                    }
                    C454740Hld.LIZ(c465950I8w.LJ, c465950I8w.LJFF);
                    C0IB9.LIZ = new C0IB1();
                    C465950I8w c465950I8w2 = this.b.LIZJ;
                    c465950I8w2.LJI();
                    C0IBH c0ibh = c465950I8w2.LJIILIIL;
                    if (c0ibh != null) {
                        c0ibh.LIZ(new C0IBM(c465950I8w2.LJIIIIZZ));
                    }
                    c465950I8w2.LJIIIZ();
                }
            }, this.LIZ.LIZ());
            return;
        }
        C0I9Q.LJ(new RuntimeException("not init yet"));
    }

    @Override // X.C0IE0
    public final void LJII(Map map) {
        boolean z;
        if (this.LIZJ != null) {
            loop0: while (true) {
                z = false;
                for (Map.Entry entry : ((HashMap) map).entrySet()) {
                    String str = (String) entry.getKey();
                    if (LJIIJJI(entry.getValue(), str) || z) {
                        z = true;
                    }
                }
            }
            if (z && this.LIZLLL != null) {
                this.LIZLLL.LIZ(new C0IBM(this.LIZJ.LJIIIIZZ));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0IAg] */
    public final void LJIIL(boolean z) {
        if (this.LIZIZ != null && this.LIZ != null) {
            if (this.LJ.getAndSet(true)) {
                return;
            }
            C0I9S c0i9s = (C0I9S) C465940I8v.LIZ(C0I9S.class, this.LIZ.LIZ());
            if (c0i9s != null) {
                c0i9s.start();
            }
            LJIIJ();
            final C0I9X c0i9x = this.LIZIZ;
            c0i9x.LJFF(c0i9x.e, z);
            if (c0i9x.a.LJIILL) {
                ?? r2 = new Runnable() { // from class: X.0IAg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c0i9x.f.compareAndSet(false, true)) {
                            C0I9X c0i9x2 = c0i9x;
                            c0i9x2.LIZ(new C0I9Z(c0i9x2.a, c0i9x2.e));
                        }
                    }
                };
                C466290IAe c466290IAe = (C466290IAe) c0i9x.d;
                c466290IAe.d = new C0IBC(c0i9x, r2);
                if (c466290IAe.c) {
                    C0I9Q.LIZ("dispatcher#active isActive");
                    r2.run();
                }
            }
            C466020I9d c466020I9d = new C466020I9d(this.LIZ.LIZJ);
            C466050I9g c466050I9g = this.LIZ;
            c466020I9d.LIZIZ = c466050I9g;
            if (c466050I9g != null) {
                String strValueOf = String.valueOf(c466050I9g.LIZ);
                C466290IAe c466290IAe2 = C0IAF.LIZ;
                C466190I9u.LJI(strValueOf).LIZIZ(true, c466020I9d);
                return;
            }
            return;
        }
        throw new RuntimeException("please init first");
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [X.0I8w] */
    @Override // X.C0IE0
    public final void LJIIJJI(final C466050I9g c466050I9g, final C0IBU c0ibu) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main process install#init：aid: ");
        sb.append(c466050I9g.LIZ);
        C0I9Q.LIZ(StringBuilderCache.release(sb));
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZ = c466050I9g;
                if (TextUtils.equals(c466050I9g.LJI, "local_test")) {
                    try {
                        C465940I8v.LIZIZ(C0I9S.class, (C0I9S) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdinstall.nu.NUModeServiceImpl").getConstructor(C466050I9g.class).newInstance(c466050I9g), String.valueOf(c466050I9g.LIZ));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bdinstall.InstallServiceImpl", "in", "java/lang/Throwable", ProfileManager.VERSION);
                        C0I9Q.LIZIZ("not find new user mode impl ,ignore");
                    }
                }
                final Context context = c466050I9g.LIZJ;
                this.LIZJ = new C0I9B(context, c0ibu, c466050I9g) { // from class: X.0I8w
                    @Override // X.C0I9B
                    public final void LJII() {
                        boolean zLIZ;
                        super.LJII();
                        C466050I9g c466050I9g2 = this.LJFF;
                        if (c466050I9g2.LJJJI) {
                            zLIZ = C0IAF.LIZIZ.LIZJ.LIZ();
                        } else {
                            String strValueOf = String.valueOf(c466050I9g2.LIZ);
                            C466290IAe c466290IAe = C0IAF.LIZ;
                            zLIZ = C466190I9u.LJI(strValueOf).LIZJ.LIZ();
                        }
                        if (zLIZ) {
                            Oaid.instance(this.LJ).LIZJ();
                        }
                    }

                    @Override // X.C0I9B
                    public final void LJIIJ() {
                        super.LJIIJ();
                        C466050I9g c466050I9g2 = this.LJFF;
                        if (!c466050I9g2.LJJIJIIJI && c466050I9g2.LJJIJIIJIL) {
                            if (C442370HGe.LJ() && this.LJ.getApplicationInfo().targetSdkVersion >= 30) {
                                C0I9Q.LIZ("target r, not clean");
                                return;
                            }
                            String strLIZ = this.LJFF.LIZ();
                            C442550HGw.LIZJ(strLIZ).execute(new Runnable(this.LJFF) { // from class: X.0HLd
                                public CallbackRunnable _d_p;
                                public final C466050I9g a;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String strLIZLLL;
                                    ArrayList arrayList = new ArrayList();
                                    try {
                                        if (this.a.LJJIIZI) {
                                            strLIZLLL = "device_id";
                                        } else {
                                            strLIZLLL = C443650HLc.LIZLLL();
                                        }
                                        new StringBuilder();
                                        arrayList.add(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(this.a.LIZJ).getParent(), "/", strLIZLLL));
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.bdinstall.loa.DeprecatedFileCleaner", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                                    }
                                    if (!this.a.LJJIIZI) {
                                        try {
                                            new StringBuilder();
                                            arrayList.add(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath(), C443650HLc.LIZ("L0FuZHJvaWQvZGF0YS9jb20uc25zc2RrLmFwaS9ieXRlZGFuY2U=")));
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.bdinstall.loa.DeprecatedFileCleaner", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                                        }
                                        try {
                                            new StringBuilder();
                                            arrayList.add(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath(), "/", C443650HLc.LIZLLL()));
                                        } catch (Throwable th4) {
                                            CatcherTrace.reportThrowable(th4, "c.b.bdinstall.loa.DeprecatedFileCleaner", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                                        }
                                    }
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        String str = (String) it.next();
                                        try {
                                            IOUtils.deletePath(str);
                                            new StringBuilder();
                                            C0I9Q.LIZLLL(O.C("dt ", str));
                                        } catch (Throwable th5) {
                                            CatcherTrace.reportThrowable(th5, "c.b.bdinstall.loa.DeprecatedFileCleaner", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                                        }
                                    }
                                }

                                {
                                    this.a = c466050I9g;
                                }
                            });
                        }
                    }
                };
                this.LIZJ.LJIILIIL = this.LIZLLL;
                C465950I8w c465950I8w = this.LIZJ;
                C466290IAe c466290IAe = C0IAF.LIZ;
                this.LIZIZ = new C0I9X(c0ibu, c466050I9g, c465950I8w);
                this.LIZIZ.j = this.LIZLLL;
                this.LIZJ.LJIIZILJ = this.LIZIZ;
                C465940I8v.LIZIZ(C0IBO.class, new AbstractC457260Hph(c466050I9g, c0ibu) { // from class: X.0Hpi
                    public final Context LIZ;
                    public volatile C0IBU LIZIZ;
                    public volatile C466050I9g LIZJ;

                    @Override // X.AbstractC457260Hph
                    public final String LIZJ() {
                        return LIZIZ(this.LIZ).getString("device_token", null);
                    }

                    {
                        this.LIZJ = c466050I9g;
                        this.LIZ = c466050I9g.LIZJ;
                        this.LIZIZ = c0ibu;
                    }

                    @Override // X.C0IBO
                    public final void LIZIZ(String str, C0IBU c0ibu2) {
                        SharedPreferences sharedPreferencesLIZ;
                        this.LIZIZ = c0ibu2;
                        if (c0ibu2 != null && (sharedPreferencesLIZ = c0ibu2.LIZ(this.LIZJ)) != null) {
                            sharedPreferencesLIZ.edit().putString("device_token", str).apply();
                        }
                        C0HH5.LIZ(this.LIZ).LIZJ(this.LIZJ.LIZ(), "device_token", str);
                    }
                }, String.valueOf(c466050I9g.LIZ));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init ：");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C0I9Q.LIZ(StringBuilderCache.release(sb2));
    }

    @Override // X.C0IE0
    public final void LJIIIZ(Context context, Map map, boolean z) {
        C0I9X c0i9x;
        C0I9Y c0i9y;
        SharedPreferences.Editor editorEdit = C466460IAv.LIZ(context, this.LIZ).edit();
        if (this.LIZJ != null) {
            boolean z2 = false;
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!LJIIJJI(str2, str) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (editorEdit != null) {
                    editorEdit.putString(str, str2);
                }
            }
            if (editorEdit != null) {
                editorEdit.apply();
            }
            if (z2) {
                if (z && this.LIZIZ != null && (c0i9y = (c0i9x = this.LIZIZ).g) != null) {
                    c0i9x.LJII(c0i9y, true);
                }
                if (this.LIZLLL != null) {
                    this.LIZLLL.LIZ(new C0IBM(this.LIZJ.LJIIIIZZ));
                }
            }
        }
    }

    @Override // X.C0IE0
    public final void LJIIJ(final C0IBU c0ibu, long j, InterfaceC466510IBa interfaceC466510IBa) {
        C0I9Q.LIZ("install#resetInstallInfoWhenSwitchChildMode");
        if (this.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resetInstallInfoWhenSwitchChildMode ");
            sb.append(c0ibu);
            C0I9Q.LIZ(StringBuilderCache.release(sb));
            final C0IAQ c0iaq = new C0IAQ(j, interfaceC466510IBa, this.LIZ);
            ((C466190I9u) this.LJFF).LIZIZ(false, c0iaq);
            c0iaq.LIZJ.postDelayed(new Runnable() { // from class: X.0IBA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC466510IBa interfaceC466510IBa2 = c0iaq.LIZIZ;
                    if (interfaceC466510IBa2 != null) {
                        interfaceC466510IBa2.onTimeout();
                        c0iaq.LIZIZ();
                    }
                    c0iaq.LIZIZ = null;
                }
            }, c0iaq.LIZ);
            if (this.LIZ != null) {
                C442550HGw.LJ(new Runnable() { // from class: X.0IAc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.b.LJ.get()) {
                            this.b.LIZIZ.LJ(c0ibu, true, false);
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("not start yet,start it ");
                        sb2.append(c0ibu);
                        C0I9Q.LIZ(StringBuilderCache.release(sb2));
                        this.b.LIZIZ.LIZIZ(c0ibu, false);
                        this.b.LJIIL(true);
                        this.b.LJIILIIL();
                    }
                }, this.LIZ.LIZ());
                return;
            }
            return;
        }
        C0I9Q.LJ(new RuntimeException("not init yet"));
    }
}
