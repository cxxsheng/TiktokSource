package X;

import android.text.TextUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IBcmSearchTrack;
import com.bytedance.android.livesdk.log.filter.IMiddlewareLiveSearchFilter;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276340AlZ extends AbstractC1816306xC<LiveSearchLog> implements IMiddlewareLiveSearchFilter {
    public LiveSearchLog LIZIZ;
    public final Map<String, String> LIZJ;

    @Override // com.bytedance.android.livesdk.log.filter.IMiddlewareLiveSearchFilter
    public final LiveSearchLog getData() {
        return this.LIZIZ;
    }

    public C276340AlZ() {
        Map<String, String> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.LIZJ = mapSynchronizedMap;
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(LiveSearchLog liveSearchLog) {
        this.LIZIZ = liveSearchLog;
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, LiveSearchLog liveSearchLog) {
        long currentRoomId;
        boolean z;
        LiveSearchLog liveSearchLog2;
        Map<String, String> searchMap;
        String str;
        boolean z2;
        LiveSearchLog liveSearchLog3;
        Map<String, String> searchMap2;
        String str2;
        boolean z3;
        LiveSearchLog liveSearchLog4;
        Map<String, String> searchMap3;
        String str3;
        LiveSearchLog liveSearchLog5;
        String searchParams;
        String currentBtmPageId;
        IBcmSearchTrack iBcmSearchTrack;
        Map<String, Object> mapAppendSearchParams;
        String logExtra;
        Map<Long, String> searchParamsMap;
        LiveSearchLog liveSearchLog6;
        Map<Long, String> searchJumps;
        Map<Long, String> searchJumps2;
        LiveSearchLog liveSearchLog7;
        Map<Long, String> searchResultIds;
        Map<Long, String> searchResultIds2;
        LiveSearchLog liveSearchLog8;
        Map<Long, String> searchIds;
        Map<Long, String> searchIds2;
        LiveSearchLog liveSearchLog9 = liveSearchLog;
        if (liveSearchLog9 != null) {
            currentRoomId = liveSearchLog9.getCurrentRoomId();
        } else {
            currentRoomId = 0;
        }
        LiveSearchLog liveSearchLog10 = this.LIZIZ;
        if (liveSearchLog10 != null && (searchIds2 = liveSearchLog10.getSearchIds()) != null && searchIds2.containsKey(Long.valueOf(currentRoomId))) {
            z = true;
        } else {
            z = false;
        }
        String str4 = "";
        if (!z ? (liveSearchLog2 = this.LIZIZ) == null || (searchMap = liveSearchLog2.getSearchMap()) == null || (str = searchMap.get("search_id")) == null : (liveSearchLog8 = this.LIZIZ) == null || (searchIds = liveSearchLog8.getSearchIds()) == null || (str = searchIds.get(Long.valueOf(currentRoomId))) == null) {
            str = "";
        }
        LiveSearchLog liveSearchLog11 = this.LIZIZ;
        if (liveSearchLog11 != null && (searchResultIds2 = liveSearchLog11.getSearchResultIds()) != null && searchResultIds2.containsKey(Long.valueOf(currentRoomId))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 ? (liveSearchLog3 = this.LIZIZ) == null || (searchMap2 = liveSearchLog3.getSearchMap()) == null || (str2 = searchMap2.get("search_result_id")) == null : (liveSearchLog7 = this.LIZIZ) == null || (searchResultIds = liveSearchLog7.getSearchResultIds()) == null || (str2 = searchResultIds.get(Long.valueOf(currentRoomId))) == null) {
            str2 = "";
        }
        LiveSearchLog liveSearchLog12 = this.LIZIZ;
        if (liveSearchLog12 != null && (searchJumps2 = liveSearchLog12.getSearchJumps()) != null && searchJumps2.containsKey(Long.valueOf(currentRoomId))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 ? (liveSearchLog4 = this.LIZIZ) == null || (searchMap3 = liveSearchLog4.getSearchMap()) == null || (str3 = searchMap3.get("search_jump")) == null : (liveSearchLog6 = this.LIZIZ) == null || (searchJumps = liveSearchLog6.getSearchJumps()) == null || (str3 = searchJumps.get(Long.valueOf(currentRoomId))) == null) {
            str3 = "";
        }
        LiveSearchLog liveSearchLog13 = this.LIZIZ;
        if ((liveSearchLog13 == null || (searchParamsMap = liveSearchLog13.getSearchParamsMap()) == null || (searchParams = searchParamsMap.get(Long.valueOf(currentRoomId))) == null) && ((liveSearchLog5 = this.LIZIZ) == null || (searchParams = liveSearchLog5.getSearchParams()) == null)) {
            searchParams = "";
        }
        LiveSearchLog liveSearchLog14 = this.LIZIZ;
        if (liveSearchLog14 != null && (logExtra = liveSearchLog14.getLogExtra()) != null) {
            str4 = logExtra;
        }
        if (!TextUtils.isEmpty(str) && map != null) {
            map.put("search_id", str);
        }
        if (!TextUtils.isEmpty(str2) && map != null) {
            map.put("search_result_id", str2);
        }
        if (!TextUtils.isEmpty(str3) && map != null) {
            map.put("search_jump", str3);
        }
        if (!TextUtils.isEmpty(searchParams) && map != null) {
            map.put("search_params", searchParams);
        }
        if (!TextUtils.isEmpty(str4) && map != null) {
            map.put("log_extra", str4);
        }
        if (liveSearchLog9 != null && (currentBtmPageId = liveSearchLog9.getCurrentBtmPageId()) != null && map != null && (iBcmSearchTrack = (IBcmSearchTrack) ServiceManager.getService(IBcmSearchTrack.class)) != null && (mapAppendSearchParams = iBcmSearchTrack.appendSearchParams(currentBtmPageId, MapsKt__MapsKt.toMutableMap(map))) != null) {
            for (Map.Entry<String, Object> entry : mapAppendSearchParams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key.length() > 0) {
                    map.put(key, String.valueOf(value));
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            super.filter(map, liveSearchLog9);
        }
    }
}
