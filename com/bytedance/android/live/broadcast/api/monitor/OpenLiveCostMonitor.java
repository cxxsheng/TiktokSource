package com.bytedance.android.live.broadcast.api.monitor;

import X.C2359291HGy;
import android.os.SystemClock;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes25.dex */
public final class OpenLiveCostMonitor {
    public static Map<OpenLiveAction, Long> LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(89));

    public static void LIZIZ(OpenLiveAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!((Boolean) LIZIZ.getValue()).booleanValue()) {
            return;
        }
        if (LIZ == null) {
            LIZ = new LinkedHashMap();
        }
        Map<OpenLiveAction, Long> map = LIZ;
        if (map != null) {
            map.put(action, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    public static void LIZJ(LiveMode liveMode) {
        String strName;
        Pair pairLIZ;
        Pair pairLIZ2;
        if (!((Boolean) LIZIZ.getValue()).booleanValue() || LIZ == null) {
            return;
        }
        Pair[] pairArr = new Pair[9];
        if (liveMode != null) {
            strName = liveMode.name();
        } else {
            strName = null;
        }
        pairArr[0] = TuplesKt.to("live_mode", strName);
        OpenLiveAction openLiveAction = OpenLiveAction.CLICK_LIVE_BUTTON;
        OpenLiveAction openLiveAction2 = OpenLiveAction.PERMISSION_DIALOG_SHOW;
        pairArr[1] = LIZ(openLiveAction, openLiveAction2);
        LiveMode liveMode2 = LiveMode.SCREEN_RECORD;
        if (liveMode == liveMode2) {
            pairLIZ = LIZ(openLiveAction2, OpenLiveAction.PERMISSION_DIALOG_HIDE);
        } else {
            pairLIZ = TuplesKt.to(null, null);
        }
        pairArr[2] = pairLIZ;
        if (liveMode == liveMode2) {
            pairLIZ2 = LIZ(OpenLiveAction.PERMISSION_DIALOG_HIDE, OpenLiveAction.START_ACTIVITY);
        } else {
            pairLIZ2 = TuplesKt.to(null, null);
        }
        pairArr[3] = pairLIZ2;
        OpenLiveAction openLiveAction3 = OpenLiveAction.START_ACTIVITY;
        pairArr[4] = LIZ(openLiveAction, openLiveAction3);
        OpenLiveAction openLiveAction4 = OpenLiveAction.SHELL_FRAGMENT_CREATE;
        pairArr[5] = LIZ(openLiveAction3, openLiveAction4);
        OpenLiveAction openLiveAction5 = OpenLiveAction.SHOW_INTERACTION_START;
        pairArr[6] = LIZ(openLiveAction4, openLiveAction5);
        OpenLiveAction openLiveAction6 = OpenLiveAction.SHOW_INTERACTION_END;
        pairArr[7] = LIZ(openLiveAction5, openLiveAction6);
        pairArr[8] = LIZ(openLiveAction3, openLiveAction6);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_live_cost_event", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
        Map<OpenLiveAction, Long> map = LIZ;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        LIZ = null;
    }

    public static Pair LIZ(OpenLiveAction openLiveAction, OpenLiveAction openLiveAction2) {
        long jLongValue;
        long jLongValue2;
        Long l;
        Long l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from_");
        sb.append(openLiveAction.getValue());
        sb.append("_to_");
        sb.append(openLiveAction2.getValue());
        String strRelease = StringBuilderCache.release(sb);
        Map<OpenLiveAction, Long> map = LIZ;
        if (map != null && (l2 = (Long) ((LinkedHashMap) map).get(openLiveAction2)) != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        Map<OpenLiveAction, Long> map2 = LIZ;
        if (map2 != null && (l = (Long) ((LinkedHashMap) map2).get(openLiveAction)) != null) {
            jLongValue2 = l.longValue();
        } else {
            jLongValue2 = 0;
        }
        return TuplesKt.to(strRelease, String.valueOf(RangesKt___RangesKt.coerceAtLeast(jLongValue - jLongValue2, 0L)));
    }
}
