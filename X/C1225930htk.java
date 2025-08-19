package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.c2feed.data.SearchC2Variable;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.c2feed.experiment.SearchDoubleColumnSar;
import com.ss.android.ugc.aweme.search.model.AfterFeedExtra;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0htk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225930htk {
    public static final HashMap<String, SearchC2Variable> LIZ = new HashMap<>();

    public static SearchC2Variable LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        HashMap<String, SearchC2Variable> map = LIZ;
        SearchC2Variable searchC2Variable = map.get(eventType);
        if (searchC2Variable == null) {
            searchC2Variable = new SearchC2Variable();
            map.put(eventType, searchC2Variable);
        }
        return searchC2Variable;
    }

    public static String LIZIZ(String eventType) {
        Set setKeySet;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String str = null;
        if (!SearchDoubleColumnSar.LIZ()) {
            return null;
        }
        Map mapLIZIZ = ((C1225960htn) LIZ(eventType).LIZLLL.getValue()).LIZIZ();
        if (mapLIZIZ != null && (setKeySet = mapLIZIZ.keySet()) != null) {
            str = (String) CollectionsKt___CollectionsKt.lastOrNull(setKeySet);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id = ");
        sb.append(str);
        StringBuilderCache.release(sb);
        return str;
    }

    public static boolean LIZJ(JSONObject videoInfoExtra) {
        Intrinsics.checkNotNullParameter(videoInfoExtra, "videoInfoExtra");
        if (!SearchDoubleColumnSar.LIZ()) {
            return false;
        }
        try {
            if (!videoInfoExtra.has("recent_show_items") && !videoInfoExtra.has("recent_click_items")) {
                Result.m1866constructorimpl(Unit.INSTANCE);
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ent.mai4.c2.dat.SearchC2VariableStore", "hasRecentShowClickData", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static boolean LIZLLL(String eventType, JSONObject json) {
        Set<String> setKeySet;
        long jLongValue;
        Set<String> setKeySet2;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(json, "json");
        if (!SearchDoubleColumnSar.LIZ()) {
            return false;
        }
        SearchC2Variable searchC2VariableLIZ = LIZ(eventType);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map mapLIZIZ = ((C1225960htn) searchC2VariableLIZ.LIZLLL.getValue()).LIZIZ();
        if (mapLIZIZ != null && (setKeySet2 = mapLIZIZ.keySet()) != null) {
            for (String str : setKeySet2) {
                Long l = (Long) ((ConcurrentHashMap) searchC2VariableLIZ.LJ.getValue()).get(str);
                if (l != null) {
                    jLongValue2 = l.longValue();
                } else {
                    jLongValue2 = 0;
                }
                arrayList.add(new AfterFeedExtra.SugSource(str, Long.valueOf(jLongValue2)));
            }
        }
        Map mapLIZIZ2 = ((C1225960htn) searchC2VariableLIZ.LIZIZ.getValue()).LIZIZ();
        if (mapLIZIZ2 != null && (setKeySet = mapLIZIZ2.keySet()) != null) {
            for (String str2 : setKeySet) {
                Long l2 = (Long) ((ConcurrentHashMap) searchC2VariableLIZ.LIZJ.getValue()).get(str2);
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                arrayList2.add(new AfterFeedExtra.SugSource(str2, Long.valueOf(jLongValue)));
            }
        }
        AfterFeedExtra afterFeedExtra = new AfterFeedExtra(arrayList, arrayList2);
        if (!afterFeedExtra.isValid()) {
            return false;
        }
        afterFeedExtra.putToTarget(json, AfterFeedExtra.DEFAULT_TARGET_KEYS);
        return true;
    }
}
