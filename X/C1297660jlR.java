package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297660jlR {
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public Boolean LJIIL;
    public Boolean LJIILIIL;
    public Boolean LJIILJJIL;
    public Boolean LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public Boolean LJIJJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LJIJI = "";

    public final void LIZ() {
        long jCurrentTimeMillis;
        int i;
        int i2;
        int i3;
        String str;
        C1297240jkl c1297240jkl = C1297240jkl.LIZ;
        if (!Intrinsics.areEqual(this, C1297240jkl.LIZJ) && this.LJIIIZ != 0 && this.LJIIJ != 0) {
            String str2 = this.LIZ;
            synchronized (c1297240jkl) {
                if (str2 != null) {
                    try {
                        if (!TextUtils.isEmpty(str2)) {
                            C1297660jlR c1297660jlR = (C1297660jlR) ((LinkedHashMap) C1297240jkl.LIZIZ).get(str2);
                            if (c1297660jlR == null) {
                                return;
                            }
                            if (c1297660jlR.LIZLLL != 0 && !c1297660jlR.LJIIZILJ) {
                                c1297660jlR.LJIIZILJ = true;
                                if (C1297240jkl.LIZLLL > 0) {
                                    jCurrentTimeMillis = System.currentTimeMillis() - C1297240jkl.LIZLLL;
                                } else {
                                    jCurrentTimeMillis = -1;
                                }
                                C1297240jkl.LIZLLL = -1L;
                                long j = c1297660jlR.LJ;
                                long j2 = c1297660jlR.LIZLLL;
                                long j3 = j - j2;
                                long j4 = c1297660jlR.LJFF - j2;
                                long j5 = c1297660jlR.LJI - j2;
                                long j6 = c1297660jlR.LJII - j2;
                                long j7 = c1297660jlR.LJIIIIZZ - j2;
                                long j8 = c1297660jlR.LJIIIZ - j2;
                                long j9 = c1297660jlR.LJIIJ - j2;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                                eventMapBuilderNewBuilder.appendParam("previous_page", c1297660jlR.LIZIZ);
                                eventMapBuilderNewBuilder.appendParam("enter_method", c1297660jlR.LIZJ);
                                try {
                                    eventMapBuilderNewBuilder.appendParam("cold_start_to_enter_tab_duration", jCurrentTimeMillis);
                                    eventMapBuilderNewBuilder.appendParam("fragment_create_duration", j3);
                                    eventMapBuilderNewBuilder.appendParam("fragment_create_view_duration", j4);
                                    eventMapBuilderNewBuilder.appendParam("fragment_view_created_duration", j5);
                                    Boolean bool = c1297660jlR.LJIIL;
                                    Boolean bool2 = Boolean.TRUE;
                                    int i4 = 0;
                                    if (Intrinsics.areEqual(bool, bool2)) {
                                        i = 1;
                                    } else {
                                        i = 0;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_sky_light_data_preload", i);
                                    if (Intrinsics.areEqual(c1297660jlR.LJIILIIL, bool2)) {
                                        i2 = 1;
                                    } else {
                                        i2 = 0;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_feed_data_preload", i2);
                                    if (Intrinsics.areEqual(c1297660jlR.LJIILJJIL, bool2)) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_sky_light_data_cache", i3);
                                    if (Intrinsics.areEqual(c1297660jlR.LJIILL, bool2)) {
                                        i4 = 1;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_feed_data_cache", i4);
                                    String str3 = c1297660jlR.LJIILLIIL;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("cache_type", str3);
                                    eventMapBuilderNewBuilder.appendParam("sky_light_data_ready_duration", j6);
                                    eventMapBuilderNewBuilder.appendParam("feed_data_ready_duration", j7);
                                    eventMapBuilderNewBuilder.appendParam("sky_light_ready_duration", j8);
                                    eventMapBuilderNewBuilder.appendParam("feed_view_ready_duration", j9);
                                    if (Intrinsics.areEqual(c1297660jlR.LJIJJ, bool2)) {
                                        str = ProfileManager.VERSION;
                                    } else {
                                        str = "0";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_visible_to_user", str);
                                    eventMapBuilderNewBuilder.appendParam("duration", Math.min(j8, j9));
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_center_page_appear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletCenterPerformanceMonitor", "com.ss.android.ugc.aweme.playlet.PlayletCenterPerformanceMonitor", "report", "(Ljava/lang/String;)V", "0");
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
    }

    public final void LIZIZ() {
        int i;
        int i2;
        int i3;
        C1297240jkl c1297240jkl = C1297240jkl.LIZ;
        if (!Intrinsics.areEqual(this, C1297240jkl.LIZJ) && this.LJIIJJI > 0) {
            String str = this.LIZ;
            synchronized (c1297240jkl) {
                if (str != null) {
                    try {
                        if (!TextUtils.isEmpty(str)) {
                            C1297660jlR c1297660jlR = (C1297660jlR) ((LinkedHashMap) C1297240jkl.LIZIZ).get(str);
                            if (c1297660jlR == null) {
                                return;
                            }
                            long j = c1297660jlR.LIZLLL;
                            if (j != 0 && !c1297660jlR.LJIJ) {
                                c1297660jlR.LJIJ = true;
                                long j2 = c1297660jlR.LJ - j;
                                long j3 = c1297660jlR.LJFF - j;
                                long j4 = c1297660jlR.LJI - j;
                                long j5 = c1297660jlR.LJII - j;
                                long j6 = c1297660jlR.LJIIIIZZ - j;
                                try {
                                    long j7 = c1297660jlR.LJIIIZ - j;
                                    long j8 = c1297660jlR.LJIIJ - j;
                                    long j9 = c1297660jlR.LJIIJJI - j;
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                                    eventMapBuilderNewBuilder.appendParam("previous_page", c1297660jlR.LIZIZ);
                                    eventMapBuilderNewBuilder.appendParam("enter_method", c1297660jlR.LIZJ);
                                    eventMapBuilderNewBuilder.appendParam("fragment_create_duration", j2);
                                    eventMapBuilderNewBuilder.appendParam("fragment_create_view_duration", j3);
                                    eventMapBuilderNewBuilder.appendParam("fragment_view_created_duration", j4);
                                    Boolean bool = c1297660jlR.LJIIL;
                                    Boolean bool2 = Boolean.TRUE;
                                    if (Intrinsics.areEqual(bool, bool2)) {
                                        i = 1;
                                    } else {
                                        i = 0;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_sky_light_data_preload", i);
                                    if (Intrinsics.areEqual(c1297660jlR.LJIILIIL, bool2)) {
                                        i2 = 1;
                                    } else {
                                        i2 = 0;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_feed_data_preload", i2);
                                    if (Intrinsics.areEqual(c1297660jlR.LJIILJJIL, bool2)) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("is_sky_light_data_cache", i3);
                                    eventMapBuilderNewBuilder.appendParam("is_feed_data_cache", Intrinsics.areEqual(c1297660jlR.LJIILL, bool2) ? 1 : 0);
                                    String str2 = c1297660jlR.LJIILLIIL;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("cache_type", str2);
                                    eventMapBuilderNewBuilder.appendParam("sky_light_data_ready_duration", j5);
                                    eventMapBuilderNewBuilder.appendParam("feed_data_ready_duration", j6);
                                    eventMapBuilderNewBuilder.appendParam("sky_light_ready_duration", j7);
                                    eventMapBuilderNewBuilder.appendParam("feed_view_ready_duration", j8);
                                    eventMapBuilderNewBuilder.appendParam("init_data_from", c1297660jlR.LJIJI);
                                    eventMapBuilderNewBuilder.appendParam("duration", j9);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_center_page_first_frame", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.PlayletCenterPerformanceMonitor", "com.ss.android.ugc.aweme.playlet.PlayletCenterPerformanceMonitor", "reportFirstFrame", "(Ljava/lang/String;)V", "0");
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
    }

    public final void LJFF(long j) {
        synchronized (this) {
            if (this.LJIIJ == 0) {
                this.LJIIJ = j;
            }
        }
    }

    public final void LIZJ(String str) {
        if (this.LJIILL == null) {
            this.LJIILL = Boolean.TRUE;
            if (!TextUtils.isEmpty(str)) {
                this.LJIILLIIL = str;
            }
        }
    }

    public final void LJ(String str) {
        if (str != null && !Intrinsics.areEqual(this, C1297240jkl.LIZJ) && this.LIZJ.length() == 0) {
            this.LIZJ = str;
        }
    }

    public final void LJI(String str) {
        if (!Intrinsics.areEqual(this, C1297240jkl.LIZJ) && this.LIZIZ.length() == 0) {
            this.LIZIZ = str;
        }
    }

    public final void LIZLLL(long j, boolean z) {
        if (this.LIZLLL == 0 || z) {
            this.LIZLLL = j;
        }
    }
}
