package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.util.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933830aIc extends C933820aIb {
    public long LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public String LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;

    public final void LIZLLL() {
        Object obj;
        final HashMap map = new HashMap();
        map.put("request_type", this.LJIILIIL);
        map.put("enter_method", LiveChannelLogger.LIZLLL);
        map.put("net_cost_time", String.valueOf(this.LJFF));
        map.put("tab_id", String.valueOf(this.LJIIJJI));
        map.put("tab_name", this.LJIIL);
        map.put("status_code", String.valueOf(this.LJII));
        map.put("error_code", String.valueOf(this.LJIIIIZZ));
        map.put("error_msg", this.LJIIJ);
        map.put("preview_data", String.valueOf(this.LIZIZ));
        map.put("often_watch_data", String.valueOf(this.LIZJ));
        map.put("paster_data", String.valueOf(this.LIZLLL));
        map.put("tabs_data", String.valueOf(this.LJ));
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LJIILLIIL);
        map.put("status", String.valueOf(this.LJIIIZ));
        map.put("log_id", this.LJI);
        boolean z = this.LJIILJJIL;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("use_boot_preload", obj);
        if (!this.LJIILL) {
            str = "0";
        }
        map.put("is_preload", str);
        map.put("data_source_type", this.LJIIZILJ);
        if (LiveTabPerformanceOptSetting.LIZ(16)) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0aId
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C933830aIc c933830aIc = this.a;
                    HashMap<String, String> map2 = map;
                    c933830aIc.getClass();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("live_tab_one_page_data_monitor", map2, "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabDataMonitor", "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabDataMonitor", "realReport", "(Ljava/util/HashMap;)V", "0");
                }
            });
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("live_tab_one_page_data_monitor", map, "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabDataMonitor", "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabDataMonitor", "realReport", "(Ljava/util/HashMap;)V", "0");
        }
    }

    public C933830aIc(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJI = "";
        this.LJIIJ = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILLIIL = scene.getPath();
        this.LJIIZILJ = scene.getSourceType();
    }

    @Override // X.InterfaceC933700aIP
    public final void LIZJ(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.LJIIJ = C444680HPb.LIZ(2, exception);
        this.LJIIIZ = 0;
        LIZLLL();
    }

    @Override // X.InterfaceC933700aIP
    public final void LIZ(String str, String str2, boolean z, boolean z2, Integer num) {
        this.LIZ = 0L;
        int iIntValue = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = 0L;
        this.LJI = "";
        this.LJII = 0;
        this.LJIIIIZZ = 0;
        this.LJIIJ = "";
        this.LJIIIZ = 0;
        this.LJIIJJI = 0;
        this.LJIIL = "";
        this.LJIILIIL = "";
        if (num != null) {
            iIntValue = num.intValue();
        }
        this.LJIIJJI = iIntValue;
        if (str == null) {
            str = "";
        }
        this.LJIIL = str;
        if (str2 == null) {
            str2 = "";
        }
        this.LJIILIIL = str2;
        this.LIZ = SystemClock.elapsedRealtime();
        this.LJIILJJIL = z;
        this.LJIILL = z2;
    }

    @Override // X.InterfaceC933700aIP
    public final void LIZIZ(Integer num, String str, Integer num2, Integer num3, Integer num4, int i, int i2) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZIZ = iIntValue;
        if (str == null) {
            str = "";
        }
        this.LJI = str;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        this.LIZJ = iIntValue2;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        this.LIZLLL = iIntValue3;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        }
        this.LJ = iIntValue4;
        this.LJFF = SystemClock.elapsedRealtime() - this.LIZ;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = 1;
        LIZLLL();
    }
}
