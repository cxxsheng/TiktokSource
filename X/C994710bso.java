package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.GrouponBsrSessionManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994710bso {
    public static final C994710bso LIZ = new C994710bso();

    public static void LIZ(String collectStatus, long j, C994760bst simpleData, NearbyPageType pageType) {
        String str;
        String strLIZ;
        String str2;
        Map<Object, Object> mapLIZIZ;
        Intrinsics.checkNotNullParameter(collectStatus, "collectStatus");
        Intrinsics.checkNotNullParameter(simpleData, "simpleData");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map linkedHashMap = simpleData.LIZ;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C994720bsp c994720bsp = simpleData.LIZLLL;
        if (c994720bsp == null) {
            return;
        }
        Integer num = simpleData.LJ;
        if (num != null && num.intValue() >= 0) {
            str = "coupon_popup";
        } else {
            str = "coupon_bar";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_groupon");
        eventMapBuilderNewBuilder.appendParam("entry_type", "12002");
        eventMapBuilderNewBuilder.appendParam("collect_from", str);
        eventMapBuilderNewBuilder.appendParam("collect_status", collectStatus);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("coupon_id", c994720bsp.LIZLLL());
        eventMapBuilderNewBuilder.appendParam("coupon_type", c994720bsp.LJ());
        eventMapBuilderNewBuilder.appendParam("coupon_credit", c994720bsp.LIZJ());
        eventMapBuilderNewBuilder.appendParam("ticket_id", c994720bsp.LJFF());
        C972830bJW<GrouponBsrSessionManager> c972830bJW = GrouponBsrSessionManager.LIZIZ;
        GrouponBsrSessionManager grouponBsrSessionManagerLIZ = C975710bOA.LIZ(pageType);
        if (grouponBsrSessionManagerLIZ == null || (strLIZ = grouponBsrSessionManagerLIZ.LIZ(false)) == null) {
            strLIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("groupon_bsr_session_id", strLIZ);
        try {
            Object obj = linkedHashMap.get("life_growth_track_for_all_event");
            Unit unit = null;
            if ((obj instanceof String) && (str2 = (String) obj) != null && (mapLIZIZ = C382901Ua.LIZIZ(str2)) != null) {
                for (Map.Entry<Object, Object> entry : mapLIZIZ.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.po.fee17.com294", "mobCouponCollectResult", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("coupon_collect_result", mapBuilder);
    }

    public static void LIZJ(String collectStatus, C994760bst simpleData, NearbyPageType pageType, String failReason) {
        String str;
        Intrinsics.checkNotNullParameter(collectStatus, "collectStatus");
        Intrinsics.checkNotNullParameter(simpleData, "simpleData");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        Map linkedHashMap = simpleData.LIZ;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C994720bsp c994720bsp = simpleData.LIZLLL;
        if (c994720bsp == null) {
            return;
        }
        Integer num = simpleData.LJ;
        if (num != null && num.intValue() >= 0) {
            str = "popup";
        } else {
            str = "bar";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.toMutableMap(linkedHashMap2));
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_groupon");
        eventMapBuilderNewBuilder.appendParam("life_extra_info", MapsKt__MapsKt.mutableMapOf(new Pair("life_homepage_fresh_type", C997300bwz.LIZIZ(pageType))));
        eventMapBuilderNewBuilder.appendParam("coupon_id", c994720bsp.LIZLLL());
        eventMapBuilderNewBuilder.appendParam("coupon_type", c994720bsp.LJ());
        eventMapBuilderNewBuilder.appendParam("task_type", str);
        eventMapBuilderNewBuilder.appendParam("coupon_popupbar_type", 1);
        eventMapBuilderNewBuilder.appendParam("life_coupon_amount", c994720bsp.LIZ());
        eventMapBuilderNewBuilder.appendParam("life_coupon_full_amount", c994720bsp.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("ticket_id", c994720bsp.LJFF());
        eventMapBuilderNewBuilder.appendParam("coupon_receive_status", collectStatus);
        eventMapBuilderNewBuilder.appendParam("fail_reason", failReason);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_popup_bar_coupon_click_result", mapBuilder);
        C994770bsu.LIZ.getClass();
        C994770bsu.LIZ("draw_coupon_result", collectStatus, "native");
    }

    public static void LIZIZ(C994710bso c994710bso, final boolean z, final String style, final String scene, final NearbyPageType pageType, Throwable th, Long l, String str, Boolean bool, boolean z2, int i) {
        final boolean z3 = z2;
        final String str2 = str;
        final Long l2 = l;
        final Throwable th2 = th;
        final Boolean bool2 = null;
        if ((i & 16) != 0) {
            th2 = null;
        }
        if ((i & 32) != 0) {
            l2 = null;
        }
        if ((i & 64) != 0) {
            str2 = null;
        }
        if ((i & 128) == 0) {
            bool2 = bool;
        }
        if ((i & 256) != 0) {
            z3 = false;
        }
        c994710bso.getClass();
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bsr
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:19:0x0086 A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:9:0x004b, B:11:0x004f, B:12:0x0057, B:14:0x0060, B:16:0x0068, B:19:0x0086, B:21:0x008c, B:23:0x0094, B:25:0x00a1, B:27:0x00a7, B:30:0x00b0), top: B:58:0x004b }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 325
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC994740bsr.run():void");
            }
        });
    }
}
