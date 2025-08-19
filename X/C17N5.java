package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareLiveSearchFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.log.filter.LinkmicSceneData;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.log.LogCommonInstance;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17N5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17N5 implements InterfaceC20878216gD, InterfaceC20867216eR, InterfaceC1651660syP, C07VH {
    public final Map<LogCommon, Class<? extends Object>> a = MapsKt__MapsKt.mapOf(TuplesKt.to(LogCommon.ROOM, IRoom.class), TuplesKt.to(LogCommon.LIVE_SHARE_LOG, LiveShareLog.class), TuplesKt.to(LogCommon.PAGE_SOURCE_LOG, IMiddlewarePageFilter.class), TuplesKt.to(LogCommon.FOLLOW_LOG, FollowLog.class), TuplesKt.to(LogCommon.RECOMMEND_SOURCE_LOG, RecommendSourceLog.class), TuplesKt.to(LogCommon.LIVE_END_PAGE_LOG, LiveEndPageLog.class), TuplesKt.to(LogCommon.DRAWER_LOG, LiveDrawerLog.class), TuplesKt.to(LogCommon.LIVE_AD_LOG, LiveAdLog.class), TuplesKt.to(LogCommon.GAME_PARAM_ITEM, C1465640o8N.class), TuplesKt.to(LogCommon.LIVE_SEARCH_LOG, LiveSearchLog.class), TuplesKt.to(LogCommon.LINKMIC_SCENE_DATA, LinkmicSceneData.class), TuplesKt.to(LogCommon.REMOVE_STAGING_FLAG_LOG, RemoveStagingFlagLog.class), TuplesKt.to(LogCommon.PAD_DATA_LOG, C1777606qx.class));
    public final Map<LogCommonInstance, LiveAdLog> b = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(LogCommonInstance.LIVE_AD_LOG, LiveAdLog.inst()));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20878216gD
    public final Class<?> LLZZLLIL(LogCommon enumLog) {
        Intrinsics.checkNotNullParameter(enumLog, "enumLog");
        return this.a.get(enumLog);
    }

    @Override // X.InterfaceC20867216eR
    public final InterfaceC2359281HGx removeSendLogFilter(Object uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        return MiddlewareLiveLogger.inst().removeSendLogFilter(uniqueId);
    }

    @Override // X.InterfaceC20878216gD
    public final Object z1(LogCommonInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        return this.b.get(instance);
    }

    @Override // X.InterfaceC20878216gD
    public final C17N9 LJLJJLL(LogCommon logCommon) {
        final ILiveLogFilter filter;
        Intrinsics.checkNotNullParameter(logCommon, "logCommon");
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Class<?> clsLLZZLLIL = LLZZLLIL(logCommon);
        if (clsLLZZLLIL == null || (filter = middlewareLiveLoggerInst.getFilter(clsLLZZLLIL)) == null) {
            return null;
        }
        if (filter instanceof IMiddlewarePageFilter) {
            return new C17N9(filter) { // from class: X.17N6
                public final Lazy LIZIZ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(filter);
                    Intrinsics.checkNotNullParameter(filter, "filter");
                    this.LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(filter, 105));
                }
            };
        }
        if (filter instanceof IMiddlewareRoomFilter) {
            return new C17N9(filter) { // from class: X.17N7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(filter);
                    Intrinsics.checkNotNullParameter(filter, "filter");
                }
            };
        }
        if (filter instanceof IMiddlewareLiveSearchFilter) {
            return new C17N9(filter) { // from class: X.17N8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(filter);
                    Intrinsics.checkNotNullParameter(filter, "filter");
                }
            };
        }
        return new C17N9(filter);
    }

    @Override // X.InterfaceC20867216eR
    public final void addSendLogFilter(Object uniqueId, InterfaceC2359281HGx filter) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(filter, "filter");
        MiddlewareLiveLogger.inst().addSendLogFilter(uniqueId, filter);
    }

    @Override // X.InterfaceC1651660syP
    public final void sendLog(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Class[] clsArr = (Class[]) CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new Class[]{LLZZLLIL(LogCommon.ROOM), LLZZLLIL(LogCommon.PAGE_SOURCE_LOG)}).toArray(new Class[0]);
        middlewareLiveLoggerInst.sendLog(eventName, params, Arrays.copyOf(clsArr, clsArr.length));
    }

    @Override // X.InterfaceC20867216eR
    public final void LLIZLLLIL(String eventName, List filter, Map params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(filter, "filter");
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Object[] array = filter.toArray(new Object[0]);
        middlewareLiveLoggerInst.sendLog(eventName, params, Arrays.copyOf(array, array.length));
    }
}
