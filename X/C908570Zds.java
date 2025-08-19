package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("live_extremely_weak_net_optimize")
/* renamed from: X.0Zds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908570Zds {
    public static Map<String, Object> LIZ;
    public static boolean LIZIZ;
    public static final ArrayList<Integer> LIZJ;
    public static final C908560Zdr LIZLLL;

    static {
        C908560Zdr c908560Zdr = new C908560Zdr();
        LIZJ = new ArrayList<>();
        C908560Zdr c908560Zdr2 = (C908560Zdr) ABManager.getInstance().getValueSafely(true, "live_extremely_weak_net_optimize", 31744, C908560Zdr.class, c908560Zdr);
        if (c908560Zdr2 != null) {
            c908560Zdr = c908560Zdr2;
        }
        LIZLLL = c908560Zdr;
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1EWD.LIZJ(4, "LiveWeakNetOptComponent", msg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.Map] */
    @JvmStatic
    public static final boolean LIZJ(String scene) {
        boolean zLJI;
        ArrayList arrayList;
        ?? r0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C908560Zdr c908560Zdr = LIZLLL;
        if (!c908560Zdr.LIZ()) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null) {
            LiveData factor = iStrategyService.getFactor("live_preview_wormhole_check", (String) linkedHashMap, false, true);
            if (factor != null && (r0 = (Map) factor.getValue()) != 0) {
                linkedHashMap = r0;
            }
            Boolean boolLIZJ = FormatExtensionKtKt.LIZJ("enable_wormhole_check", linkedHashMap);
            if (boolLIZJ != null) {
                zLJI = boolLIZJ.booleanValue();
            } else {
                zLJI = c908560Zdr.LJI();
            }
            LIZIZ = zLJI;
            Object obj = linkedHashMap.get("good_net_grade");
            if ((obj instanceof ArrayList) && (arrayList = (ArrayList) obj) != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNull(next);
                    Integer num = NumberOperationKt.toInt(next);
                    if (num != null) {
                        LIZJ.add(Integer.valueOf(num.intValue()));
                    }
                }
            }
        }
        LIZ = linkedHashMap;
        if (!linkedHashMap.isEmpty()) {
            if (!LIZIZ) {
                return false;
            }
            C908560Zdr c908560Zdr2 = LIZLLL;
            if (!c908560Zdr2.LJIIIZ().contains(scene) && !c908560Zdr2.LJIIIZ().isEmpty()) {
                return false;
            }
        } else {
            C908560Zdr c908560Zdr3 = LIZLLL;
            if (!c908560Zdr3.LJI()) {
                return false;
            }
            if (!c908560Zdr3.LJIIIZ().contains(scene) && !c908560Zdr3.LJIIIZ().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static void LIZIZ(Aweme aweme, String eventType, String type) {
        Long lValueOf;
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(type, "type");
        EventBusWrapper.post(new C0LNJ(eventType, -1, aweme, "boost"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteAndCollect, room_id:");
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            lValueOf = Long.valueOf(liveRoom.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LIZ(StringBuilderCache.release(sb));
        LiveOuterService.LLLLLLIL().LLJIJIL();
        C928130a9Q.LIZ.LJIILL(aweme);
        LIZLLL(aweme, eventType, type);
    }

    public static void LIZLLL(Aweme aweme, String eventType, String type) {
        IRoom liveRoom;
        Room room;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(type, "type");
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", String.valueOf(room.getId())));
            mapMutableMapOf.put("enter_from_merge", eventType);
            mapMutableMapOf.put("enter_method", "live_cell");
            mapMutableMapOf.put("action_type", "draw");
            mapMutableMapOf.put("anchor_id", room.getAnchorId());
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            mapMutableMapOf.put("request_id", requestId);
            mapMutableMapOf.put("type", type);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_feed_no_distribute", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.live.experiments.LiveExtremelyWeakNetOptAB", "com.ss.android.ugc.aweme.live.experiments.LiveExtremelyWeakNetOptAB", "reportNoDistributeFeed", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
