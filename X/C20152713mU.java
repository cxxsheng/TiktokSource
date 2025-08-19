package X;

import Y.ARunnableS376S0100000_40;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.power.ab.IMPowerStatisticExp;
import com.ss.android.ugc.aweme.power.sleep.SleepMode;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13mU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20152713mU implements InterfaceC1287850jVc, InterfaceC1288270jWI {

    /* renamed from: t, reason: collision with root package name */
    public static volatile C20152713mU f4112t;
    public static final long u;
    public boolean a;
    public C20159613nb b;
    public String c;
    public String d;
    public String e;
    public final HashMap<String, C20153613md> f = new HashMap<>();
    public C20153613md g = null;
    public C20153213mZ h = C20153213mZ.LJI;
    public final List<C20153213mZ> i = new ArrayList();
    public final List<C20153213mZ> j = new ArrayList();
    public final List<C20153213mZ> k = new ArrayList();
    public final List<C20153213mZ> l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final HashSet<String> f4113m = new HashSet<>();
    public boolean n = false;
    public int o = 0;
    public HandlerC20153313ma p = null;
    public WeakReference<Activity> q = null;
    public final List<InterfaceC20037813Lp> r = new ArrayList();
    public InterfaceC773600UGd s = null;

    static {
        if (C20155313mu.LIZLLL == -1) {
            C20155313mu.LIZLLL = ABManager.getInstance().getIntValue(true, "power_scene_delay", 31744, LivePhotoEditExperiments.DEFAULT);
        }
        u = C20155313mu.LIZLLL;
    }

    public static C20152713mU LJI() {
        if (f4112t == null) {
            synchronized (C20152713mU.class) {
                if (f4112t == null) {
                    f4112t = new C20152713mU();
                }
            }
        }
        return f4112t;
    }

    public final synchronized Activity LIZLLL() {
        WeakReference<Activity> weakReference = this.q;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final String LJ() {
        if (this.f4113m.contains("background")) {
            return "background";
        }
        String str = this.c;
        if (str != null && !str.equals("unknown")) {
            return this.c;
        }
        return this.d;
    }

    public final synchronized boolean LJIILIIL() {
        String str;
        String str2;
        boolean z;
        boolean z2;
        String str3 = this.d;
        C20153613md c20153613md = this.g;
        String str4 = null;
        if (c20153613md == null) {
            str = null;
            str2 = null;
        } else {
            str = c20153613md.LIZ;
            str2 = c20153613md.LIZIZ;
            str4 = c20153613md.LIZJ;
        }
        C20153213mZ c20153213mZLJFF = LJFF(str3, str, str2, str4);
        C20153213mZ c20153213mZ = this.h;
        z = true;
        if (c20153213mZ != null && c20153213mZ == c20153213mZLJFF) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (str3 == null || str3.equals(this.e)) {
            z = z2;
            if (z) {
            }
        } else {
            this.e = str3;
        }
        C20153213mZ c20153213mZ2 = this.h;
        if (c20153213mZ2 != null && "homepage_hot".equals(c20153213mZ2.LIZ)) {
            C13WZ.a.getClass();
            C13WZ.LIZ(2);
        }
        this.h = c20153213mZLJFF;
        this.c = c20153213mZLJFF.LIZ;
        return z;
    }

    public final C20153613md LJII(String str) {
        if (str != null && !str.isEmpty()) {
            C20153613md c20153613md = this.f.get(str);
            if (c20153613md == null) {
                C20153613md c20153613md2 = new C20153613md();
                this.f.put(str, c20153613md2);
                return c20153613md2;
            }
            return c20153613md;
        }
        return null;
    }

    public final void LJIIL(long j) {
        if (!this.a) {
            return;
        }
        if (QmiHandler.hasMessages2(this.p, 1)) {
            QmiHandler.removeMessages2(this.p, 1);
        }
        sendEmptyMessageDelayed(1, j);
    }

    @Override // X.InterfaceC1288270jWI
    public final void LIZ(boolean z) {
        if (z) {
            if (!this.f4113m.contains("comment_show")) {
                this.f4113m.add("comment_show");
            }
        } else if (this.f4113m.contains("comment_show")) {
            this.f4113m.remove("comment_show");
        }
        LJIIL(u);
    }

    public final synchronized void LJIIIIZZ(InterfaceC20037813Lp interfaceC20037813Lp) {
        if (interfaceC20037813Lp != null) {
            if (!((ArrayList) this.r).contains(interfaceC20037813Lp)) {
                ((ArrayList) this.r).add(interfaceC20037813Lp);
                if (this.a) {
                    C20153213mZ c20153213mZ = this.h;
                    if (c20153213mZ == null) {
                        c20153213mZ = C20153213mZ.LJI;
                    }
                    interfaceC20037813Lp.LIZJ(this.d, c20153213mZ.LIZ);
                }
            }
        }
    }

    public final synchronized void LJIIIZ(WeakReference<Activity> weakReference) {
        C20159613nb c20159613nb;
        if (weakReference == null) {
            this.q = null;
        } else {
            this.q = weakReference;
            if ("com.ss.android.ugc.aweme.main.MainActivity".equals(this.d) && (c20159613nb = this.b) != null && !c20159613nb.LIZ) {
                C20038213Lt.LIZ().LIZJ(new ARunnableS376S0100000_40(c20159613nb, 22));
            }
            InterfaceC773600UGd interfaceC773600UGd = this.s;
            if (interfaceC773600UGd != null) {
                try {
                    ((SleepMode) interfaceC773600UGd).LJII(this.q.get());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.sce8", "seacobj", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void LJIIJ(boolean z) {
        boolean z2;
        if (C13LX.LJIJ == -1) {
            C13LX.LJIJ = ABManager.getInstance().getIntValue(true, "fix_power_scene_live", 31744, 0);
        }
        if (C13LX.LJIJ == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (z) {
                this.o++;
            } else {
                int i = this.o - 1;
                this.o = i;
                if (i < 0) {
                    this.o = 0;
                }
            }
            if (this.o > 0) {
                if (!this.n) {
                    this.n = true;
                    this.f4113m.add("live_play");
                    LJIIL(u);
                    return;
                }
                return;
            }
            if (!this.n) {
                return;
            }
            this.n = false;
            this.f4113m.remove("live_play");
            LJIIL(u);
            return;
        }
        this.n = z;
        if (z) {
            this.f4113m.add("live_play");
        } else {
            this.f4113m.remove("live_play");
        }
        LJIIL(u);
    }

    public final void LJIIJJI(boolean z) {
        if (!((Boolean) IMPowerStatisticExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (z) {
            if (!this.f4113m.contains("xrtc_full") && !this.f4113m.contains("xrtc_window")) {
                this.f4113m.add("xrtc_full");
            } else {
                return;
            }
        } else {
            this.f4113m.remove("xrtc_full");
            this.f4113m.remove("xrtc_window");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xrtcPower, setXrtcState enterRoom =");
        sb.append(z);
        sb.append(", mStateList size = ");
        sb.append(this.f4113m.size());
        IMLog.i(StringBuilderCache.release(sb));
        Iterator<String> it = this.f4113m.iterator();
        while (it.hasNext()) {
            String next = it.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("xrtcPower, setXrtcState enterRoom =");
            sb2.append(z);
            sb2.append(", each = ");
            sb2.append(next);
            IMLog.i(StringBuilderCache.release(sb2));
        }
        LJIIL(u);
    }

    public final synchronized void LIZIZ(String str, C20153213mZ c20153213mZ) {
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC20037813Lp) it.next()).LIZJ(str, c20153213mZ.LIZ);
        }
    }

    @Override // X.InterfaceC1287850jVc
    public final void LIZJ(String str, String str2) {
        C20153613md c20153613mdLJII;
        if (str2 != null && !str2.isEmpty() && str != null && !str.isEmpty() && (c20153613mdLJII = LJII(str)) != null) {
            c20153613mdLJII.LIZJ = str2;
            LJIIL(u);
        }
    }

    public final void LJIILJJIL(String str, String str2) {
        C20153613md c20153613mdLJII;
        if (str2 != null && !str2.isEmpty() && str != null && !str.isEmpty() && (c20153613mdLJII = LJII(str)) != null) {
            c20153613mdLJII.LIZ = str2;
            LJIIL(u);
        }
    }

    public final synchronized C20153213mZ LJFF(String str, String str2, String str3, String str4) {
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            C20153213mZ c20153213mZ = (C20153213mZ) it.next();
            if (c20153213mZ.LIZIZ(str, str2, str3, str4, this.f4113m)) {
                return c20153213mZ;
            }
        }
        Iterator it2 = ((ArrayList) this.i).iterator();
        while (it2.hasNext()) {
            C20153213mZ c20153213mZ2 = (C20153213mZ) it2.next();
            if (c20153213mZ2.LIZIZ(str, str2, str3, str4, this.f4113m)) {
                return c20153213mZ2;
            }
        }
        Iterator it3 = ((ArrayList) this.l).iterator();
        while (it3.hasNext()) {
            C20153213mZ c20153213mZ3 = (C20153213mZ) it3.next();
            if (c20153213mZ3.LIZIZ(str, str2, str3, str4, this.f4113m)) {
                return c20153213mZ3;
            }
        }
        Iterator it4 = ((ArrayList) this.k).iterator();
        while (it4.hasNext()) {
            C20153213mZ c20153213mZ4 = (C20153213mZ) it4.next();
            if (c20153213mZ4.LIZIZ(str, str2, str3, str4, this.f4113m)) {
                return c20153213mZ4;
            }
        }
        return C20153213mZ.LJI;
    }
}
