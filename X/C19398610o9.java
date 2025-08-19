package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.10o9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19398610o9 {
    public static final HashMap<Integer, C19398610o9> LJIIJ = new HashMap<>();
    public final boolean LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public HashMap<Integer, String> LJII;
    public JSONObject LJIIIIZZ = new JSONObject();
    public int LJIIIZ;

    public final void LIZIZ() {
        int i;
        float fRoundToInt;
        if (!this.LIZIZ) {
            return;
        }
        if (this.LIZ) {
            i = C19406610pR.b;
        } else {
            i = C19406510pQ.b;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_self", this.LIZ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("current_page", this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("is_from_bottom_tab", this.LJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("page_view_hit_count", this.LJFF);
        eventMapBuilderNewBuilder.appendParam("page_view_used_count", i);
        int i2 = this.LJFF;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, i);
        float fRoundToInt2 = 0.0f;
        if (i2 != 0 && iCoerceAtMost != 0) {
            fRoundToInt = MathKt__MathJVMKt.roundToInt((i2 / iCoerceAtMost) * 10000) / 10000.0f;
        } else {
            fRoundToInt = 0.0f;
        }
        eventMapBuilderNewBuilder.appendParam("page_view_hit_rate", Float.valueOf(fRoundToInt));
        eventMapBuilderNewBuilder.appendParam("holder_view_hit_count", this.LJI);
        eventMapBuilderNewBuilder.appendParam("holder_view_used_count", RangesKt___RangesKt.coerceAtMost(this.LJIIIZ, 18));
        int i3 = this.LJI;
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(this.LJIIIZ, 18);
        if (i3 != 0 && iCoerceAtMost2 != 0) {
            fRoundToInt2 = MathKt__MathJVMKt.roundToInt((i3 / iCoerceAtMost2) * 10000) / 10000.0f;
        }
        eventMapBuilderNewBuilder.appendParam("holder_view_hit_rate", Float.valueOf(fRoundToInt2));
        eventMapBuilderNewBuilder.appendParam("virtual_property", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJIIIIZZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_preload_view_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.inflate.ProfileViewPreloadMonitor", "com.ss.android.ugc.aweme.profile.ui.inflate.ProfileViewPreloadMonitor", "report", "()V", "0");
        this.LIZIZ = false;
    }

    public C19398610o9(boolean z) {
        this.LIZ = z;
    }

    public final void LIZ(int i) {
        this.LJFF++;
        HashMap<Integer, String> map = this.LJII;
        if (map != null && map.containsKey(Integer.valueOf(i))) {
            JSONObject jSONObject = this.LJIIIIZZ;
            String strValueOf = map.get(Integer.valueOf(i));
            if (strValueOf == null) {
                strValueOf = String.valueOf(i);
            }
            jSONObject.put(strValueOf, 1);
        }
    }

    public final void LIZJ(String currentPageName, String enterFrom) {
        HashMap<Integer, String> map;
        Intrinsics.checkNotNullParameter(currentPageName, "currentPageName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZIZ = true;
        this.LIZLLL = enterFrom;
        this.LIZJ = currentPageName;
        if (this.LIZ) {
            map = C19406610pR.c;
        } else {
            map = C19406510pQ.c;
        }
        this.LJII = map;
        this.LJIIIIZZ = new JSONObject();
        this.LJFF = 0;
        this.LJI = 0;
        this.LJIIIZ = 0;
    }
}
