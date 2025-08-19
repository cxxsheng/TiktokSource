package com.bytedance.android.live.room.api.experience.log;

import X.C1903807Qz;
import X.C2237351Cao;
import X.C929660aBt;
import X.C929670aBu;
import X.InterfaceC1611180rv7;
import Y.AComparatorS78S0000000_25;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class ExpOptLog {
    public static final ExpOptLog LIZ = new ExpOptLog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(25));
    public static final Set<InterfaceC1611180rv7> LIZJ = new LinkedHashSet();

    public static StringBuilder LIZJ() {
        return (StringBuilder) LIZIZ.getValue();
    }

    @JvmStatic
    public static final void LIZLLL(C1903807Qz args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Throwable th = args.LIZIZ;
        if (th != null) {
            ALogger.e("LiveExpOptLog", args.LIZ, th);
        } else {
            ALogger.i("LiveExpOptLog", args.LIZ);
        }
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("LiveExpOptLog", msg);
        StringBuilder sbLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append('\n');
        sbLIZJ.append(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(DataCenter dataCenter) throws JSONException {
        IRoom empty_iroom;
        if (dataCenter == null || (empty_iroom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) == null) {
            empty_iroom = DataCenterMiddlewareExKt.getEMPTY_IROOM();
        }
        Set<InterfaceC1611180rv7> set = LIZJ;
        if (!set.isEmpty()) {
            LIZ.getClass();
            LIZJ().append("------以下业务场景响应了性能等级更新------\n");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (InterfaceC1611180rv7 interfaceC1611180rv7 : set) {
                LivePerfBizLevel level = interfaceC1611180rv7.getLevel();
                Object arrayList = linkedHashMap.get(level);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(level, arrayList);
                }
                ((List) arrayList).add(interfaceC1611180rv7);
            }
            SortedMap sortedMap = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap, new AComparatorS78S0000000_25(10));
            if (sortedMap != null) {
                for (Map.Entry entry : sortedMap.entrySet()) {
                    LIZ.getClass();
                    StringBuilder sbLIZJ = LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(((LivePerfBizLevel) entry.getKey()).name());
                    sb.append((char) 65306);
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    sb.append(CollectionsKt___CollectionsKt.joinToString$default((Iterable) value, null, null, null, 0, null, AFLambdaS390S0000000_32.get$arr$(44), 31, null));
                    sb.append('\n');
                    sbLIZJ.append(StringBuilderCache.release(sb));
                }
                LIZ.getClass();
                LIZJ().append("------ end ------");
                String string = LIZJ().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C929660aBt c929660aBtLIZ = C929670aBu.LIZ("exp_opt_change", "live_exp_opt");
                c929660aBtLIZ.LJ = "webcast_client_community";
                c929660aBtLIZ.LJIIIZ = 0;
                c929660aBtLIZ.LJIIJ = "";
                c929660aBtLIZ.LJI = empty_iroom.getIdStr();
                c929660aBtLIZ.LJIIIIZZ = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                c929660aBtLIZ.LJII = empty_iroom.getAnchorId();
                C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("perf_change_log", string);
                TraceMonitor.monitorEvent(c2237351CaoLIZ, jSONObject);
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ(string);
                LIZLLL(simpleAlogArgsBuilder.LIZIZ());
                LIZJ.clear();
                StringsKt.clear(LIZJ());
            }
        }
    }
}
