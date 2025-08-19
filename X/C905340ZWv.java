package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ZWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905340ZWv implements C0ZWO {
    public static final C905220ZWj LIZIZ = new InterfaceC905240ZWl() { // from class: X.0ZWj
        @Override // X.InterfaceC905240ZWl
        public final C0ZWO create() {
            return new C905340ZWv();
        }
    };
    public final Map<String, String> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("no_strategy", ProfileManager.VERSION));

    @Override // X.C0ZWO
    public final void LIZ(C0ZWK params, C0ZWQ result) {
        Map map;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        Integer intOrNull6;
        Integer intOrNull7;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null) {
            Integer intOrNull8 = null;
            LiveData factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "player_pre_processor", this.LIZ, false, false, 12, null);
            if (factor$default != null && (map = (Map) factor$default.getValue()) != null && (!map.isEmpty()) && !Intrinsics.areEqual(map, this.LIZ)) {
                Integer intOrNull9 = null;
                if (1 != 0) {
                    String str = (String) map.get("Enable");
                    if (str != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                    } else {
                        intOrNull = null;
                    }
                    C905350ZWw.LIZ = intOrNull;
                    String str2 = (String) map.get("EnablePreCreatedPlayer");
                    if (str2 != null) {
                        intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                    } else {
                        intOrNull2 = null;
                    }
                    C905350ZWw.LIZIZ = intOrNull2;
                    String str3 = (String) map.get("PreIOEnable");
                    if (str3 != null) {
                        intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3);
                    } else {
                        intOrNull3 = null;
                    }
                    C905350ZWw.LIZJ = intOrNull3;
                    String str4 = (String) map.get("PreIOTimeout");
                    if (str4 != null) {
                        intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4);
                    } else {
                        intOrNull4 = null;
                    }
                    C905350ZWw.LIZLLL = intOrNull4;
                    String str5 = (String) map.get("PreIOWinSize");
                    if (str5 != null) {
                        intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(str5);
                    } else {
                        intOrNull5 = null;
                    }
                    C905350ZWw.LJ = intOrNull5;
                    String str6 = (String) map.get("PreIOTimeoutDur");
                    if (str6 != null) {
                        intOrNull6 = StringsKt__StringNumberConversionsKt.toIntOrNull(str6);
                    } else {
                        intOrNull6 = null;
                    }
                    C905350ZWw.LJFF = intOrNull6;
                    String str7 = (String) map.get("PreRedirectEnable");
                    if (str7 != null) {
                        intOrNull7 = StringsKt__StringNumberConversionsKt.toIntOrNull(str7);
                    } else {
                        intOrNull7 = null;
                    }
                    C905350ZWw.LJII = intOrNull7;
                    String str8 = (String) map.get("PreBackSourceEnable");
                    if (str8 != null) {
                        intOrNull8 = StringsKt__StringNumberConversionsKt.toIntOrNull(str8);
                    }
                    C905350ZWw.LJIIIIZZ = intOrNull8;
                    String str9 = (String) map.get("IOPreProcessorEnable");
                    if (str9 != null) {
                        intOrNull9 = StringsKt__StringNumberConversionsKt.toIntOrNull(str9);
                    }
                    C905350ZWw.LJI = intOrNull9;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preCreatedPlayerEnable:");
                    sb.append(C905350ZWw.LIZIZ);
                    sb.append(",preIOEnable:");
                    sb.append(C905350ZWw.LIZJ);
                    sb.append(",preRedirectEnable:");
                    sb.append(C905350ZWw.LJII);
                    sb.append(",preBackSourceEnable:");
                    sb.append(C905350ZWw.LJIIIIZZ);
                    sb.append(",preIOTimeoutDur:");
                    sb.append(C905350ZWw.LJFF);
                    ALogger.i("PlayerPreProcessorStrategyNode", StringBuilderCache.release(sb));
                }
            }
        }
    }
}
