package com.bytedance.android.live.impl.logfilter;

import X.C08EE;
import X.C1606010rmm;
import X.C274780Aj3;
import X.InterfaceC1591810rPs;
import X.InterfaceC912790Zkg;
import android.util.LongSparseArray;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.feature.config.LivePostClientSequenceConfig;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.service.FeedFeatureManager;
import com.bytedance.android.live.impl.utils.LimitSizeQueue;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RealtimeSequenceFilter implements InterfaceC912790Zkg {
    public static final Lazy A;
    public static final RealtimeSequenceFilter a = new RealtimeSequenceFilter();
    public static final LivePostClientSequenceConfig b;
    public static final int c;
    public static final LimitSizeQueue<JSONObject> d;
    public static final ConcurrentLinkedQueue<Pair<Long, Integer>> e;
    public static final ConcurrentLinkedQueue<Pair<Long, Integer>> f;
    public static final ConcurrentLinkedQueue<Pair<Long, Integer>> g;
    public static final boolean h;
    public static final boolean i;
    public static final Map<String, String> j;
    public static final Map<String, Boolean> k;
    public static final Set<Pair<Long, Long>> l;

    /* renamed from: m, reason: collision with root package name */
    public static int f5801m;
    public static int n;
    public static final boolean o;
    public static final boolean p;
    public static final boolean q;
    public static final int r;
    public static final Map<String, String> s;

    /* renamed from: t, reason: collision with root package name */
    public static final List<String> f5802t;
    public static final List<String> u;
    public static final Map<String, JSONObject> v;
    public static final Map<String, String> w;
    public static final boolean x;
    public static final Lazy y;
    public static final Lazy z;

    public static void LIZLLL() {
        if (e.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long limitTimeInSec = b.getLimitTimeInSec() * 1000;
        while (true) {
            ConcurrentLinkedQueue<Pair<Long, Integer>> concurrentLinkedQueue = e;
            if (!(!concurrentLinkedQueue.isEmpty()) || jCurrentTimeMillis - concurrentLinkedQueue.peek().getFirst().longValue() <= limitTimeInSec) {
                break;
            } else {
                concurrentLinkedQueue.poll();
            }
        }
        while (true) {
            ConcurrentLinkedQueue<Pair<Long, Integer>> concurrentLinkedQueue2 = g;
            if (!(!concurrentLinkedQueue2.isEmpty()) || jCurrentTimeMillis - concurrentLinkedQueue2.peek().getFirst().longValue() <= limitTimeInSec) {
                break;
            } else {
                concurrentLinkedQueue2.poll();
            }
        }
        while (true) {
            ConcurrentLinkedQueue<Pair<Long, Integer>> concurrentLinkedQueue3 = f;
            if ((!concurrentLinkedQueue3.isEmpty()) && jCurrentTimeMillis - concurrentLinkedQueue3.peek().getFirst().longValue() > limitTimeInSec) {
                concurrentLinkedQueue3.poll();
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0116  */
    static {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.logfilter.RealtimeSequenceFilter.<clinit>():void");
    }

    public static String LIZIZ(String featureName) {
        String str;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Map<String, String> map = j;
        if (map.containsKey(featureName)) {
            String str2 = map.get(featureName);
            if (str2 == null) {
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            return str2;
        }
        Lazy lazy = A;
        if (!((Map) lazy.getValue()).containsKey(featureName) || (str = (String) ((Map) lazy.getValue()).get(featureName)) == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return str;
    }

    public static JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        Object objOpt;
        int javaHeapLeave;
        int nativeHeapLeave;
        int iIntValue;
        float fFloatValue;
        int iIntValue2;
        int iIntValue3;
        JSONObject jSONObject2 = new JSONObject();
        int iIntValue4 = 0;
        if (h) {
            String strLIZIZ = LIZIZ("processor");
            IService iServiceLJIIJ = ServiceManager.LJIIJ(IMiddleWarePerformanceManager.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            IMiddleWarePerformanceManager iMiddleWarePerformanceManager = (IMiddleWarePerformanceManager) iServiceLJIIJ;
            double d2 = 100;
            JSONObject jSONObjectPut = jSONObject2.put(strLIZIZ, (((int) (iMiddleWarePerformanceManager.getCpuRate() * d2)) * 1000) + ((int) (iMiddleWarePerformanceManager.getGpuUsed() * d2)));
            String strLIZIZ2 = LIZIZ("memory");
            IService iServiceLJIIJ2 = ServiceManager.LJIIJ(IMiddleWarePerformanceManager.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ2, "requireService(...)");
            IMiddleWarePerformanceManager iMiddleWarePerformanceManager2 = (IMiddleWarePerformanceManager) iServiceLJIIJ2;
            if (iMiddleWarePerformanceManager2.getJavaHeapSum() > iMiddleWarePerformanceManager2.getJavaHeapLeave() && iMiddleWarePerformanceManager2.getJavaHeapLeave() > 0) {
                javaHeapLeave = (int) ((iMiddleWarePerformanceManager2.getJavaHeapLeave() * 100) / iMiddleWarePerformanceManager2.getJavaHeapSum());
            } else {
                javaHeapLeave = 0;
            }
            if (iMiddleWarePerformanceManager2.getNativeHeapSum() > iMiddleWarePerformanceManager2.getNativeHeapLeave() && iMiddleWarePerformanceManager2.getNativeHeapLeave() > 0) {
                nativeHeapLeave = (int) ((iMiddleWarePerformanceManager2.getNativeHeapLeave() * 100) / iMiddleWarePerformanceManager2.getNativeHeapSum());
            } else {
                nativeHeapLeave = 0;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put(strLIZIZ2, (javaHeapLeave * 1000) + nativeHeapLeave);
            String strLIZIZ3 = LIZIZ("battery");
            IService iServiceLJIIJ3 = ServiceManager.LJIIJ(IMiddleWarePerformanceManager.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ3, "requireService(...)");
            IMiddleWarePerformanceManager iMiddleWarePerformanceManager3 = (IMiddleWarePerformanceManager) iServiceLJIIJ3;
            JSONObject jSONObjectPut3 = jSONObjectPut2.put(strLIZIZ3, (iMiddleWarePerformanceManager3.getBatteryChange() * 1000) + ((int) iMiddleWarePerformanceManager3.getBatteryCurrent()));
            String strLIZIZ4 = LIZIZ("temperature");
            IService iServiceLJIIJ4 = ServiceManager.LJIIJ(IMiddleWarePerformanceManager.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ4, "requireService(...)");
            JSONObject jSONObjectPut4 = jSONObjectPut3.put(strLIZIZ4, (int) ((IMiddleWarePerformanceManager) iServiceLJIIJ4).getTemperature());
            String strLIZIZ5 = LIZIZ("net_quality");
            IService iServiceLJIIJ5 = ServiceManager.LJIIJ(IMiddleWarePerformanceManager.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ5, "requireService(...)");
            JSONObject jSONObjectPut5 = jSONObjectPut4.put(strLIZIZ5, ((IMiddleWarePerformanceManager) iServiceLJIIJ5).getNetQuality());
            String strLIZIZ6 = LIZIZ("brightness");
            FeedFeatureManager feedFeatureManager = FeedFeatureManager.LIZ;
            Number numberLIZIZ = FeedFeatureManager.LIZIZ("common", "brightness_auto");
            if (numberLIZIZ != null) {
                iIntValue = numberLIZIZ.intValue();
            } else {
                iIntValue = 0;
            }
            Number numberLIZIZ2 = FeedFeatureManager.LIZIZ("common", "brightness_screen");
            if (numberLIZIZ2 != null) {
                fFloatValue = numberLIZIZ2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            int i2 = (int) (fFloatValue * 100);
            Number numberLIZIZ3 = FeedFeatureManager.LIZIZ("common", "brightness_env");
            if (numberLIZIZ3 != null) {
                iIntValue4 = numberLIZIZ3.intValue();
            }
            if (iIntValue4 > 2000) {
                iIntValue4 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put(strLIZIZ6, (iIntValue * 1000 * 1000) + (i2 * 1000) + ((iIntValue4 * 100) / Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            String strLIZIZ7 = LIZIZ("ohr");
            FeatureManager featureManager = FeatureManager.LIZ;
            if (featureManager.LJIIJJI("live_ohr_realtime_result")) {
                iIntValue2 = ((Number) featureManager.getFeature("live_ohr_realtime_result", 0)).intValue();
            } else {
                iIntValue2 = ((Number) featureManager.getFeature("solaria_features_cl_ai_ohr", 0)).intValue();
            }
            JSONObject jSONObjectPut7 = jSONObjectPut6.put(strLIZIZ7, iIntValue2);
            String strLIZIZ8 = LIZIZ("har");
            if (featureManager.LJIIJJI("live_har_status")) {
                iIntValue3 = ((Number) featureManager.getFeature("live_har_status", 0)).intValue();
            } else {
                iIntValue3 = ((Number) featureManager.getFeature("solaria_features_cl_ai_har", 0)).intValue();
            }
            jSONObjectPut7.put(strLIZIZ8, iIntValue3);
        }
        if (i) {
            JSONObject liveFeaturesFromSingleFeatureCenterService = C1606010rmm.LIZIZ.action().getLiveFeaturesFromSingleFeatureCenterService();
            for (String str : j.keySet()) {
                String str2 = j.get(str);
                if (liveFeaturesFromSingleFeatureCenterService != null) {
                    objOpt = liveFeaturesFromSingleFeatureCenterService.opt(str);
                } else {
                    objOpt = null;
                }
                jSONObject2.putOpt(str2, objOpt);
            }
            String strLIZIZ9 = LIZIZ("live_index_in_session");
            FeatureManager featureManager2 = FeatureManager.LIZ;
            jSONObject2.putOpt(strLIZIZ9, featureManager2.getFeature("live_index_in_session", 0));
            jSONObject2.putOpt(LIZIZ("refer_page"), featureManager2.getFeature("homepage_hot_refer_page", ""));
        }
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.putOpt(next, jSONObject.get(next));
            }
        }
        return jSONObject2;
    }

    public final void LJII(Map<String, String> map) throws JSONException, NumberFormatException {
        long jCurrentTimeMillis;
        InterfaceC1591810rPs roomDataContext;
        Room roomEb;
        int userCount;
        String str;
        String str2;
        LimitSizeQueue<JSONObject> limitSizeQueue = d;
        if (limitSizeQueue.isEmpty()) {
            boolean z2 = C08EE.LIZ;
            C08EE.LIZJ("LFM-RealtimeSequenceFilter", AFLambdaS320S0000000_22.get$arr$(351));
            return;
        }
        JSONObject jSONObject = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(limitSizeQueue);
        int iIntValue = 0;
        if (jSONObject != null) {
            long jOptLong = ((JSONObject) CollectionsKt___CollectionsKt.last(limitSizeQueue)).optLong(LIZIZ("show_ts"), System.currentTimeMillis());
            if (String.valueOf(jOptLong).length() <= 10) {
                jOptLong *= 1000;
            }
            String strLIZIZ = LIZIZ("watch_dur");
            if (map != null && (str2 = map.get("duration")) != null) {
                jCurrentTimeMillis = Long.parseLong(str2);
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - jOptLong;
            }
            jSONObject.put(strLIZIZ, jCurrentTimeMillis);
            LongSparseArray longSparseArray = (LongSparseArray) FeatureManager.LIZ.getFeature("live_room_type", new LongSparseArray());
            if (map != null && (str = map.get("room_id")) != null) {
                String strLIZIZ2 = LIZIZ("room_tags");
                Object obj = longSparseArray.get(Long.parseLong(str));
                if (obj == null) {
                    obj = "";
                }
                jSONObject.put(strLIZIZ2, obj);
            }
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (roomEb = roomDataContext.Eb()) != null && (userCount = roomEb.getUserCount()) > 0) {
                jSONObject.put(LIZIZ("user_count_in_cur_room"), userCount);
            }
        }
        synchronized (this) {
            LIZLLL();
            JSONObject jSONObject2 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(limitSizeQueue);
            if (jSONObject2 != null) {
                String strLIZIZ3 = LIZIZ("like_cnt");
                Iterator<Pair<Long, Integer>> it = e.iterator();
                int iIntValue2 = 0;
                while (it.hasNext()) {
                    iIntValue2 += it.next().getSecond().intValue();
                }
                JSONObject jSONObjectPut = jSONObject2.put(strLIZIZ3, iIntValue2);
                if (jSONObjectPut != null) {
                    String strLIZIZ4 = LIZIZ("message_cnt");
                    Iterator<Pair<Long, Integer>> it2 = f.iterator();
                    int iIntValue3 = 0;
                    while (it2.hasNext()) {
                        iIntValue3 += it2.next().getSecond().intValue();
                    }
                    JSONObject jSONObjectPut2 = jSONObjectPut.put(strLIZIZ4, iIntValue3);
                    if (jSONObjectPut2 != null) {
                        String strLIZIZ5 = LIZIZ("send_gift_cnt");
                        Iterator<Pair<Long, Integer>> it3 = g.iterator();
                        while (it3.hasNext()) {
                            iIntValue += it3.next().getSecond().intValue();
                        }
                        jSONObjectPut2.put(strLIZIZ5, iIntValue);
                    }
                }
            }
        }
    }

    public final void LJI(String str, Map<String, String> map) {
        if (x) {
            MiddlewareLiveLogger.inst().sendLogTotallyAsync("livesdk_realtime_sequence_report", map, C274780Aj3.class);
        } else {
            MiddlewareLiveLogger.inst().sendLog("livesdk_realtime_sequence_report", map, C274780Aj3.class);
        }
    }

    public static JSONArray LJFF(JSONArray jSONArray, Object obj) {
        boolean z2;
        if (r <= 0) {
            return new JSONArray();
        }
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        int i2 = c;
        int i3 = 0;
        if (length >= i2) {
            i3 = (length - i2) + 1;
            z2 = false;
        } else {
            z2 = false;
        }
        while (i3 < length) {
            Object objOpt = jSONArray.opt(i3);
            if (objOpt != null) {
                jSONArray2.put(objOpt);
                if ((obj instanceof JSONObject) && (objOpt instanceof JSONObject)) {
                    JSONObject jSONObject = (JSONObject) obj;
                    JSONObject jSONObject2 = (JSONObject) objOpt;
                    if (Intrinsics.areEqual(jSONObject.opt(LIZIZ("room_id")).toString(), jSONObject2.opt(LIZIZ("room_id")).toString()) && Intrinsics.areEqual(jSONObject.opt(LIZIZ("show_ts")).toString(), jSONObject2.opt(LIZIZ("show_ts")).toString())) {
                        z2 = true;
                    }
                }
            }
            i3++;
        }
        if (!z2 && obj != null) {
            jSONArray2.put(obj);
        }
        return jSONArray2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0158, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04a4 A[PHI: r0
      0x04a4: PHI (r0v18 ??) = (r0v17 ??), (r0v68 ??) binds: [B:114:0x0330, B:117:0x033a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v171 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.bytedance.android.live.impl.logfilter.RealtimeSequenceFilter] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(int r28, org.json.JSONObject r29) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.logfilter.RealtimeSequenceFilter.LIZJ(int, org.json.JSONObject):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC912790Zkg
    public void onEvent(String eventName, Map<String, String> params) throws JSONException, NumberFormatException {
        Object feature;
        String string;
        Integer intOrNull;
        InterfaceC1591810rPs roomDataContext;
        Room roomEb;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        Integer intOrNull2;
        JSONObject jSONObject8;
        int iIntValue;
        int iIntValue2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        JSONObject jSONObject9;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        int iIntValue3 = 0;
        switch (eventName.hashCode()) {
            case -1122536402:
                if (!eventName.equals("livesdk_share") || (jSONObject = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) == null) {
                    return;
                }
                jSONObject.put(LIZIZ("is_share"), 1);
                return;
            case -1115849514:
                if (!eventName.equals("livesdk_live_duration")) {
                    return;
                }
                String str = params.get("live_recommend_info");
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    try {
                        JSONObject jSONObject10 = new JSONObject(str);
                        for (String str2 : f5802t) {
                            Object objOpt = jSONObject10.opt(str2);
                            if (objOpt != null && (jSONObject2 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) != null) {
                                jSONObject2.put(LIZIZ(str2), objOpt);
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.im.log13.rea26", "wrarec2i", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                LJII(params);
                boolean z2 = C08EE.LIZ;
                C08EE.LIZJ("LFM-RealtimeSequenceFilter", AFLambdaS320S0000000_22.get$arr$(346));
                return;
            case -1103263308:
                if (!eventName.equals("livesdk_dislike") || (jSONObject3 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) == null) {
                    return;
                }
                jSONObject3.put(LIZIZ("dislike"), 1);
                return;
            case -804282046:
                if (!eventName.equals("livesdk_follow") || (jSONObject4 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) == null) {
                    return;
                }
                jSONObject4.put(LIZIZ("follow"), 1);
                return;
            case -773966155:
                if (!eventName.equals("livesdk_live_leave")) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                String str3 = params.get("enter_from_merge");
                if (str3 == null) {
                    str3 = "";
                }
                sb.append(str3);
                sb.append('-');
                String str4 = params.get("enter_method");
                if (str4 == null) {
                    str4 = "";
                }
                sb.append(str4);
                w.remove(StringBuilderCache.release(sb));
                return;
            case -505186085:
                if (!eventName.equals("livesdk_unfollow") || (jSONObject5 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) == null) {
                    return;
                }
                jSONObject5.put(LIZIZ("follow"), 3);
                return;
            case 21313630:
                if (!eventName.equals("livesdk_audience_live_message") || (jSONObject6 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) == null) {
                    return;
                }
                jSONObject6.put(LIZIZ("audience_message_cnt"), jSONObject6.optInt("audience_message_cnt", 0) + 1);
                return;
            case 228634976:
                if (!eventName.equals("livesdk_enter_room_duration")) {
                    return;
                }
                break;
            case 516631638:
                if (!eventName.equals("livesdk_send_gift") || (jSONObject7 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) == null) {
                    return;
                }
                JSONObject jSONObjectPut = jSONObject7.put(LIZIZ("audience_send_gift_cnt"), jSONObject7.optInt("audience_send_gift_cnt", 0) + 1);
                String strLIZIZ = LIZIZ("audience_send_gift_money_cnt");
                int iOptInt = jSONObject7.optInt("audience_send_gift_money_cnt", 0);
                String str5 = params.get("money");
                if (str5 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str5)) != null) {
                    iIntValue3 = intOrNull2.intValue();
                }
                jSONObjectPut.put(strLIZIZ, iOptInt + iIntValue3);
                return;
            case 1059589542:
                if (!eventName.equals("livesdk_live_user_report") || (jSONObject8 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) == null) {
                    return;
                }
                jSONObject8.put(LIZIZ("report"), 1);
                return;
            case 1499179894:
                if (!eventName.equals("livesdk_live_play")) {
                    return;
                }
                break;
            case 1881558686:
                if (!eventName.equals("livesdk_screen_message_show_summary")) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (this) {
                    ConcurrentLinkedQueue<Pair<Long, Integer>> concurrentLinkedQueue = e;
                    Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                    String str6 = params.get("like_pv");
                    if (str6 != null && (intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(str6)) != null) {
                        iIntValue = intOrNull5.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    concurrentLinkedQueue.offer(TuplesKt.to(lValueOf, Integer.valueOf(iIntValue)));
                    ConcurrentLinkedQueue<Pair<Long, Integer>> concurrentLinkedQueue2 = f;
                    Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
                    String str7 = params.get("comment_pv");
                    if (str7 != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str7)) != null) {
                        iIntValue2 = intOrNull4.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    concurrentLinkedQueue2.offer(TuplesKt.to(lValueOf2, Integer.valueOf(iIntValue2)));
                    ConcurrentLinkedQueue<Pair<Long, Integer>> concurrentLinkedQueue3 = g;
                    Long lValueOf3 = Long.valueOf(jCurrentTimeMillis);
                    String str8 = params.get("gift_message_pv");
                    if (str8 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str8)) != null) {
                        iIntValue3 = intOrNull3.intValue();
                    }
                    concurrentLinkedQueue3.offer(TuplesKt.to(lValueOf3, Integer.valueOf(iIntValue3)));
                }
                LJII(null);
                boolean z3 = C08EE.LIZ;
                C08EE.LIZJ("LFM-RealtimeSequenceFilter", AFLambdaS320S0000000_22.get$arr$(349));
                return;
            case 2041791848:
                if (!eventName.equals("livesdk_like") || (jSONObject9 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(d)) == null) {
                    return;
                }
                jSONObject9.put(LIZIZ("audience_like_cnt"), jSONObject9.optInt(LIZIZ("audience_like_cnt"), 0) + 1);
                return;
            default:
                return;
        }
        if ((!Intrinsics.areEqual(eventName, "livesdk_live_play") || !o) && (!Intrinsics.areEqual(eventName, "livesdk_enter_room_duration") || o)) {
            return;
        }
        Map<String, String> map = s;
        String str9 = params.get("room_id");
        if (str9 == null) {
            str9 = "";
        }
        String str10 = params.get("anchor_id");
        if (str10 == null) {
            str10 = "";
        }
        map.put(str9, str10);
        synchronized (this) {
            ConcurrentLinkedQueue<Pair<Long, Integer>> concurrentLinkedQueue4 = e;
            if (true ^ concurrentLinkedQueue4.isEmpty()) {
                concurrentLinkedQueue4.clear();
                g.clear();
                f.clear();
            }
        }
        boolean z4 = C08EE.LIZ;
        C08EE.LIZJ("LFM-RealtimeSequenceFilter", AFLambdaS320S0000000_22.get$arr$(347));
        LimitSizeQueue<JSONObject> limitSizeQueue = d;
        long jLongValue = 0;
        JSONObject jSONObjectPut2 = new JSONObject().put(LIZIZ("room_id"), "").put(LIZIZ("anchor_id"), "").put(LIZIZ("enter_anchor_id"), "").put(LIZIZ("channel_id"), "").put(LIZIZ("room_type"), 0).put(LIZIZ("room_tags"), "").put(LIZIZ("show_ts"), System.currentTimeMillis()).put(LIZIZ("user_count_in_cur_room"), 0).put(LIZIZ("like_cnt"), 0).put(LIZIZ("message_cnt"), 0).put(LIZIZ("send_gift_cnt"), 0).put(LIZIZ("watch_dur"), 0L).put(LIZIZ("preview_watch_dur"), 0L).put(LIZIZ("audience_like_cnt"), 0).put(LIZIZ("audience_message_cnt"), 0).put(LIZIZ("audience_send_gift_cnt"), 0).put(LIZIZ("follow"), 0).put(LIZIZ("is_share"), 0).put(LIZIZ("dislike"), 0).put(LIZIZ("audience_send_gift_money_cnt"), 0).put(LIZIZ("report"), 0).put(LIZIZ("live_content_abslot0"), "").put(LIZIZ("live_content_abslot1"), "").put(LIZIZ("live_content_abslot2"), "").put(LIZIZ("live_content_cluster_500"), "").put(LIZIZ("live_content_cluster_2k"), "").put(LIZIZ("live_content_cluster_5w"), "").put(LIZIZ("live_content_his_cluster_5k"), "").put(LIZIZ("live_content_his_cluster_20w"), "");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        limitSizeQueue.add(jSONObjectPut2);
        Object obj = params.get("entrance_room_id");
        if (obj == null) {
            obj = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        String str11 = params.get("enter_from_merge");
        if (str11 == null) {
            str11 = "";
        }
        sb2.append(str11);
        sb2.append('-');
        String str12 = params.get("enter_method");
        if (str12 == null) {
            str12 = "";
        }
        sb2.append(str12);
        String strRelease = StringBuilderCache.release(sb2);
        Map<String, String> map2 = w;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        if (linkedHashMap.get(strRelease) == null) {
            map2.put(strRelease, obj);
        } else {
            obj = linkedHashMap.get(strRelease);
            if (obj == null) {
                obj = "";
            }
        }
        if (p) {
            feature = ((LinkedHashMap) map).get(obj);
            if (feature == null) {
                feature = "";
            }
        } else {
            feature = FeatureManager.LIZ.getFeature("enter_anchor_id", "");
        }
        JSONObject jSONObject11 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(limitSizeQueue);
        if (jSONObject11 != null) {
            String strLIZIZ2 = LIZIZ("room_id");
            String str13 = params.get("room_id");
            if (str13 == null) {
                str13 = "";
            }
            JSONObject jSONObjectPut3 = jSONObject11.put(strLIZIZ2, str13).put("enter_source", strRelease);
            String strLIZIZ3 = LIZIZ("anchor_id");
            String str14 = params.get("anchor_id");
            if (str14 == null) {
                str14 = "";
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put(strLIZIZ3, str14).put(LIZIZ("enter_anchor_id"), feature);
            String strLIZIZ4 = LIZIZ("room_type");
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (roomEb = roomDataContext.Eb()) == null || (string = Long.valueOf(roomEb.getLiveRoomMode()).toString()) == null) {
                string = "";
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put(strLIZIZ4, string).put(LIZIZ("show_ts"), System.currentTimeMillis());
            String strLIZIZ5 = LIZIZ("user_count_in_cur_room");
            FeatureManager featureManager = FeatureManager.LIZ;
            JSONObject jSONObjectPut6 = jSONObjectPut5.put(strLIZIZ5, ((Number) featureManager.getFeature("user_count_in_cur_room", 0)).intValue());
            String strLIZIZ6 = LIZIZ("preview_watch_dur");
            String str15 = (String) featureManager.getFeature("last_preview_duration", "0");
            str15.toString();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str15);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            }
            jSONObjectPut6.put(strLIZIZ6, jLongValue).put("entrance_room_id", obj);
            String str16 = params.get("is_fans");
            if (str16 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str16)) != null && intOrNull.intValue() != 0) {
                jSONObject11.put(LIZIZ("follow"), 2);
            }
        }
        C08EE.LIZJ("LFM-RealtimeSequenceFilter", AFLambdaS320S0000000_22.get$arr$(348));
    }

    public final void LJ(JSONArray jSONArray, int i2, JSONObject jSONObject) {
        if (b.getLogEnable()) {
            int length = jSONArray.length();
            f5801m++;
            LJI("livesdk_realtime_sequence_report", MapsKt__MapsKt.mapOf(TuplesKt.to("sequence_count", String.valueOf(length)), TuplesKt.to("request_count", String.valueOf(f5801m)), TuplesKt.to("report_type", String.valueOf(i2)), TuplesKt.to("seq_type", ProfileManager.VERSION)));
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                Pair<Long, Long> pair = TuplesKt.to(Long.valueOf(jSONObjectOptJSONObject.optLong(LIZIZ("room_id"), 0L)), Long.valueOf(jSONObjectOptJSONObject.optLong(LIZIZ("show_ts"), 0L)));
                if (!l.contains(pair)) {
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        if (StringsKt__StringNumberConversionsKt.toIntOrNull(next) == null) {
                            Object objOpt = jSONObjectOptJSONObject.opt(next);
                            if (objOpt != null) {
                                map.put(next, objOpt.toString());
                            }
                        } else {
                            Iterator it = ((Map) A.getValue()).entrySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    if (Intrinsics.areEqual(entry.getValue(), next)) {
                                        Object objOpt2 = jSONObjectOptJSONObject.opt(next);
                                        if (objOpt2 != null) {
                                            map.put(entry.getKey(), objOpt2.toString());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    map.put("room_order", String.valueOf(l.size()));
                    map.put("sequence_count", String.valueOf(length));
                    map.put("request_count", String.valueOf(f5801m));
                    map.put("report_type", String.valueOf(i2));
                    map.put("seq_type", ProfileManager.VERSION);
                    if (jSONObject != null) {
                        Iterator<String> itKeys2 = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            Object objOpt3 = jSONObject.opt(next2);
                            if (objOpt3 != null) {
                                Intrinsics.checkNotNull(next2);
                                map.put(next2, objOpt3.toString());
                            }
                        }
                    }
                    l.add(pair);
                    LJI("livesdk_realtime_sequence_report", map);
                }
            }
        }
    }
}
