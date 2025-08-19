package com.bytedance.android.live.broadcastgame.opengame.service;

import X.AbstractC1816306xC;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1466690oA4;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class TrackCommonService implements InterfaceC1466690oA4 {
    public static final /* synthetic */ int d = 0;
    public final PluginContext a;
    public long b;
    public final Lazy c;

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    public PluginContext LIZIZ() {
        return this.a;
    }

    public final void LIZJ() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) this.c.getValue());
        linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.b));
        LIZ(linkedHashMap);
        iLiveLoggerLIZLLL.sendLog("livesdk_small_program_duration", linkedHashMap, Room.class);
    }

    public final void LIZLLL() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) this.c.getValue());
        LIZ(linkedHashMap);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_small_program_end", linkedHashMap, Room.class);
    }

    public final void LJ() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) this.c.getValue());
        LIZ(linkedHashMap);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_small_program_start", linkedHashMap, Room.class);
    }

    public TrackCommonService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 404));
    }

    public final void LIZ(Map<String, String> data) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LIZIZ().isAnchor()) {
            str = "anchor";
        } else {
            str = "user";
        }
        data.put("user_type", str);
        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        if (LIZIZ().isAnchor()) {
            data.put("anchor_id", idString);
            return;
        }
        data.put("user_id", idString);
        String[] strArr = {"enter_from_merge", "enter_method"};
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        Intrinsics.checkNotNull(filter, "null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.PageSourceFilter");
        AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
        int i = 0;
        do {
            String str3 = strArr[i];
            if (abstractC1816306xC.LIZ.containsKey(str3) && (str2 = abstractC1816306xC.LIZ.get(str3)) != null) {
                data.put(str3, str2);
            }
            i++;
        } while (i < 2);
    }
}
