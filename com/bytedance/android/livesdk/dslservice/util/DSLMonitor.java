package com.bytedance.android.livesdk.dslservice.util;

import X.C274780Aj3;
import X.C784920Ujv;
import X.C944720aaB;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class DSLMonitor {
    public final String LIZ = "livesdk_dsl_load_component_card";
    public final String LIZIZ = "livesdk_dsl_load_component_result";
    public final String LIZJ = "TriangleManager";

    public String LIZJ() {
        return this.LIZJ;
    }

    public final void LIZ(Function1<? super C784920Ujv, Unit> initBlock) {
        Intrinsics.checkNotNullParameter(initBlock, "initBlock");
        LJ(0, initBlock);
    }

    public final void LIZLLL(Function1<? super C784920Ujv, Unit> initBlock) {
        Intrinsics.checkNotNullParameter(initBlock, "initBlock");
        LJ(1, initBlock);
    }

    public final void LJII(String name, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(map, "map");
        MiddlewareLiveLogger.inst().sendLog(name, map, IRoom.class, C274780Aj3.class);
        LJ(1, new ALambdaS101S1200000_19(name, (String) this, (DSLMonitor) map, (Map<String, String>) 1));
    }

    public final void LJ(int i, Function1<? super C784920Ujv, Unit> function1) {
        Function2 function2 = DSLMonitor$logDebugInfo$logFunc$1.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    function2 = DSLMonitor$logDebugInfo$2.INSTANCE;
                }
            } else {
                function2 = DSLMonitor$logDebugInfo$1.INSTANCE;
            }
            C784920Ujv c784920Ujv = new C784920Ujv();
            function1.invoke(c784920Ujv);
            String str = "";
            if (c784920Ujv.LIZIZ != null) {
                String strLIZJ = c784920Ujv.LIZ;
                if (strLIZJ == null) {
                    strLIZJ = LIZJ();
                }
                String str2 = c784920Ujv.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                function2.invoke(strLIZJ, str2);
            }
            Throwable th = c784920Ujv.LIZJ;
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                String strLIZJ2 = c784920Ujv.LIZ;
                if (strLIZJ2 == null) {
                    strLIZJ2 = LIZJ();
                }
                sb.append(strLIZJ2);
                String str3 = c784920Ujv.LIZIZ;
                if (str3 != null) {
                    str = str3;
                }
                sb.append(str);
                SafetyGuard.ensureNotReachHere(th, StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJFF(int i, String dslType, String loadType, String id) {
        Intrinsics.checkNotNullParameter(dslType, "dslType");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(id, "id");
        HashMap map = new HashMap();
        map.put("result", String.valueOf(i));
        map.put("dsl_type", dslType);
        map.put("load_type", loadType);
        map.put("id", id);
        LJII(this.LIZIZ, map);
    }

    public static void LJI(int i, String event, long j, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(map, "map");
        C944720aaB c944720aaB = new C944720aaB(event, LiveTracingMonitor.EventModule.common);
        c944720aaB.LJIIIZ(j);
        c944720aaB.LJIILIIL(i);
        for (Map.Entry entry : map.entrySet()) {
            c944720aaB.LJ((String) entry.getKey(), (String) entry.getValue());
        }
        c944720aaB.LIZ().LIZ();
    }

    public static HashMap LIZIZ(long j, String id, String dslType, String loadType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(dslType, "dslType");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("template", id);
        pairArr[1] = TuplesKt.to("cost", String.valueOf(j));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("isFirst", str);
        pairArr[3] = TuplesKt.to("loadType", loadType);
        pairArr[4] = TuplesKt.to("dsl_type", dslType);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }
}
