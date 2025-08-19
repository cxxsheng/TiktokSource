package X;

import Y.ARunnableS157S0200000_20;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS56S1100000_50;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.setting.Config;
import com.bytedance.pia.core.tracing.EventName;
import com.bytedance.pia.core.tracing.OnlineTracing;
import com.bytedance.pia.core.utils.DefaultResourceLoader;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1GBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2332381GBl extends C1FSB {
    public static Context LJIJJLI;
    public final Config LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Uri LJI;
    public final String LJII;
    public final C1GC9 LJIIIIZZ = new C1GC9();
    public final C2332371GBk LJIIIZ;
    public final C1G1A LJIIJ;
    public final InterfaceC410580Fwb LJIIJJI;
    public final String LJIIL;
    public final Object LJIILIIL;
    public final Map<String, ?> LJIILJJIL;
    public final C1GBN LJIILL;
    public final C1GCD LJIILLIIL;
    public final C1GCJ LJIIZILJ;
    public final OnlineTracing LJIJ;
    public final C2332211GAu LJIJI;
    public final C1GBE LJIJJ;

    public final void LIZLLL(C1G1G<Set<PiaMethod<?, ?>>> c1g1g) {
        if (c1g1g != null) {
            try {
                Set<PiaMethod<?, ?>> setCreate = c1g1g.create(this.LJIILIIL);
                if (setCreate != null) {
                    for (PiaMethod<?, ?> piaMethod : setCreate) {
                        C1GC9 c1gc9 = this.LJIIIIZZ;
                        c1gc9.getClass();
                        ThreadUtil.LIZJ(new ARunnableS181S0200000_50(c1gc9, piaMethod, 6));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.pia3", "inibr", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Runtime] create bridge method error:", th);
            }
        }
    }

    public final void LJ(List<C1G1G<C0WA5>> list) {
        if (list == null) {
            return;
        }
        Iterator<C1G1G<C0WA5>> it = list.iterator();
        while (it.hasNext()) {
            try {
                C0WA5 c0wa5Create = it.next().create(this.LJIILIIL);
                if (c0wa5Create != null) {
                    C2332371GBk c2332371GBk = this.LJIIIZ;
                    c2332371GBk.getClass();
                    ThreadUtil.LIZLLL(new ARunnableS157S0200000_20(c2332371GBk, c0wa5Create, 12));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.pia3", "inimet2", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Runtime] create MetricsObserver error:", th);
            }
        }
    }

    public C2332381GBl(Uri uri, String str, String str2, Object obj, DefaultResourceLoader defaultResourceLoader, InterfaceC410580Fwb interfaceC410580Fwb, String str3, Config config, Map map, C1GB2 c1gb2, C2332211GAu c2332211GAu, C1GBE c1gbe) {
        long jLIZ;
        C1GCJ c1gcj = new C1GCJ();
        this.LJIIZILJ = c1gcj;
        C1GB8 c1gb8 = OnlineTracing.LJIIZILJ;
        synchronized (OnlineTracing.class) {
            jLIZ = OnlineTracing.LJIIZILJ.LIZ(str);
        }
        C1GC4 c1gc4 = new C1GC4(c1gcj, EventName.NavigateStart, jLIZ == 0 ? System.currentTimeMillis() : jLIZ);
        c1gc4.LIZLLL.put("url", uri.toString());
        c1gc4.LIZ();
        this.LIZLLL = config;
        this.LJ = str2;
        this.LJFF = str;
        if (uri.getQueryParameterNames().contains("_pia_")) {
            this.LJI = uri;
        } else {
            this.LJI = C029N.LIZ(uri);
        }
        this.LJII = C029N.LJ(uri, null);
        this.LJIILIIL = obj;
        this.LJIIJ = defaultResourceLoader;
        this.LJIIJJI = interfaceC410580Fwb;
        C2332371GBk c2332371GBk = new C2332371GBk(uri.toString());
        this.LJIIIZ = c2332371GBk;
        LIZJ(c2332371GBk);
        this.LJIILJJIL = map;
        this.LJIILL = new C1GBN(str);
        this.LJIILLIIL = new C1GCD(c1gb2);
        this.LJIJ = new OnlineTracing(str);
        this.LJIJI = c2332211GAu;
        this.LJIJJ = c1gbe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0HJ1.LIZ);
        sb.append(" ");
        sb.append(str3);
        this.LJIIL = StringBuilderCache.release(sb);
        ThreadUtil.LIZLLL(new ARunnableS56S1100000_50((C2332391GBm) this, str2, 0));
    }
}
