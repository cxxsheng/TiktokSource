package com.bytedance.android.live.broadcast.api.monitor.game;

import X.AbstractC1451370nlM;
import X.C1451440nlT;
import X.C1451450nlU;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class FloatWindowTrace extends AbstractC1451370nlM {
    public static final FloatWindowTrace LJII = new FloatWindowTrace();
    public static final HashMap<String, Boolean> LJIIIIZZ;

    @Override // X.AbstractC1451370nlM
    public final String LIZLLL() {
        return "game_float_window";
    }

    static {
        Boolean bool = Boolean.FALSE;
        LJIIIIZZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("game_float_window_show_float_window", bool), TuplesKt.to("game_float_window_drag_float_window", bool), TuplesKt.to("game_float_window_click_float_ball", bool), TuplesKt.to("game_float_window_drag_float_ball", bool));
    }

    @JvmStatic
    public static final void LJII(int i, String step, String msg) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(msg, "msg");
        FloatWindowTrace floatWindowTrace = LJII;
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        floatWindowTrace.getClass();
        if (!AbstractC1451370nlM.LIZIZ(liveMode)) {
            return;
        }
        HashMap<String, Boolean> map = LJIIIIZZ;
        if (map.containsKey(step)) {
            Boolean bool = map.get(step);
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                return;
            } else {
                map.put(step, bool2);
            }
        }
        C1451440nlT c1451440nlT = new C1451440nlT(step, i, msg);
        floatWindowTrace.LJI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("trace_step", c1451440nlT.LIZ), TuplesKt.to("trace_code", String.valueOf(c1451440nlT.LIZIZ)), TuplesKt.to("trace_msg", c1451440nlT.LIZJ)));
        C1451450nlU c1451450nlULIZJ = AbstractC1451370nlM.LIZJ();
        JSONObject jSONObject = c1451450nlULIZJ.LIZ;
        BaseMonitor.LJIILJJIL(jSONObject, "trace_step", c1451440nlT.LIZ);
        BaseMonitor.LJIIL(jSONObject, "trace_code", c1451440nlT.LIZIZ);
        BaseMonitor.LJIILJJIL(jSONObject, "trace_msg", c1451440nlT.LIZJ);
        AbstractC1451370nlM.LJFF(floatWindowTrace, jSONObject, c1451450nlULIZJ.LIZJ);
        C1451450nlU c1451450nlULIZJ2 = AbstractC1451370nlM.LIZJ();
        floatWindowTrace.LJ(c1451440nlT.LIZIZ, c1451440nlT.LIZ, c1451440nlT.LIZJ, c1451450nlULIZJ2.LIZ, c1451450nlULIZJ2.LIZIZ, c1451450nlULIZJ2.LIZJ);
    }
}
