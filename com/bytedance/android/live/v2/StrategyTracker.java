package com.bytedance.android.live.v2;

import X.C471200ITb;
import X.C950230aj4;
import com.bytedance.salamander.adapter.SLThread;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS147S1100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StrategyTracker {
    public static final StrategyTracker LJIIIZ = new StrategyTracker();
    public final C471200ITb LIZ;
    public Map<String, Long> LIZIZ;
    public Map<String, Long> LIZJ;
    public Map<String, Long> LIZLLL;
    public Map<String, Long> LJ;
    public Map<String, Long> LJFF;
    public long LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;

    public StrategyTracker() {
        C471200ITb c471200ITb = new C471200ITb("background", true);
        this.LIZ = c471200ITb;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJIIIIZZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        C950230aj4 c950230aj4 = C950230aj4.LJIIJ;
        boolean z = c950230aj4.LJI;
        this.LJII = z;
        c950230aj4.getClass();
        this.LJIIIIZZ = c950230aj4.LJIIIIZZ;
        if (z && c950230aj4.LJII) {
            SLThread.LIZ.runOnThread(0.0d, c471200ITb, new ALambdaS906S0100000_22(this, 139));
        }
    }

    public final void LIZ() {
        if (this.LJII && this.LJI > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("test_strategy_map", this.LIZIZ);
            linkedHashMap.put("hit_strategy_map", this.LIZJ);
            linkedHashMap.put("factor_map", this.LIZLLL);
            linkedHashMap.put("feature_map", this.LJ);
            linkedHashMap.put("history_map", this.LJFF);
            Bridge.LIZLLL("livesdk_live_strategy_track", linkedHashMap);
            this.LIZIZ.clear();
            this.LIZJ.clear();
            this.LIZLLL.clear();
            this.LJ.clear();
            this.LJFF.clear();
            this.LJI = 0L;
        }
    }

    public final void LIZIZ(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (!this.LJII) {
            return;
        }
        SLThread.LIZ.runOnThread(0.0d, this.LIZ, new ALambdaS147S1100000_22(this, featureName, 9));
    }
}
