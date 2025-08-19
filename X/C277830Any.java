package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.overscroll.IOverScrollDecor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IPersonalizedContext;
import com.bytedance.android.livesdkapi.service.ILiveNetworkPredict;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Any, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277830Any {
    public static final C277840Anz LIZ;
    public static int LIZIZ;
    public static String LIZJ;
    public static final Set<String> LIZLLL;
    public static final Map<Long, IPersonalizedContext> LJ;

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ.LJI() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF() {
        C277840Anz c277840Anz = LIZ;
        if (c277840Anz.LJI() != 3 && c277840Anz.LJI() != 4) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIL() {
        C277840Anz c277840Anz = LIZ;
        if (!c277840Anz.LJII() && !c277840Anz.LJFF()) {
            return false;
        }
        return true;
    }

    static {
        Map<String, C1414905Yy> mapLIZIZ;
        C277840Anz value = C277900Ao5.LIZ.getValue();
        LIZ = value;
        LIZIZ = 1;
        LIZJ = "next_room";
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("follow_recommend");
        LIZLLL = linkedHashSet;
        LJ = new LinkedHashMap();
        if (LJIIL() && value != null && (mapLIZIZ = value.LIZIZ()) != null && (!mapLIZIZ.isEmpty())) {
            for (C1414905Yy c1414905Yy : mapLIZIZ.values()) {
                if (c1414905Yy.LJFF().length() > 0 && c1414905Yy.LJI().length() > 0) {
                    Set<String> set = LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    String lowerCase = c1414905Yy.LJFF().toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    sb.append(lowerCase);
                    sb.append('_');
                    String lowerCase2 = c1414905Yy.LJI().toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    sb.append(lowerCase2);
                    set.add(StringBuilderCache.release(sb));
                }
            }
        }
    }

    @JvmStatic
    public static final void LJII(String str) {
        ALogger.i("InnerFeedEmptyRecommendGuideUtil", str);
    }

    @JvmStatic
    public static final Map<String, String> LIZ(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 2) {
            linkedHashMap.put("is_first_draw", String.valueOf(LIZIZ));
        }
        if (LIZIZ == 0) {
            linkedHashMap.put("last_show_type", LIZJ);
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final boolean LIZIZ(String enterSource) {
        C277840Anz c277840Anz;
        Map<String, C1414905Yy> mapLIZIZ;
        C1414905Yy c1414905Yy;
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        if (!LIZJ() || (c277840Anz = LIZ) == null || (mapLIZIZ = c277840Anz.LIZIZ()) == null || !mapLIZIZ.containsKey(enterSource) || (c1414905Yy = c277840Anz.LIZIZ().get(enterSource)) == null || !c1414905Yy.LJII()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(String enterSource) {
        List<String> listLIZLLL;
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        if (!LIZJ() || (listLIZLLL = LIZ.LIZLLL()) == null) {
            return false;
        }
        String lowerCase = enterSource.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!listLIZLLL.contains(lowerCase)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ(String str) {
        if (str != null && str.length() == 0) {
            return false;
        }
        if (LJIIL()) {
            for (String str2 : LIZLLL) {
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
        } else if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "follow_recommend_", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIIZ(boolean z) {
        String str;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "down";
        } else {
            str = "up";
        }
        linkedHashMap.put("draw_action", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_end_to_recommend_draw_success", linkedHashMap, new C274780Aj3(), Room.class);
    }

    @JvmStatic
    public static final boolean LJI(String str, String str2) {
        Map<String, C1414905Yy> mapLIZIZ;
        C1414905Yy c1414905Yy;
        if (!LIZJ() || str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        C277840Anz c277840Anz = LIZ;
        if (c277840Anz == null || (mapLIZIZ = c277840Anz.LIZIZ()) == null || !mapLIZIZ.containsKey(strRelease) || (c1414905Yy = c277840Anz.LIZIZ().get(strRelease)) == null || !c1414905Yy.LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJIIJ(Long l, Map map) {
        Object obj;
        Map<String, String> mapLIZ;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map == null || (obj = map.get("exit_type")) == null) {
            obj = "right_draw";
        }
        linkedHashMap.put("exit_type", obj);
        if (l != null) {
            IPersonalizedContext iPersonalizedContext = (IPersonalizedContext) ((LinkedHashMap) LJ).get(Long.valueOf(l.longValue()));
            if (iPersonalizedContext != null && (mapLIZ = iPersonalizedContext.LIZ()) != null && (!mapLIZ.isEmpty())) {
                linkedHashMap.putAll(mapLIZ);
            }
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_live_exit_new", linkedHashMap, new C274780Aj3(), Room.class);
    }

    @JvmStatic
    public static final void LJIIIIZZ(IOverScrollDecor iOverScrollDecor, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oldState = ");
        sb.append(i);
        sb.append(", newState = ");
        sb.append(i2);
        ALogger.i("InnerFeedEmptyRecommendGuideUtil", StringBuilderCache.release(sb));
        if (i == 2) {
            if (i2 == 3) {
                if (iOverScrollDecor != null && iOverScrollDecor.getLoadingEnable()) {
                    LIZJ = "more";
                    return;
                } else {
                    LIZJ = "end";
                    return;
                }
            }
        } else if (i != 2) {
            return;
        }
        if (i2 != 5) {
            return;
        }
        LIZJ = "loading";
    }

    @JvmStatic
    public static final void LJIIJJI(int i, long j, String showType, int i2, boolean z, int i3) {
        int iObtainSynthesizePredictValue;
        String str;
        Intrinsics.checkNotNullParameter(showType, "showType");
        ILiveNetworkPredict iLiveNetworkPredict = (ILiveNetworkPredict) ServiceManager.getService(ILiveNetworkPredict.class);
        if (iLiveNetworkPredict != null) {
            iObtainSynthesizePredictValue = iLiveNetworkPredict.obtainSynthesizePredictValue();
        } else {
            iObtainSynthesizePredictValue = -1;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("live_container_status_active", str);
        linkedHashMap.put("live_item_count", String.valueOf(i));
        linkedHashMap.put("live_current_pos", String.valueOf(i2));
        linkedHashMap.put("show_type", showType);
        linkedHashMap.put("load_more_state", String.valueOf(i3));
        linkedHashMap.put("network_predict", String.valueOf(iObtainSynthesizePredictValue));
        if (j > 0) {
            linkedHashMap.put("occur_range_duration", String.valueOf(SystemClock.elapsedRealtime() - j));
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_live_stream_to_end", linkedHashMap, new C274780Aj3(), Room.class);
    }
}
