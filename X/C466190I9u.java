package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.BDInstallProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0I9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466190I9u implements InterfaceC466660IBp {
    public static final Map<String, C466190I9u> LJIIL = new ConcurrentHashMap();
    public static final AtomicInteger LJIILIIL = new AtomicInteger(0);
    public volatile C466050I9g LIZ;
    public volatile InterfaceC466650IBo LIZIZ;
    public final C466200I9v LJIIIIZZ;
    public final C466410IAq LJIIIZ;
    public final C0IBH LJIIJ;
    public volatile InterfaceC465960I8x LIZJ = new C0I90();
    public final C0IAG LIZLLL = new C0IAG();
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final C0IB7 LJI = new C0IB7();
    public final C0IAX LJII = new C0IB2<C0IE0>() { // from class: X.0IAX
        @Override // X.C0IB2
        public final C0IE0 LIZ(Object[] objArr) {
            if (C440250H8a.LJI((Context) objArr[0])) {
                C466010I9c c466010I9c = new C466010I9c(this.LIZIZ);
                Context applicationContext = (Context) objArr[0];
                if (!(applicationContext instanceof Application) && applicationContext != null) {
                    applicationContext = applicationContext.getApplicationContext();
                }
                Application application = (Application) applicationContext;
                if (application != null && C466010I9c.LJI.compareAndSet(false, true)) {
                    application.registerActivityLifecycleCallbacks(C0IAF.LIZ);
                }
                c466010I9c.LIZLLL = this.LIZIZ.LJIIJ;
                return c466010I9c;
            }
            C466100I9l c466100I9l = new C466100I9l(this.LIZIZ);
            c466100I9l.LIZIZ = this.LIZIZ.LJIIJ;
            return c466100I9l;
        }
    };
    public final C466160I9r LJIIJJI = new AbstractC442510HGs<C466030I9e>() { // from class: X.0I9r
        @Override // X.AbstractC442510HGs
        public final C466030I9e LIZ(Object[] objArr) {
            Context context = (Context) objArr[0];
            C466020I9d c466020I9d = new C466020I9d(context);
            C466030I9e c466030I9eLIZIZ = null;
            try {
                String string = KevaSpAopHook.getSharedPreferences(context, "ug_install_op_pref", 0).getString("install_info", null);
                if (TextUtils.isEmpty(string) && C440250H8a.LIZLLL) {
                    string = c466020I9d.LIZIZ();
                }
                c466030I9eLIZIZ = C466030I9e.LIZIZ(string);
                return c466030I9eLIZIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.OpInstallOptionsHelper", "getSavedInstallInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return c466030I9eLIZIZ;
            }
        }
    };

    public final boolean LIZJ() {
        if (this == C0IAF.LIZIZ || this.LIZ != null) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        if (!this.LJ.get()) {
            this.LJFF.set(true);
            return false;
        }
        Context contextLJ = LJ();
        if (contextLJ == null) {
            return false;
        }
        return LIZIZ(contextLJ).LIZJ();
    }

    public final Integer LIZLLL() {
        if (this.LIZ != null) {
            return Integer.valueOf(this.LIZ.LIZ);
        }
        if (this.LIZIZ != null) {
            return Integer.valueOf(((C466720IBv) this.LIZIZ).LIZ.getAid());
        }
        return null;
    }

    public final Context LJ() {
        if (this.LIZ != null && this.LIZ.LIZJ != null) {
            return this.LIZ.LIZJ;
        }
        if (this.LIZIZ != null && ((C466720IBv) this.LIZIZ).LIZ.getContext() != null) {
            return ((C466720IBv) this.LIZIZ).LIZ.getContext();
        }
        return BDInstallProvider.getFallbackContext();
    }

    public final C466030I9e LJFF() {
        if (this.LIZ != null && this.LIZ.LIZJ != null) {
            return LIZIZ(this.LIZ.LIZJ).LIZLLL();
        }
        C0I9Q.LIZIZ("BDInstall#getInstallInfo error, not init yet!");
        Context contextLJ = LJ();
        if (contextLJ == null) {
            return null;
        }
        return LIZIZ(contextLJ);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0IAX] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0I9r] */
    public C466190I9u() {
        LJIILIIL.incrementAndGet();
        this.LJIIIIZZ = new C466200I9v(this);
        this.LJIIIZ = new C466410IAq();
        this.LJIIJ = new C0IBH();
    }

    public static C466190I9u LJI(String str) {
        return (C466190I9u) ((ConcurrentHashMap) LJIIL).get(str);
    }

    public final void LIZIZ(boolean z, InterfaceC466540IBd interfaceC466540IBd) {
        this.LJIIJ.LIZIZ(z, new C0IBG(interfaceC466540IBd));
    }

    public final void LJII(C466050I9g c466050I9g, C0IBU c0ibu) {
        boolean z;
        synchronized (this) {
            Map<String, C466190I9u> map = LJIIL;
            if (!((ConcurrentHashMap) map).containsKey(String.valueOf(c466050I9g.LIZ))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("instance init ");
                sb.append(c466050I9g.LIZ);
                C0I9Q.LIZ(StringBuilderCache.release(sb));
                ((ConcurrentHashMap) map).put(String.valueOf(c466050I9g.LIZ), this);
                if (this == C0IAF.LIZIZ) {
                    z = true;
                } else {
                    z = false;
                }
                c466050I9g.LJJJI = z;
                this.LIZ = c466050I9g;
                this.LJIIJ.LJ = this.LIZ.LIZ();
                C0I90 c0i90 = c466050I9g.LJIJJLI;
                if (c0i90 != null) {
                    this.LIZJ = c0i90;
                }
                InterfaceC453450HjY interfaceC453450HjY = c466050I9g.LJIJI;
                if (interfaceC453450HjY != null) {
                    String strValueOf = String.valueOf(c466050I9g.LIZ);
                    ConcurrentHashMap<String, InterfaceC453450HjY> concurrentHashMap = C453310HjK.LIZJ;
                    if (!concurrentHashMap.containsKey(strValueOf)) {
                        concurrentHashMap.put(strValueOf, interfaceC453450HjY);
                    }
                }
                if (c466050I9g.LJJIJLIJ) {
                    this.LJIIIIZZ.LJI = C437960Gzf.LIZ(c466050I9g.LIZJ);
                    C437960Gzf.LJ.incrementAndGet();
                    C0I9Q.LIZ("NetworkStatusProvider increment reference count");
                }
                LIZIZ(c466050I9g.LIZJ).LJIIJJI(c466050I9g, c0ibu);
                this.LJ.set(true);
                if (this.LJFF.get()) {
                    LIZ();
                }
            }
        }
    }
}
