package X;

import Y.ARunnableS376S0100000_40;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;

/* renamed from: X.13LV, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13LV extends C13LR implements InterfaceC20154813mp {
    public final Keva j;
    public Long k;
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    public Long f4085m;
    public Integer n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final C13LW r;
    public final C13LW s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4086t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public String y;

    @Override // X.InterfaceC20154813mp
    public final void LIZIZ(int i) {
    }

    public C13LV() {
        Keva repo = Keva.getRepo("power_degrade");
        this.j = repo;
        this.k = 0L;
        this.l = 0L;
        this.f4085m = 0L;
        this.n = 0;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = new C13LW(this, true);
        this.s = new C13LW(this, false);
        this.f4086t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = null;
        this.a = 6;
        this.b = "danmaku_off";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
        if (C13LX.LIZ().booleanValue() && repo != null) {
            this.k = Long.valueOf(repo.getLong("danmu_degrade_time", 0L));
            this.l = Long.valueOf(repo.getLong("danmu_changed_time", 0L));
            this.f4085m = Long.valueOf(repo.getLong("danmu_toast_time", 0L));
            this.n = Integer.valueOf(repo.getInt("danmu_toast_cnt", 0));
        }
        PowerFeedManager.LIZJ().LJ(this);
        this.p = PowerFeedManager.LIZJ().f11775m.booleanValue();
        this.q = PowerFeedManager.LIZJ().i.LIZJ;
    }

    @Override // X.C13LJ
    public final void LJI(Integer num) {
        this.g = num;
        C13LX.LIZ().booleanValue();
    }

    public final void LJIIJ(long j) {
        if (this.k.longValue() != j) {
            Long lValueOf = Long.valueOf(j);
            this.k = lValueOf;
            Keva keva = this.j;
            if (keva != null) {
                keva.storeLong("danmu_degrade_time", lValueOf.longValue());
            }
        }
    }

    public static void LJIIIZ(boolean z) {
        boolean z2 = !z;
        IDanmakuService.LIZ.getInstance().X(null, PowerFeedManager.LIZJ().LIZIZ(), "", "power", null, z2, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change danmu switch :");
        sb.append(z2);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20154813mp
    public final void LIZJ(boolean z) {
        if (this.f4086t) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z || !this.u || this.k.longValue() <= 0) {
                if (jCurrentTimeMillis != this.l.longValue()) {
                    this.l = Long.valueOf(jCurrentTimeMillis);
                    Keva keva = this.j;
                    if (keva != null) {
                        keva.storeLong("danmu_changed_time", jCurrentTimeMillis);
                    }
                }
                if (this.k.longValue() > 0) {
                    this.s.run();
                }
            }
            this.u = false;
        }
        this.p = z;
        if (!this.o) {
            this.o = true;
            if (this.h != null && C13LX.LIZ().booleanValue()) {
                this.r.run();
            } else {
                if (this.k.longValue() <= 0) {
                    return;
                }
                this.q = PowerFeedManager.LIZJ().i.LIZJ;
                this.s.run();
            }
        }
    }

    @Override // X.InterfaceC20154813mp
    public final void LIZ(C20154213mj c20154213mj) {
        this.q = c20154213mj.LIZJ;
        String str = this.y;
        if (str != null && str.equals(c20154213mj.LJ)) {
            return;
        }
        this.y = c20154213mj.LJ;
        if (this.v) {
            if (this.p) {
                if (this.l.longValue() > 0 && System.currentTimeMillis() - this.l.longValue() < 86400000) {
                    this.f4086t = false;
                    this.u = false;
                    this.x = false;
                } else {
                    LJIIIZ(true);
                    LJIIJ(System.currentTimeMillis());
                    this.f4086t = true;
                    this.u = true;
                }
            }
            this.v = false;
        } else if (this.w) {
            if (!this.p && (this.l.longValue() <= 0 || this.k.longValue() >= this.l.longValue())) {
                this.f4086t = false;
                this.u = false;
                LJIIIZ(false);
            }
            LJIIJ(0L);
            this.f4086t = false;
            this.u = false;
            this.w = false;
        }
        if (this.f4086t && this.q && !this.p && this.x) {
            C20038213Lt.LIZ().LIZJ(new ARunnableS376S0100000_40(this, 16));
            this.x = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C13LX.LJIIIZ == -2) {
                C13LX.LJIIIZ = ABManager.getInstance().getIntValue(true, "danmu_degrade_toast_period", 31744, 1440000);
            }
            long j = C13LX.LJIIIZ;
            if (j > -1 && this.f4085m.longValue() > 0 && jCurrentTimeMillis > this.f4085m.longValue() && jCurrentTimeMillis - this.f4085m.longValue() < j) {
                if (this.n.intValue() < 2147483646) {
                    this.n = Integer.valueOf(this.n.intValue() + 1);
                }
                Keva keva = this.j;
                if (keva != null) {
                    keva.storeInt("danmu_toast_cnt", this.n.intValue());
                    return;
                }
                return;
            }
            this.f4085m = Long.valueOf(jCurrentTimeMillis);
            if (this.n.intValue() < 2147483646) {
                this.n = Integer.valueOf(this.n.intValue() + 1);
            }
            Keva keva2 = this.j;
            if (keva2 == null) {
                return;
            }
            keva2.storeLong("danmu_toast_time", this.f4085m.longValue());
            this.j.storeInt("danmu_toast_cnt", this.n.intValue());
        }
    }

    @Override // X.C13LJ
    public final void LJ(Object obj, boolean z) {
        this.h = obj;
        if (!C13LX.LIZ().booleanValue() || !this.o) {
            return;
        }
        if (z) {
            this.r.run();
        } else {
            this.s.run();
        }
    }
}
