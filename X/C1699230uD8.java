package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699230uD8 {
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public int LJIIZILJ;
    public long LJIJI;
    public long LJIJJ;
    public long LJIL;
    public long LJJ;
    public long LJJI;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJIJ = "";
    public String LJIJJLI = "";

    public final boolean LJIIIZ() {
        if (this.LJ > 0) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        if (!Intrinsics.areEqual(this, C1296900jkD.LIZJ) && LJIIIZ() && this.LJIIJ == 0) {
            this.LJIIJ = System.currentTimeMillis();
        }
    }

    public final void LIZJ() {
        if (!Intrinsics.areEqual(this, C1296900jkD.LIZJ) && LJIIIZ() && this.LJI != 0) {
            this.LJIIL = System.currentTimeMillis() - this.LJI;
        }
    }

    public final void LIZLLL() {
        if (!Intrinsics.areEqual(this, C1296900jkD.LIZJ) && LJIIIZ() && this.LJI == 0) {
            this.LJI = System.currentTimeMillis();
        }
    }

    public final void LJ() {
        if (!Intrinsics.areEqual(this, C1296900jkD.LIZJ) && LJIIIZ() && this.LJII != 0) {
            this.LJIILIIL = System.currentTimeMillis() - this.LJII;
        }
    }

    public final void LJFF() {
        if (!Intrinsics.areEqual(this, C1296900jkD.LIZJ) && LJIIIZ() && this.LJII == 0) {
            this.LJII = System.currentTimeMillis();
        }
    }

    public final void LJIIIIZZ() {
        if (!Intrinsics.areEqual(this, C1296900jkD.LIZJ) && this.LJ == 0) {
            this.LJ = System.currentTimeMillis();
        }
    }

    public final void LJII() {
        if (!Intrinsics.areEqual(this, C1296900jkD.LIZJ) && LJIIIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.LJIJI;
            if (j > 0) {
                this.LJJ = jCurrentTimeMillis - j;
            }
            this.LJIILLIIL = jCurrentTimeMillis - this.LJIIIIZZ;
        }
    }

    public final void LIZ() {
        if (Intrinsics.areEqual(this, C1296900jkD.LIZJ) || !LJIIIZ()) {
            return;
        }
        String str = this.LIZIZ;
        String str2 = this.LIZJ;
        if (str != null && str2 != null) {
            String str3 = str + '-' + str2;
            Map<String, C1699230uD8> map = C1296900jkD.LIZ;
            C1699230uD8 c1699230uD8 = (C1699230uD8) ((LinkedHashMap) map).get(str3);
            if (c1699230uD8 != null && c1699230uD8.LJ != 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (c1699230uD8.LJIJI > 0) {
                    eventMapBuilderNewBuilder.appendParam("dialog_loading_cost", c1699230uD8.LJJ);
                    eventMapBuilderNewBuilder.appendParam("dialog_enter_method", c1699230uD8.LJIJJLI);
                    eventMapBuilderNewBuilder.appendParam("dialog_duration", c1699230uD8.LJIL);
                    eventMapBuilderNewBuilder.appendParam("dialog_create_view_cost", c1699230uD8.LJIJJ);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - c1699230uD8.LJ;
                eventMapBuilderNewBuilder.appendParam("aid", c1699230uD8.LIZ);
                eventMapBuilderNewBuilder.appendParam("mix_id", c1699230uD8.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("page_name", str2);
                eventMapBuilderNewBuilder.appendParam("click_to_activity_create_cost", c1699230uD8.LJIIJJI);
                eventMapBuilderNewBuilder.appendParam("fragment_create_view_cost", c1699230uD8.LJIIL);
                eventMapBuilderNewBuilder.appendParam("fragment_view_created_cost", c1699230uD8.LJIILIIL);
                eventMapBuilderNewBuilder.appendParam("detail_network_cost", c1699230uD8.LJIILJJIL);
                eventMapBuilderNewBuilder.appendParam("aweme_network_cost", c1699230uD8.LJIILL);
                eventMapBuilderNewBuilder.appendParam("ui_duration", c1699230uD8.LJJI);
                eventMapBuilderNewBuilder.appendParam("network_cost", c1699230uD8.LJIILLIIL);
                eventMapBuilderNewBuilder.appendParam("total_cost", jCurrentTimeMillis);
                eventMapBuilderNewBuilder.appendParam("error_code", c1699230uD8.LJIIZILJ);
                String str4 = c1699230uD8.LJIJ;
                if (str4 == null) {
                    str4 = "no error message";
                }
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str4);
                eventMapBuilderNewBuilder.appendParam("impr_id", c1699230uD8.LIZLLL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_performance_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.performance.CompilationEventTracker", "com.ss.android.ugc.aweme.mix.performance.CompilationEventTracker", "reportEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                map.remove(str3);
            }
        }
        this.LJ = 0L;
    }

    public final void LJI(String str) {
        if (str != null && !Intrinsics.areEqual(this, C1296900jkD.LIZJ) && LJIIIZ()) {
            this.LIZIZ = str;
        }
    }
}
