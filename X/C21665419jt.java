package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.19jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21665419jt {
    public static final List<String> LJIIZILJ = Collections.singletonList("Session");
    public static C21672519l2 LJIJ;
    public volatile long LIZ;
    public volatile long LIZIZ;
    public volatile int LIZJ;
    public volatile int LIZLLL;
    public volatile int LJ;
    public final C21664819jn LJFF;
    public C21666419k3 LJI;
    public C21666419k3 LJII;
    public String LJIIIIZZ;
    public final AtomicLong LJIIIZ = new AtomicLong(1000);
    public long LJIIJ = -1;
    public volatile boolean LJIIJJI;
    public long LJIIL;
    public int LJIILIIL;
    public String LJIILJJIL;
    public volatile String LJIILL;
    public volatile long LJIILLIIL;

    public final synchronized void LIZJ() {
        this.LJFF.d.LIZIZ.getClass();
    }

    public C21665419jt(C21664819jn c21664819jn) {
        this.LJFF = c21664819jn;
        this.LJIILLIIL = c21664819jn.d.LIZLLL.getLong("latest_forground_session_time", 0L);
    }

    public final void LIZ(AbstractC21665319js abstractC21665319js) {
        if (abstractC21665319js != null) {
            LIZIZ(abstractC21665319js, this.LIZ);
            C21664919jo c21664919jo = this.LJFF.c;
            abstractC21665319js.f4545m = c21664919jo.LJIIIIZZ;
            abstractC21665319js.g = c21664919jo.LJLLL();
            abstractC21665319js.d = this.LJIIIIZZ;
            abstractC21665319js.c = this.LJIIIZ.incrementAndGet();
            abstractC21665319js.i = NetworkUtils.getNetworkTypeFast(this.LJFF.c.LJIIIZ).getValue();
        }
    }

    public final void LIZIZ(AbstractC21665319js abstractC21665319js, long j) {
        IBDAccountCallback iBDAccountCallback = this.LJFF.c.LJJJJZI;
        if (this.LJFF.c.LJJ && iBDAccountCallback != null) {
            Pair<Integer, Long> odinUserInfo = iBDAccountCallback.getOdinUserInfo();
            if (((Long) odinUserInfo.second).longValue() > 0) {
                abstractC21665319js.e = ((Long) odinUserInfo.second).longValue();
                abstractC21665319js.k = 1;
                abstractC21665319js.l = 1;
                abstractC21665319js.j = ((Integer) odinUserInfo.first).intValue();
                abstractC21665319js.f = ((Long) odinUserInfo.second).longValue();
            } else if (this.LIZLLL == 0) {
                abstractC21665319js.f = this.LIZIZ;
                abstractC21665319js.j = this.LIZJ;
                abstractC21665319js.k = this.LIZLLL;
                abstractC21665319js.l = this.LJ;
            }
        } else {
            abstractC21665319js.e = j;
        }
        abstractC21665319js.h = this.LJFF.c.LLJIJIL(String.valueOf(abstractC21665319js.e));
    }

    public final synchronized C21665919jy LIZLLL(AbstractC21665319js abstractC21665319js, ArrayList<AbstractC21665319js> arrayList, boolean z) {
        long j;
        C21665919jy c21665919jy;
        String str;
        boolean z2;
        String strLJ;
        long jLJFF = 0;
        if (abstractC21665319js != null) {
            if (abstractC21665319js instanceof C21672519l2) {
                j = -1;
            } else {
                j = abstractC21665319js.b;
            }
        } else {
            j = 0;
        }
        this.LJIIIIZZ = UUID.randomUUID().toString();
        if (z) {
            this.LJIILLIIL = j;
            this.LJFF.d.LIZLLL.edit().putLong("latest_forground_session_time", this.LJIILLIIL).apply();
            this.LJFF.getClass();
            if (TextUtils.isEmpty(this.LJIILL)) {
                this.LJIILL = this.LJIIIIZZ;
            }
        }
        this.LJIIIZ.set(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        this.LJIIJ = j;
        this.LJIIJJI = z;
        this.LJIIL = 0L;
        if (z) {
            Calendar calendar = Calendar.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(calendar.get(1));
            sb.append(calendar.get(2));
            sb.append(calendar.get(5));
            String strRelease = StringBuilderCache.release(sb);
            C21665019jp c21665019jp = this.LJFF.d;
            if (TextUtils.isEmpty(this.LJIILJJIL)) {
                this.LJIILJJIL = c21665019jp.LIZLLL.getString("session_last_day", "");
                this.LJIILIIL = c21665019jp.LIZLLL.getInt("session_order", 0);
            }
            if (!strRelease.equals(this.LJIILJJIL)) {
                this.LJIILJJIL = strRelease;
                this.LJIILIIL = 1;
            } else {
                this.LJIILIIL++;
            }
            c21665019jp.LIZLLL.edit().putString("session_last_day", strRelease).putInt("session_order", this.LJIILIIL).apply();
        }
        if (j != -1) {
            c21665919jy = new C21665919jy();
            c21665919jy.f4545m = this.LJFF.c.LJIIIIZZ;
            c21665919jy.d = this.LJIIIIZZ;
            if (!this.LJIIJJI) {
                z2 = true;
            } else {
                z2 = false;
            }
            c21665919jy.z = z2;
            c21665919jy.c = this.LJIIIZ.incrementAndGet();
            c21665919jy.LJIJJLI(this.LJIIJ);
            C466050I9g c466050I9g = ((C21667719kG) this.LJFF.h.LIZ).LIZIZ;
            if (c466050I9g != null) {
                strLJ = c466050I9g.LJ();
            } else {
                strLJ = "";
            }
            c21665919jy.y = strLJ;
            C466050I9g c466050I9g2 = ((C21667719kG) this.LJFF.h.LIZ).LIZIZ;
            if (c466050I9g2 != null) {
                jLJFF = c466050I9g2.LJFF();
            }
            c21665919jy.x = jLJFF;
            LIZIZ(c21665919jy, this.LIZ);
            c21665919jy.g = this.LJFF.c.LJLLL();
            c21665919jy.s = C21667419kD.LIZ(this.LJFF.c.LJJJJL, c21665919jy);
            if (abstractC21665319js instanceof C21666419k3) {
                c21665919jy.B = ((C21666419k3) abstractC21665319js).C;
            }
            arrayList.add(c21665919jy);
            if (c21665919jy.s > 0) {
                C21667419kD.LIZIZ(this.LJFF.c.LJJJJL, EventStage.COLLECTED, c21665919jy);
            }
            this.LJFF.c.LJJJJL.LJ(StatsCountKeys.COLLECT_LAUNCH_COUNT, 1);
            if (this.LJIIJJI) {
                this.LJFF.c.LJJJJL.LJ(StatsCountKeys.COLLECT_FRONT_LAUNCH_COUNT, 1);
            }
            this.LJFF.c.LJJJLIIL.onLaunch(c21665919jy.b, c21665919jy.d, c21665919jy.z);
        } else {
            c21665919jy = null;
        }
        C21664919jo c21664919jo = this.LJFF.c;
        if (c21664919jo.LJII <= 0) {
            c21664919jo.LJII = 6;
        }
        C21668519kO c21668519kO = c21664919jo.LJJLIL;
        List<String> list = LJIIZILJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startSession, ");
        if (this.LJIIJJI) {
            str = "fg";
        } else {
            str = "bg";
        }
        sb2.append(str);
        sb2.append(", ");
        sb2.append(this.LJIIIIZZ);
        sb2.append(", ");
        sb2.append(j);
        c21668519kO.LIZLLL(0, list, StringBuilderCache.release(sb2), new Object[0]);
        return c21665919jy;
    }
}
