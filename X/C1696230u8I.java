package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.performance.ClickSeriesEntranceMode;
import com.ss.android.ugc.aweme.playlet.performance.PlayletRouteMonitorSetting;
import com.ss.android.ugc.aweme.playlet.performance.PreloadSeriesDataMode;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696230u8I {
    public Aweme LIZLLL;
    public int LJFF;
    public int LJI;
    public int LJIIJJI;
    public int LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public long LJIL;
    public long LJJ;
    public long LJJI;
    public long LJJIFFI;
    public long LJJII;
    public long LJJIII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public long LJJIIZ;
    public long LJJIIZI;
    public long LJJIJ;
    public long LJJIJIIJI;
    public long LJJIJIIJIL;
    public long LJJIJIL;
    public long LJJIJL;
    public long LJJIJLIJ;
    public long LJJIL;
    public long LJJIZ;
    public int LJJJI;
    public int LJJJJI;
    public Boolean LJJJJLI;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LJ = "";
    public int LJII = -1;
    public int LJIIIIZZ = -1;
    public int LJIIIZ = -1;
    public long LJIIJ = -1;
    public String LJIIL = "";
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public String LJJJ = "";
    public String LJJJIL = "";
    public String LJJJJ = "";
    public String LJJJJIZL = "";
    public String LJJJJJ = "";
    public String LJJJJJL = "";
    public String LJJJJL = "";
    public String LJJJJLL = "";

    public final boolean LJIILL() {
        if (this.LJIJ > 0) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && this.LJJIIJ == 0) {
            this.LJJIIJ = System.currentTimeMillis();
        }
    }

    public final void LIZIZ() {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && this.LJJII == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJJII = jCurrentTimeMillis;
            LJIILJJIL(jCurrentTimeMillis, "activity_create_start", null, true);
        }
    }

    public final void LIZLLL() {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && this.LJJIFFI == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJJIFFI = jCurrentTimeMillis;
            LJIILJJIL(jCurrentTimeMillis, "call_start_activity", null, true);
        }
    }

    public final void LJFF() {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && this.LJJIII == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJJIII = jCurrentTimeMillis;
            LJIILJJIL(jCurrentTimeMillis, "fragment_create_start", null, false);
        }
    }

    public final void LJII() {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && this.LJJIIJZLJL == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJJIIJZLJL = jCurrentTimeMillis;
            LJIILJJIL(jCurrentTimeMillis, "fragment_view_create_start", null, false);
        }
    }

    public final void LJIIL() {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && this.LJJIJIL == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJJIJIL = jCurrentTimeMillis;
            LJIILJJIL(jCurrentTimeMillis, "set_data_start", null, true);
        }
    }

    public final void LJIILIIL() {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && this.LJJIJL == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJJIJL = jCurrentTimeMillis;
            LJIILJJIL(jCurrentTimeMillis, "first_frame_start", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_frame", "true")), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x035d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1696230u8I.LIZ():void");
    }

    public final void LJIIJ(String str) {
        if (str != null && !Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && TextUtils.isEmpty(this.LIZJ)) {
            this.LIZJ = str;
        }
    }

    public final void LJIIIZ(int i) {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL()) {
            if (this.LJI == PreloadSeriesDataMode.NONE.getValue()) {
                this.LJI = i;
            }
            if (this.LJIJI == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.LJIJI = jCurrentTimeMillis;
                LJIILJJIL(jCurrentTimeMillis, "use_outside_data", null, true);
            }
        }
    }

    public final void LJ(int i, long j) {
        if (this.LJFF == ClickSeriesEntranceMode.NONE.getValue()) {
            this.LJFF = i;
        }
        if (this.LJIJ == 0) {
            this.LJIJ = j;
            LJIILJJIL(j, "click_entrance_start", null, false);
        }
    }

    public final void LJIIIIZZ(String str, String str2) {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && this.LJIILLIIL == 0) {
            this.LJIILLIIL = System.currentTimeMillis();
            if (!TextUtils.isEmpty(str2)) {
                if (str2 == null) {
                    str2 = "";
                }
                this.LIZJ = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    str = "";
                }
                this.LJJJJJ = str;
            }
            LJ(ClickSeriesEntranceMode.NATIVE.getValue(), this.LJIILLIIL);
        }
    }

    public final void LJIIJJI(String str, String str2) {
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && this.LJIIZILJ == 0) {
            this.LJIIZILJ = System.currentTimeMillis();
            if (!TextUtils.isEmpty(str2)) {
                if (str2 == null) {
                    str2 = "";
                }
                this.LIZJ = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    str = "";
                }
                this.LJJJJJ = str;
            }
            LJ(ClickSeriesEntranceMode.SCHEMA.getValue(), this.LJIIZILJ);
        }
    }

    public final void LIZJ(Integer num, String str, String str2) {
        String string;
        if (!Intrinsics.areEqual(this, C1298800jnH.LIZIZ) && LJIILL() && this.LJJIJIIJIL != 0) {
            this.LJJIZ = System.currentTimeMillis() - this.LJJIJIIJIL;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("series_id", this.LIZIZ);
            if (num == null || (string = num.toString()) == null) {
                string = "0";
            }
            pairArr[1] = TuplesKt.to("error_code", string);
            if (str == null) {
                str = "";
            }
            pairArr[2] = TuplesKt.to("error_description", str);
            if (str2 == null) {
                str2 = "";
            }
            pairArr[3] = TuplesKt.to("request_id", str2);
            LJIILJJIL(System.currentTimeMillis(), "aweme_list_network_end", MapsKt__MapsKt.mutableMapOf(pairArr), false);
        }
    }

    public final void LJIILJJIL(long j, String str, Map map, boolean z) {
        long jLongValue;
        String str2;
        if (TextUtils.equals(this.LIZ, "series_play_page")) {
            this.LJJJJLL = str;
            Long lValueOf = Long.valueOf(j - this.LJIJ);
            long jLongValue2 = lValueOf.longValue();
            if (0 <= jLongValue2 && jLongValue2 < 20001) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = -1;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("stage", str);
            linkedHashMap.put("duration", String.valueOf(jLongValue));
            boolean zIsEmpty = TextUtils.isEmpty(this.LJJJJJ);
            String str3 = UGCMonitor.TYPE_VIDEO;
            if (zIsEmpty) {
                str2 = UGCMonitor.TYPE_VIDEO;
            } else {
                str2 = this.LJJJJJ;
            }
            linkedHashMap.put("enter_method", str2);
            linkedHashMap.put("previous_page", this.LIZJ);
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("series_play_stage_monitor", linkedHashMap, "com.ss.android.ugc.aweme.playlet.performance.SeriesPerformanceEvent", "com.ss.android.ugc.aweme.playlet.performance.SeriesPerformanceEvent", "mobStageEvent", "(Ljava/lang/String;JLjava/util/Map;Z)V", "0");
            if (!PlayletPerfExp.LIZ().LJII() || ArraysKt___ArraysKt.contains((String[]) PlayletRouteMonitorSetting.LIZIZ.getValue(), this.LIZJ)) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("stage", str);
                if (z) {
                    linkedHashMap2.put(str, String.valueOf(jLongValue));
                }
                if (!TextUtils.isEmpty(this.LJJJJJ)) {
                    str3 = this.LJJJJJ;
                }
                linkedHashMap2.put("enter_method", str3);
                linkedHashMap2.put("previous_page", this.LIZJ);
                linkedHashMap2.put("playlet_id", this.LIZIZ);
                if (map != null) {
                    linkedHashMap2.putAll(map);
                }
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity != null) {
                    IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
                    String strLJJJJJ = iRouteMonitorApiLJJJJLL.LJJJJJ(validTopActivity);
                    iRouteMonitorApiLJJJJLL.LJIILL(strLJJJJJ, "stage", str);
                    iRouteMonitorApiLJJJJLL.LJIILL(strLJJJJJ, "playlet_enter_from", "playlet");
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        iRouteMonitorApiLJJJJLL.LJIILL(strLJJJJJ, (String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
        }
    }
}
