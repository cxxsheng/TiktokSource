package com.bytedance.android.live.impl.logInterceptor;

import X.C08EE;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C274780Aj3;
import X.InterfaceC917830Zso;
import X.InterfaceC970603k5;
import android.text.TextUtils;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes16.dex */
public final class ShuffleSequenceInterceptor implements InterfaceC970603k5, InterfaceC917830Zso {
    public static final ShuffleSequenceInterceptor LIZ = new ShuffleSequenceInterceptor();
    public static final Map<Pair<String, String>, Map<String, Object>> LIZIZ = new HashMap();
    public static final Map<String, String> LIZJ = new HashMap();
    public static final Map<String, Integer> LIZLLL = new HashMap();
    public static final Map<String, Integer> LJ = new HashMap();
    public static final Map<String, Long> LJFF = new HashMap();
    public static final List<String> LJI;
    public static volatile Map<String, Long> LJII;
    public static final boolean LJIIIIZZ;
    public static final List<String> LJIIIZ;
    public static final Map<String, String> LJIIJ;
    public static final boolean LJIIJJI;

    public static boolean LJ() {
        return !((Boolean) FeatureManager.LIZ.getFeature("enter_inner_live_scene", Boolean.FALSE)).booleanValue();
    }

    public static Map LJII() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previewRoomId", ""), TuplesKt.to("liveAnchorId", ""), TuplesKt.to("livePreviewDuration", 0L), TuplesKt.to("liveFirstInnerDuration", 0L), TuplesKt.to("liveInnerDuration", 0L), TuplesKt.to("liveDislikeCnt", 0), TuplesKt.to("liveReportCnt", 0), TuplesKt.to("liveFollowCnt", 0), TuplesKt.to("giftDiamond", 0), TuplesKt.to("enterInnerFromPreview", Boolean.FALSE), TuplesKt.to("drawToNext", 0), TuplesKt.to("enterCurPreviewMs", 0L), TuplesKt.to("enterFromMerge", ""), TuplesKt.to("live_time_gap", 0L), TuplesKt.to("live_duration", 0L), TuplesKt.to("live_window_stay_duration", 0L), TuplesKt.to("live_show_time", 0L), TuplesKt.to("room_type", 0), TuplesKt.to("live_preview_enter_duration", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("live_preview_is_no_stream", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("live_inner_first_room_duration", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("live_inner_first_room_is_no_stream", GeckoXAdapter.INVALID_BUCKET_ID), TuplesKt.to("live_download_speed", GeckoXAdapter.INVALID_BUCKET_ID));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    static {
        /*
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor r0 = new com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor
            r0.<init>()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LIZ = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LIZIZ = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LIZJ = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LIZLLL = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LJ = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LJFF = r0
            com.bytedance.android.live.commonui.LIVE_SHUFFLE_SEQUENCE_CONFIG r0 = com.bytedance.android.live.commonui.LIVE_SHUFFLE_SEQUENCE_CONFIG.INSTANCE
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig r0 = (com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig) r0
            java.util.Map r0 = r0.getLiveRecommendInfosMap()
            if (r0 == 0) goto L75
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L45:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L45
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r4.put(r1, r0)
            goto L45
        L69:
            java.util.Set r0 = r4.keySet()
            if (r0 == 0) goto L75
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            if (r0 != 0) goto L79
        L75:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L79:
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LJI = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LJII = r0
            com.bytedance.android.live.commonui.LIVE_SHUFFLE_SEQUENCE_CONFIG r1 = com.bytedance.android.live.commonui.LIVE_SHUFFLE_SEQUENCE_CONFIG.INSTANCE
            java.lang.Object r0 = r1.getValue()
            com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig r0 = (com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig) r0
            boolean r0 = r0.getEnableFixLivePreviewTimeSum()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LJIIIIZZ = r0
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor r0 = com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LIZ
            r0.getClass()
            java.lang.Object r0 = r1.getValue()
            com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig r0 = (com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig) r0
            java.util.Map r0 = r0.getLiveFeatureMap()
            if (r0 == 0) goto Lde
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        Lae:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ld2
            java.lang.Object r2 = r3.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lae
            java.lang.Object r1 = r2.getKey()
            java.lang.Object r0 = r2.getValue()
            r4.put(r1, r0)
            goto Lae
        Ld2:
            java.util.Set r0 = r4.keySet()
            if (r0 == 0) goto Lde
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r0 != 0) goto Le3
        Lde:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        Le3:
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LJIIIZ = r0
            com.bytedance.android.live.commonui.LIVE_SHUFFLE_SEQUENCE_CONFIG r1 = com.bytedance.android.live.commonui.LIVE_SHUFFLE_SEQUENCE_CONFIG.INSTANCE
            java.lang.Object r0 = r1.getValue()
            com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig r0 = (com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig) r0
            java.util.Map r0 = r0.getLiveFeatureManagerFeaturesMap()
            if (r0 != 0) goto Lf7
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        Lf7:
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LJIIJ = r0
            java.lang.Object r0 = r1.getValue()
            com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig r0 = (com.bytedance.android.livesdkapi.model.LiveShuffleSequenceConfig) r0
            boolean r0 = r0.getDisableResetFeatureMap()
            com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.LJIIJJI = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor.<clinit>():void");
    }

    public static boolean LJFF(Map map) {
        if (map == null) {
            return false;
        }
        return ((HashMap) LIZIZ).keySet().contains(TuplesKt.to(String.valueOf(map.get("room_id")), String.valueOf(map.get("enter_from_merge"))));
    }

    @Override // X.InterfaceC970603k5
    public final Map<Object, Object> LIZIZ(String str) {
        String str2 = (String) FeatureManager.LIZ.getFeature("preview_enter_from_merge", "");
        Pair pair = TuplesKt.to(str, str2);
        boolean z = C08EE.LIZ;
        C08EE.LIZ("LFM-ShuffleSequenceInterceptor", new ALambdaS105S1000000_7(str, 51));
        if (CollectionsKt___CollectionsKt.contains(((HashMap) LIZIZ).keySet(), pair)) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jLIZLLL = LIZLLL(str, str2, false);
            for (String str3 : LJIIIZ) {
                if (!TextUtils.equals("live_preview_time_sum", str3)) {
                    Object objLIZJ = LIZJ(str2, str3, str, false);
                    if (objLIZJ != null) {
                        linkedHashMap.put(str3, objLIZJ);
                    }
                } else {
                    linkedHashMap.put("live_preview_time_sum", Long.valueOf(jLIZLLL));
                }
            }
            LJI(str2, jLIZLLL, str, "v1", linkedHashMap);
            boolean z2 = C08EE.LIZ;
            C08EE.LIZ("LFM-ShuffleSequenceInterceptor", new Function0<String>() { // from class: com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor$onGetFeatureSequence$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("shuffleSequence resultMap: ");
                    sb.append(linkedHashMap);
                    return StringBuilderCache.release(sb);
                }
            });
            if (!LJIIJJI) {
                ((HashMap) LIZIZ).remove(new Pair(str, str2));
                ((HashMap) LIZLLL).remove(str);
            }
            return linkedHashMap;
        }
        C08EE.LIZLLL("LFM-ShuffleSequenceInterceptor", AFLambdaS320S0000000_22.get$arr$(334));
        return null;
    }

    public static long LIZLLL(String str, String str2, boolean z) {
        long jCurrentTimeMillis;
        long jLongValue;
        Object obj;
        String string;
        Long longOrNull;
        Object obj2;
        String string2;
        Long longOrNull2;
        HashMap map = (HashMap) LIZIZ;
        long jLongValue2 = 0;
        if (!map.keySet().contains(new Pair(str, str2))) {
            return 0L;
        }
        Map map2 = (Map) map.get(new Pair(str, str2));
        if (map2 != null && (obj2 = map2.get("enterCurPreviewMs")) != null && (string2 = obj2.toString()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(string2)) != null) {
            jCurrentTimeMillis = longOrNull2.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        if (LJIIIIZZ && jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Map map3 = (Map) map.get(new Pair(str, str2));
        if (map3 != null && (obj = map3.get("livePreviewDuration")) != null && (string = obj.toString()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jCurrentTimeMillis2 + jLongValue;
        if (z) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            Long l = (Long) ((HashMap) LJII).get(str);
            if (l != null) {
                jLongValue2 = l.longValue();
            }
            if (jCurrentTimeMillis3 - jLongValue2 >= 500) {
                LJI(str2, j, str, "v2", null);
                ((HashMap) LJII).put(str, Long.valueOf(System.currentTimeMillis()));
            }
        }
        return j;
    }

    @Override // X.InterfaceC917830Zso
    public final Object LIZ(final String tab, final String itemName, final String str, String str2) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        final Object objLIZJ = LIZJ(tab, itemName, str, true);
        boolean z = C08EE.LIZ;
        C08EE.LIZ("LFM-ShuffleSequenceInterceptor", new Function0<String>() { // from class: com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor$getItemInfo$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getItemInfo: tab is ");
                sb.append(tab);
                sb.append(", itemName is ");
                sb.append(itemName);
                sb.append(", roomId is ");
                sb.append(str);
                sb.append(", result: ");
                sb.append(objLIZJ);
                return StringBuilderCache.release(sb);
            }
        });
        return objLIZJ;
    }

    public static Object LIZJ(final String str, final String str2, final String str3, final boolean z) {
        IHostAction iHostActionAction;
        String liveDownloadSpeed;
        Object obj;
        Object obj2;
        Object obj3;
        String string;
        Object obj4;
        Object obj5;
        String string2;
        Long longOrNull;
        boolean z2 = C08EE.LIZ;
        C08EE.LIZ("LFM-ShuffleSequenceInterceptor", new Function0<String>() { // from class: com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor$getFeature$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFeature:");
                sb.append(str);
                sb.append(", ");
                sb.append(str2);
                sb.append(", ");
                sb.append(str3);
                sb.append(", ");
                sb.append(z);
                return StringBuilderCache.release(sb);
            }
        });
        Pair pair = TuplesKt.to(str3, str);
        HashMap map = (HashMap) LIZIZ;
        Object obj6 = null;
        if (!map.containsKey(pair)) {
            return null;
        }
        if (Intrinsics.areEqual(str2, "live_preview_time_sum")) {
            return Long.valueOf(LIZLLL(str3, str, z));
        }
        long jLongValue = 0;
        if (!Intrinsics.areEqual(str2, "live_first_inner_time_sum") && !Intrinsics.areEqual(str2, "live_duration")) {
            if (Intrinsics.areEqual(str2, "live_inner_time_sum")) {
                Map map2 = (Map) map.get(pair);
                if (map2 != null) {
                    obj6 = map2.get("liveInnerDuration");
                }
                Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(String.valueOf(obj6));
                if (longOrNull2 != null) {
                    jLongValue = longOrNull2.longValue();
                }
                return Long.valueOf(jLongValue);
            }
            int iIntValue = 0;
            if (Intrinsics.areEqual(str2, "live_dislike")) {
                Map map3 = (Map) map.get(pair);
                if (map3 != null) {
                    obj6 = map3.get("liveDislikeCnt");
                }
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(obj6));
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                }
                return Integer.valueOf(iIntValue);
            }
            if (Intrinsics.areEqual(str2, "live_user_report")) {
                Map map4 = (Map) map.get(pair);
                if (map4 != null) {
                    obj6 = map4.get("liveReportCnt");
                }
                Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(obj6));
                if (intOrNull2 != null) {
                    iIntValue = intOrNull2.intValue();
                }
                return Integer.valueOf(iIntValue);
            }
            if (Intrinsics.areEqual(str2, "live_follow")) {
                Integer num = (Integer) ((HashMap) LIZLLL).get(str3);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            }
            if (Intrinsics.areEqual(str2, "live_gift_diamond")) {
                Map map5 = (Map) map.get(pair);
                if (map5 != null) {
                    obj6 = map5.get("giftDiamond");
                }
                Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(obj6));
                if (intOrNull3 != null) {
                    iIntValue = intOrNull3.intValue();
                }
                return Integer.valueOf(iIntValue);
            }
            if (Intrinsics.areEqual(str2, "live_draw_to_next")) {
                Map map6 = (Map) map.get(pair);
                if (map6 != null) {
                    obj6 = map6.get("drawToNext");
                }
                Integer intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(obj6));
                if (intOrNull4 != null) {
                    iIntValue = intOrNull4.intValue();
                }
                return Integer.valueOf(iIntValue);
            }
            if (Intrinsics.areEqual(str2, "live_window_stay_duration")) {
                return Long.valueOf(LIZLLL(str3, str, false));
            }
            if (Intrinsics.areEqual(str2, "live_show_time")) {
                Map map7 = (Map) map.get(pair);
                if (map7 != null) {
                    obj6 = map7.get("live_show_time");
                }
                Long longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(String.valueOf(obj6));
                if (longOrNull3 != null) {
                    jLongValue = longOrNull3.longValue();
                }
                return Long.valueOf(jLongValue);
            }
            if (Intrinsics.areEqual(str2, "live_time_gap")) {
                Long l = (Long) ((HashMap) LJFF).get(str3);
                if (l != null && (string2 = l.toString()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string2)) != null) {
                    jLongValue = longOrNull.longValue();
                }
                return Long.valueOf(jLongValue);
            }
            if (LJI.contains(str2)) {
                Map map8 = (Map) map.get(pair);
                if (map8 == null || (obj5 = map8.get(str2)) == null) {
                    return null;
                }
                return obj5.toString();
            }
            if (Intrinsics.areEqual(str2, "room_type")) {
                Map map9 = (Map) map.get(pair);
                if (map9 != null) {
                    obj6 = map9.get("room_type");
                }
                Integer intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(obj6));
                if (intOrNull5 != null) {
                    iIntValue = intOrNull5.intValue();
                }
                return Integer.valueOf(iIntValue);
            }
            Map<String, String> map10 = LJIIJ;
            if (map10.keySet().contains(str2)) {
                return FeatureManager.LIZ.LJI(false).get(map10.get(str2));
            }
            if (Intrinsics.areEqual(str2, "live_preview_enter_duration")) {
                Map map11 = (Map) map.get(pair);
                if (map11 != null && (obj4 = map11.get("live_preview_enter_duration")) != null) {
                    return obj4;
                }
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            if (Intrinsics.areEqual(str2, "live_preview_is_no_stream")) {
                Map map12 = (Map) map.get(pair);
                if (map12 != null && (obj3 = map12.get("live_preview_is_no_stream")) != null && (string = obj3.toString()) != null) {
                    return string;
                }
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            if (Intrinsics.areEqual(str2, "live_inner_first_room_duration")) {
                Map map13 = (Map) map.get(pair);
                if (map13 != null && (obj2 = map13.get("live_inner_first_room_duration")) != null) {
                    return obj2;
                }
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            if (Intrinsics.areEqual(str2, "live_inner_first_room_is_no_stream")) {
                Map map14 = (Map) map.get(pair);
                if (map14 != null && (obj = map14.get("live_inner_first_room_is_no_stream")) != null) {
                    return obj;
                }
                return GeckoXAdapter.INVALID_BUCKET_ID;
            }
            if (!Intrinsics.areEqual(str2, "live_download_speed")) {
                return null;
            }
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ != null && (iHostActionAction = c1486130ofQ.action()) != null && (liveDownloadSpeed = iHostActionAction.getLiveDownloadSpeed(str3)) != null) {
                return liveDownloadSpeed;
            }
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Map map15 = (Map) map.get(pair);
        if (map15 != null) {
            obj6 = map15.get("liveFirstInnerDuration");
        }
        Long longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(String.valueOf(obj6));
        if (longOrNull4 != null) {
            jLongValue = longOrNull4.longValue();
        }
        return Long.valueOf(jLongValue);
    }

    public static void LJI(String str, long j, String str2, String str3, Map map) {
        int iIntValue;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", str2), TuplesKt.to("enter_from", str));
        if (map != null) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                mapMutableMapOf.put(entry.getKey().toString(), entry.getValue().toString());
            }
        } else {
            for (String str4 : LJIIIZ) {
                if (!CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"live_preview_time_sum", "live_window_stay_duration"}).contains(str4)) {
                    Object objLIZJ = LIZJ(str, str4, str2, false);
                    if (objLIZJ != null) {
                        mapMutableMapOf.put(str4, objLIZJ.toString());
                    }
                } else {
                    mapMutableMapOf.put("live_preview_time_sum", String.valueOf(j));
                    mapMutableMapOf.put("live_window_stay_duration", String.valueOf(j));
                }
            }
            HashMap map2 = (HashMap) LJ;
            Integer num = (Integer) map2.get(str2);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i = iIntValue + 1;
            mapMutableMapOf.put("report_count", String.valueOf(i));
            map2.put(str2, Integer.valueOf(i));
        }
        mapMutableMapOf.put("report_type", str3);
        MiddlewareLiveLogger.inst().sendLog("livesdk_shuffle_sequence_report", mapMutableMapOf, C274780Aj3.class, IRoom.class);
    }
}
