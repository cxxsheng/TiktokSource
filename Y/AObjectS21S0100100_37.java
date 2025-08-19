package Y;

import X.C1906320zb9;
import X.C1906330zbA;
import X.C1908940zfN;
import X.C1908960zfP;
import android.os.SystemClock;
import com.bytedance.locallife.biz.fmp.PoiChainDurationMonitor;
import com.bytedance.locallife.biz.plugin.AbsDitoFmpPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.monitor.PoiMonitorChunkMonitorPlugin;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.poi.ugc.CommentTabRateFmpPlugin;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes32.dex */
public class AObjectS21S0100100_37 implements Observer {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
        }
    }

    public AObjectS21S0100100_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908940zfN c1908940zfN = (C1908940zfN) obj;
        if (c1908940zfN != null && c1908940zfN.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObjectS21S0100100_37.l0).d;
        if (poiChainDurationMonitor == null) {
            return;
        }
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("param_init", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
    }

    public static final void onChanged$1(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908940zfN c1908940zfN = (C1908940zfN) obj;
        if (c1908940zfN != null && c1908940zfN.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObjectS21S0100100_37.l0).d;
        if (poiChainDurationMonitor == null) {
            return;
        }
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("layout_inflate", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
    }

    public static final void onChanged$2(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908940zfN c1908940zfN = (C1908940zfN) obj;
        if (c1908940zfN != null && c1908940zfN.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        PoiChainDurationMonitor poiChainDurationMonitor = ((AbsDitoFmpPlugin) aObjectS21S0100100_37.l0).d;
        if (poiChainDurationMonitor == null) {
            return;
        }
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("view_init", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
        C1906330zbA.LIZIZ(poiChainDurationMonitor);
    }

    public static final void onChanged$3(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908940zfN c1908940zfN = (C1908940zfN) obj;
        if (c1908940zfN != null && c1908940zfN.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        PoiMonitorChunkMonitorPlugin poiMonitorChunkMonitorPlugin = (PoiMonitorChunkMonitorPlugin) aObjectS21S0100100_37.l0;
        PoiChainDurationMonitor poiChainDurationMonitor = poiMonitorChunkMonitorPlugin.j.get(poiMonitorChunkMonitorPlugin.h);
        if (poiChainDurationMonitor == null) {
            return;
        }
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("view_init", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
        C1906330zbA.LIZIZ(poiChainDurationMonitor);
    }

    public static final void onChanged$4(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908960zfP c1908960zfP = (C1908960zfP) obj;
        if (c1908960zfP != null && c1908960zfP.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor poiChainDurationMonitor = ((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS21S0100100_37.l0).d;
        if (poiChainDurationMonitor == null) {
            return;
        }
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("param_init", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
    }

    public static final void onChanged$5(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908960zfP c1908960zfP = (C1908960zfP) obj;
        if (c1908960zfP != null && c1908960zfP.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor poiChainDurationMonitor = ((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS21S0100100_37.l0).d;
        if (poiChainDurationMonitor == null) {
            return;
        }
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("layout_inflate", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
    }

    public static final void onChanged$6(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908960zfP c1908960zfP = (C1908960zfP) obj;
        if (c1908960zfP != null && c1908960zfP.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor poiChainDurationMonitor = ((com.ss.android.ugc.aweme.dito.plugin.AbsDitoFmpPlugin) aObjectS21S0100100_37.l0).d;
        if (poiChainDurationMonitor == null) {
            return;
        }
        ((ConcurrentHashMap) poiChainDurationMonitor.LJ).put("view_init", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
        C1906320zb9.LIZ(poiChainDurationMonitor);
    }

    public static final void onChanged$7(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908960zfP c1908960zfP = (C1908960zfP) obj;
        if (c1908960zfP != null && c1908960zfP.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        ((ConcurrentHashMap) ((CommentTabRateFmpPlugin) aObjectS21S0100100_37.l0).h).put("param_init", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
    }

    public static final void onChanged$8(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908960zfP c1908960zfP = (C1908960zfP) obj;
        if (c1908960zfP != null && c1908960zfP.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        ((ConcurrentHashMap) ((CommentTabRateFmpPlugin) aObjectS21S0100100_37.l0).h).put("layout_inflate", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
    }

    public static final void onChanged$9(AObjectS21S0100100_37 aObjectS21S0100100_37, Object obj) {
        C1908960zfP c1908960zfP = (C1908960zfP) obj;
        if (c1908960zfP != null && c1908960zfP.LIZ) {
            aObjectS21S0100100_37.j1 = SystemClock.elapsedRealtime();
            return;
        }
        ((ConcurrentHashMap) ((CommentTabRateFmpPlugin) aObjectS21S0100100_37.l0).h).put("view_init", String.valueOf(SystemClock.elapsedRealtime() - aObjectS21S0100100_37.j1));
        com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor poiChainDurationMonitor = ((CommentTabRateFmpPlugin) aObjectS21S0100100_37.l0).d;
        if (poiChainDurationMonitor == null) {
            return;
        }
        C1906320zb9.LIZ(poiChainDurationMonitor);
    }
}
