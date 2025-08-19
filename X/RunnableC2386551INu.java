package X;

import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.tab.mob.MainPageMobHelperNewProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.1INu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class RunnableC2386551INu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2386501INp a;
    public final /* synthetic */ Map<String, Object> b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public RunnableC2386551INu(C2386501INp c2386501INp, Map<String, ? extends Object> map, boolean z, boolean z2) {
        this.a = c2386501INp;
        this.b = map;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2386531INs interfaceC2386531INs = C2386521INr.LIZ;
        C2386501INp c2386501INp = this.a;
        MainPageMobHelperNewProxy.LIZ.LJIIJ(C2386501INp.LIZ(this.a, null, null, null, 0, 0, null, 0, 0, null, 0, 0L, null, 0L, 0, null, null, null, null, null, 0, 0L, null, null, C2386521INr.LJIILIIL(c2386501INp.LIZ, MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB, new C1BKW(c2386501INp.LIZIZ, c2386501INp.LIZJ, c2386501INp.LJI, MainPageMobHelperNewProxy.LJII)), null, null, -67108865), this.b, this.c, this.d);
    }
}
