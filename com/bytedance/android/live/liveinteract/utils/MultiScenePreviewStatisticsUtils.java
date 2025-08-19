package com.bytedance.android.live.liveinteract.utils;

import X.C0C3N;
import X.C0Q4C;
import X.C0Q6W;
import X.C625202Pf;
import X.C668970Q5s;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkbase.api.LoadDurationItemId;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.util.StatisticsItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class MultiScenePreviewStatisticsUtils implements IMultiScenePreviewStatistics {
    public final long LIZ;
    public final ArrayList<Integer> LIZIZ;
    public final Map<String, Long> LIZJ;
    public IRoom LIZLLL;
    public String LJ;
    public String LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public Boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final Map<String, BehaviorSubject<Long>> LJIILJJIL;
    public final List<BehaviorSubject<Long>> LJIILL;
    public final List<BehaviorSubject<Long>> LJIILLIIL;
    public final HashMap<String, StatisticsItem> LJIIZILJ;

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void startObservePlayModeElementLoadEnd(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics
    public final void onViewHolderUnSelected() {
        clearUploadUIData();
    }

    public MultiScenePreviewStatisticsUtils() {
        this(0L);
    }

    public static boolean LJI() {
        return ((Boolean) C0Q6W.LJJIII.getValue(null, C0Q6W.LIZ[25])).booleanValue();
    }

    public final boolean LJFF() {
        return ((Boolean) C0Q6W.LJJII.getValue(null, C0Q6W.LIZ[24])).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void clearUploadUIData() {
        if (!LJI()) {
            return;
        }
        Collection<StatisticsItem> collectionValues = this.LJIIZILJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((StatisticsItem) it.next()).getDiposable().clear();
        }
        Iterator<T> it2 = this.LJIILJJIL.values().iterator();
        while (it2.hasNext()) {
            ((BehaviorSubject) it2.next()).onNext(0L);
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics
    public final void LIZ() {
        IRoom iRoom;
        Map<String, Long> linkMap;
        Map<String, Long> linkMap2;
        Map<String, Long> linkMap3;
        String str;
        Map<String, Long> linkMap4;
        IRoom iRoom2;
        ILinkerDetail linkerDetail;
        if (LJI() && (iRoom = this.LIZLLL) != null && (linkMap = iRoom.getLinkMap()) != null && !linkMap.isEmpty()) {
            Iterator<Integer> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                IRoom iRoom3 = this.LIZLLL;
                if (iRoom3 != null && (linkMap2 = iRoom3.getLinkMap()) != null && linkMap2.containsKey(String.valueOf(iIntValue))) {
                    BehaviorSubject<Long> behaviorSubject = this.LJIILJJIL.get("start");
                    if (behaviorSubject != null) {
                        behaviorSubject.onNext(Long.valueOf(System.currentTimeMillis()));
                    }
                    startObserveBaseElementLoadEnd("link_mic");
                    this.LJIIJJI = true;
                    IRoom iRoom4 = this.LIZLLL;
                    if (iRoom4 != null && (linkMap3 = iRoom4.getLinkMap()) != null && linkMap3.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                        IRoom iRoom5 = this.LIZLLL;
                        if (iRoom5 != null && (linkMap4 = iRoom5.getLinkMap()) != null && linkMap4.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID) && (iRoom2 = this.LIZLLL) != null && (linkerDetail = iRoom2.getLinkerDetail()) != null && linkerDetail.getUiLayout() == 61) {
                            str = "chorus";
                        } else {
                            str = "ktv";
                        }
                        startObserveKtvElementLoadEnd(str);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final long checkDurationValid(long j) {
        return IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, j);
    }

    public final long LIZLLL(String subElement) {
        Long value;
        Intrinsics.checkNotNullParameter(subElement, "subElement");
        BehaviorSubject<Long> behaviorSubject = this.LJIILJJIL.get(subElement);
        if (behaviorSubject != null && (value = behaviorSubject.getValue()) != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final BehaviorSubject<Long> LJ(String subElement) {
        Intrinsics.checkNotNullParameter(subElement, "subElement");
        BehaviorSubject<Long> behaviorSubjectCreateDefault = this.LJIILJJIL.get(subElement);
        if (behaviorSubjectCreateDefault == null) {
            behaviorSubjectCreateDefault = BehaviorSubject.createDefault(0L);
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        }
        return behaviorSubjectCreateDefault;
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void startObserveBaseElementLoadEnd(String type) {
        List<BehaviorSubject<Long>> concernList;
        Intrinsics.checkNotNullParameter(type, "type");
        StatisticsItem statisticsItem = this.LJIIZILJ.get(type);
        if (statisticsItem != null && (concernList = statisticsItem.getConcernList()) != null) {
            startObserveUIElementLoadEnd(type, concernList, (AnonymousClass1) new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.android.live.liveinteract.utils.MultiScenePreviewStatisticsUtils.startObserveBaseElementLoadEnd.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                    return MapsKt__MapsKt.emptyMap();
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void startObserveKtvElementLoadEnd(String type) {
        List<BehaviorSubject<Long>> concernList;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LJFF()) {
            return;
        }
        if (Intrinsics.areEqual(type, "chorus")) {
            recordSubElementShow("list_v2_time", -1L);
            recordSubElementShow("midi_load", -1L);
        }
        StatisticsItem statisticsItem = this.LJIIZILJ.get(type);
        if (statisticsItem != null && (concernList = statisticsItem.getConcernList()) != null) {
            startObserveUIElementLoadEnd(type, concernList, new ALambdaS846S0100000_15(this, 185));
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void handleDynamicViewLoadDuration(Object durationInfo) {
        C0Q4C c0q4c;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(durationInfo, "durationInfo");
        if ((durationInfo instanceof C0Q4C) && (c0q4c = (C0Q4C) durationInfo) != null) {
            if (KtExtFunsKt.parseLong(c0q4c.LIZJ()) > System.currentTimeMillis()) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = KtExtFunsKt.parseLong(c0q4c.LIZJ());
            }
            String strLIZ = c0q4c.LIZ();
            if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.CHORUS_EMPTY_SEAT_LIST.getValue())) {
                recordSubElementShow("empty_seat_load", jCurrentTimeMillis);
                return;
            }
            if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.CHORUS_GUEST_SEAT_LIST.getValue())) {
                recordSubElementShow("guest_seat_load", jCurrentTimeMillis);
                return;
            }
            if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.TEAM_FIGHT_SCORE_BAR.getValue())) {
                return;
            }
            if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.HYBRIYD_MAIN_DID_MOUNT.getValue())) {
                recordSubElementShow("hybriyd_main_did_mount", jCurrentTimeMillis);
                return;
            }
            if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.HYBRIYD_RENDER_DID_MOUNT.getValue())) {
                recordSubElementShow("hybriyd_render_did_mount", jCurrentTimeMillis);
                return;
            }
            if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.RENDER_LYNX_EMPTY_SEAT_LIST.getValue())) {
                recordSubElementShow("lynx_empty_seat_list", jCurrentTimeMillis);
                return;
            }
            if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.RENDER_LYNX_GUEST_SEAT_LIST.getValue())) {
                recordSubElementShow("lynx_guest_seat_list", jCurrentTimeMillis);
                return;
            }
            if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.RENDER_LYNX_SETUP_DRAW_END.getValue())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setup_draw_end_duration: ");
                sb.append(jCurrentTimeMillis);
                ALogger.e("livesdk_audience_preview_loading_statistics", StringBuilderCache.release(sb));
                return;
            }
            if (!Intrinsics.areEqual(strLIZ, LoadDurationItemId.RENDER_LYNX_UPDATE_DRAW_END.getValue())) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update_draw_end_duration: ");
            sb2.append(jCurrentTimeMillis);
            ALogger.e("livesdk_audience_preview_loading_statistics", StringBuilderCache.release(sb2));
        }
    }

    public MultiScenePreviewStatisticsUtils(long j) {
        this.LIZ = j;
        this.LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(9, 5, 12, 16, 8);
        this.LIZJ = new LinkedHashMap();
        this.LJII = 1;
        this.LJIILJJIL = MapsKt__MapsKt.mapOf(TuplesKt.to("bind", BehaviorSubject.createDefault(0L)), TuplesKt.to("start", BehaviorSubject.createDefault(0L)), TuplesKt.to("first_sei_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("feed_view_selected", BehaviorSubject.createDefault(0L)), TuplesKt.to("feed_view_loaded", BehaviorSubject.createDefault(0L)), TuplesKt.to("player_first_frame", BehaviorSubject.createDefault(0L)), TuplesKt.to("background_Load", BehaviorSubject.createDefault(0L)), TuplesKt.to("empty_seat_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("guest_seat_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("list_v2_time", BehaviorSubject.createDefault(0L)), TuplesKt.to("hybriyd_main_did_mount", BehaviorSubject.createDefault(0L)), TuplesKt.to("hybriyd_render_did_mount", BehaviorSubject.createDefault(0L)), TuplesKt.to("lynx_empty_seat_list", BehaviorSubject.createDefault(0L)), TuplesKt.to("lynx_guest_seat_list", BehaviorSubject.createDefault(0L)), TuplesKt.to("lynx_receive_linkmic_info", BehaviorSubject.createDefault(0L)), TuplesKt.to("midi_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("mv_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("lyric_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("container_load", BehaviorSubject.createDefault(0L)));
        this.LJIILL = CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJ("start"), LJ("first_sei_load"), LJ("feed_view_selected"), LJ("feed_view_loaded"), LJ("player_first_frame"), LJ("background_Load"), LJ("list_v2_time"), LJ("lynx_empty_seat_list"), LJ("lynx_guest_seat_list")});
        List<BehaviorSubject<Long>> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJ("start"), LJ("first_sei_load"), LJ("feed_view_loaded"), LJ("player_first_frame"), LJ("background_Load"), LJ("list_v2_time"), LJ("guest_seat_load")});
        this.LJIILLIIL = listListOf;
        HashMap<String, StatisticsItem> map = new HashMap<>();
        map.putAll(MapsKt__MapsKt.mapOf(TuplesKt.to("link_mic", new StatisticsItem("link_mic", listListOf, new CompositeDisposable())), TuplesKt.to("ktv", new StatisticsItem("ktv", CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJ("start"), LJ("guest_seat_load"), LJ("midi_load"), LJ("mv_load"), LJ("lyric_load"), LJ("container_load")}), new CompositeDisposable())), TuplesKt.to("chorus", new StatisticsItem("chorus", CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJ("start"), LJ("empty_seat_load"), LJ("guest_seat_load"), LJ("background_Load"), LJ("midi_load"), LJ("lyric_load"), LJ("container_load")}), new CompositeDisposable()))));
        this.LJIIZILJ = map;
    }

    public static void LJII(IRoom iRoom, Map map) {
        String str;
        String functionType2;
        String functionType22;
        if (iRoom != null) {
            if (iRoom.isLiveTypeAudio()) {
                str = "voice_live";
            } else {
                str = "video_live";
            }
            map.put("live_type", str);
            ILinkerDetail linkerDetail = iRoom.getLinkerDetail();
            String str2 = "";
            if (linkerDetail == null || (functionType2 = linkerDetail.getFunctionType2()) == null) {
                functionType2 = "";
            }
            map.put("function_type", functionType2);
            ILinkerDetail linkerDetail2 = iRoom.getLinkerDetail();
            if (linkerDetail2 != null && (functionType22 = linkerDetail2.getFunctionType2()) != null) {
                str2 = functionType22;
            }
            map.put("function_type2", str2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void recordSubElementShow(String subElement, long j) {
        Intrinsics.checkNotNullParameter(subElement, "subElement");
        if (!LJFF() || LIZLLL(subElement) != 0) {
            return;
        }
        BehaviorSubject<Long> behaviorSubject = this.LJIILJJIL.get(subElement);
        if (behaviorSubject != null) {
            behaviorSubject.onNext(Long.valueOf(j));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordSubElementShow: subElement = ");
        sb.append(subElement);
        sb.append(" , use ");
        sb.append(LIZLLL(subElement) - LIZLLL("start"));
        sb.append("ms");
        ALogger.d("livesdk_audience_preview_loading_statistics", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics
    public final void LIZIZ(int i, int i2, int i3) {
        CompositeDisposable diposable;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        List<String> listLIZ = C0Q6W.LJJLIIIJJIZ().LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean zContains = listLIZ.contains(String.valueOf(i3));
        if (!Intrinsics.areEqual(this.LJIIJ, Boolean.valueOf(zContains))) {
            this.LJIIJ = Boolean.valueOf(zContains);
            if (zContains) {
                StatisticsItem statisticsItem = this.LJIIZILJ.get("link_mic");
                if (statisticsItem != null && (diposable = statisticsItem.getDiposable()) != null) {
                    diposable.clear();
                }
                this.LJIIZILJ.put("link_mic", new StatisticsItem("link_mic", this.LJIILL, new CompositeDisposable()));
                if (this.LJIIJJI) {
                    startObserveBaseElementLoadEnd("link_mic");
                    this.LJIIJJI = false;
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void startObserveUIElementLoadEnd(final String type, List<BehaviorSubject<Long>> subElementList, final Function0<? extends Map<String, String>> getExtraParamsAction) {
        final CompositeDisposable diposable;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subElementList, "subElementList");
        Intrinsics.checkNotNullParameter(getExtraParamsAction, "getExtraParamsAction");
        StatisticsItem statisticsItem = this.LJIIZILJ.get(type);
        if (statisticsItem != null && (diposable = statisticsItem.getDiposable()) != null) {
            diposable.clear();
            Disposable disposableSubscribe = Observable.combineLatest(subElementList, new AFunctionS448S0100000_15(new Function1<Object[], Unit>() { // from class: com.bytedance.android.live.liveinteract.utils.MultiScenePreviewStatisticsUtils$startObserveUIElementLoadEnd$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) {
                    Object[] args = objArr;
                    Intrinsics.checkNotNullParameter(args, "args");
                    final ArrayList arrayList = new ArrayList();
                    for (Object obj : args) {
                        if ((obj instanceof Long) && obj != null) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (((Number) it.next()).longValue() == 0) {
                                break;
                            }
                        }
                        this.this$0.uploadUILoadEnd(type, getExtraParamsAction, new Function0<Long>() { // from class: com.bytedance.android.live.liveinteract.utils.MultiScenePreviewStatisticsUtils$startObserveUIElementLoadEnd$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Long invoke() {
                                Iterator<T> it2 = arrayList.iterator();
                                if (it2.hasNext()) {
                                    Long lValueOf = Long.valueOf(((Number) it2.next()).longValue());
                                    while (it2.hasNext()) {
                                        Long lValueOf2 = Long.valueOf(((Number) it2.next()).longValue());
                                        if (lValueOf.compareTo(lValueOf2) < 0) {
                                            lValueOf = lValueOf2;
                                        }
                                    }
                                    return lValueOf;
                                }
                                throw new NoSuchElementException();
                            }
                        });
                        diposable.clear();
                    } else {
                        this.this$0.uploadUILoadEnd(type, getExtraParamsAction, new Function0<Long>() { // from class: com.bytedance.android.live.liveinteract.utils.MultiScenePreviewStatisticsUtils$startObserveUIElementLoadEnd$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Long invoke() {
                                Iterator<T> it2 = arrayList.iterator();
                                if (it2.hasNext()) {
                                    Long lValueOf = Long.valueOf(((Number) it2.next()).longValue());
                                    while (it2.hasNext()) {
                                        Long lValueOf2 = Long.valueOf(((Number) it2.next()).longValue());
                                        if (lValueOf.compareTo(lValueOf2) < 0) {
                                            lValueOf = lValueOf2;
                                        }
                                    }
                                    return lValueOf;
                                }
                                throw new NoSuchElementException();
                            }
                        });
                        diposable.clear();
                    }
                    return Unit.INSTANCE;
                }
            }, 3)).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(77), 126), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(78), 126));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, diposable);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void uploadUILoadEnd(String type, Function0<? extends Map<String, String>> getExtraParamsAction, Function0<Long> getMaxTimeAction) {
        long jLIZLLL;
        long jLIZLLL2;
        long jCheckDurationValid;
        long j;
        Object obj;
        Object obj2;
        String idString;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(getExtraParamsAction, "getExtraParamsAction");
        Intrinsics.checkNotNullParameter(getMaxTimeAction, "getMaxTimeAction");
        if (!LJI()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJII(this.LIZLLL, linkedHashMap);
        IRoom iRoom = this.LIZLLL;
        String str = "";
        if (iRoom != null) {
            linkedHashMap.put("room_id", String.valueOf(iRoom.getId()));
            IBaseUser owner = iRoom.getOwner();
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            linkedHashMap.put("anchor_id", idString);
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            if (currentUserIdStr == null) {
                currentUserIdStr = "";
            }
            linkedHashMap.put("current_user_id", currentUserIdStr);
        }
        linkedHashMap.put("sei_version", String.valueOf(this.LJII));
        linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(this.LJIIIIZZ));
        linkedHashMap.put("ui_layout", String.valueOf(this.LJIIIZ));
        long jCheckDurationValid2 = IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("feed_view_loaded") - LIZLLL("start"));
        if (LIZLLL("first_sei_load") - LIZLLL("feed_view_selected") > 0) {
            jLIZLLL = LIZLLL("first_sei_load") - LIZLLL("feed_view_selected");
        } else {
            jLIZLLL = 0;
        }
        long jCheckDurationValid3 = IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, jLIZLLL);
        if (LIZLLL("player_first_frame") - LIZLLL("feed_view_selected") > 0) {
            jLIZLLL2 = LIZLLL("player_first_frame") - LIZLLL("feed_view_selected");
        } else {
            jLIZLLL2 = 0;
        }
        long jCheckDurationValid4 = IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, jLIZLLL2);
        long jCheckDurationValid5 = IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("background_Load") - LIZLLL("start"));
        long jCheckDurationValid6 = IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("empty_seat_load") - LIZLLL("start"));
        long jCheckDurationValid7 = IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("list_v2_time") - LIZLLL("start"));
        long jCheckDurationValid8 = IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("guest_seat_load") - LIZLLL("start"));
        if (LIZLLL("bind") != 0) {
            jCheckDurationValid = IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("start") - LIZLLL("bind"));
        } else {
            jCheckDurationValid = -1;
        }
        boolean zIsLiveTypeAudio = false;
        Iterator it = CollectionsKt__CollectionsKt.arrayListOf(Long.valueOf(jCheckDurationValid2), Long.valueOf(jCheckDurationValid3), Long.valueOf(jCheckDurationValid4), Long.valueOf(jCheckDurationValid5), Long.valueOf(jCheckDurationValid6), Long.valueOf(jCheckDurationValid7), Long.valueOf(jCheckDurationValid8)).iterator();
        if (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            loop0: while (true) {
                j = jLongValue;
                while (it.hasNext()) {
                    jLongValue = ((Number) it.next()).longValue();
                    if (j < jLongValue) {
                        break;
                    }
                }
            }
            String strValueOf = String.valueOf(IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, getMaxTimeAction.invoke().longValue() - LIZLLL("start")));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预览流加载耗时：");
            sb.append(j);
            ToastUtil.showDebugToast(StringBuilderCache.release(sb));
            linkedHashMap.put("duration", strValueOf);
            linkedHashMap.put("bind_duration", String.valueOf(jCheckDurationValid));
            linkedHashMap.put("first_sei_load_duration", String.valueOf(jCheckDurationValid3));
            linkedHashMap.put("feed_view_load_duration", String.valueOf(jCheckDurationValid2));
            linkedHashMap.put("player_first_frame_duration", String.valueOf(jCheckDurationValid4));
            linkedHashMap.put("render_background_duration", String.valueOf(jCheckDurationValid5));
            linkedHashMap.put("render_cliped_background_duration", String.valueOf(jCheckDurationValid5));
            linkedHashMap.put("empty_seat_load_duration", String.valueOf(jCheckDurationValid6));
            linkedHashMap.put("first_user_list_duration", String.valueOf(jCheckDurationValid7));
            linkedHashMap.put("guest_seat_load_duration", String.valueOf(jCheckDurationValid8));
            linkedHashMap.put("hybriyd_main_did_mount", String.valueOf(IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("hybriyd_main_did_mount") - LIZLLL("start"))));
            linkedHashMap.put("hybriyd_render_did_mount", String.valueOf(IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("hybriyd_render_did_mount") - LIZLLL("start"))));
            linkedHashMap.put("lynx_empty_seat_list", String.valueOf(IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("lynx_empty_seat_list") - LIZLLL("start"))));
            linkedHashMap.put("lynx_guest_seat_list", String.valueOf(IMultiScenePreviewStatistics.DefaultImpls.checkDurationValid(this, LIZLLL("lynx_guest_seat_list") - LIZLLL("start"))));
            linkedHashMap.putAll(getExtraParamsAction.invoke());
            linkedHashMap.put("multi_link_mode_type", type);
            String str2 = this.LJ;
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_from_merge", str2);
            String str3 = this.LJFF;
            if (str3 != null) {
                str = str3;
            }
            linkedHashMap.put("enter_method", str);
            linkedHashMap.put("feed_type", String.valueOf(this.LJI));
            boolean zAreEqual = Intrinsics.areEqual(this.LJIIJ, Boolean.TRUE);
            String str4 = ProfileManager.VERSION;
            if (!zAreEqual) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_lynx", obj);
            linkedHashMap.put("ui_layout", String.valueOf(this.LJIIIZ));
            if (!this.LJIIL) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("root_widget_reuse", obj2);
            if (!this.LJIILIIL) {
                str4 = "0";
            }
            linkedHashMap.put("render_widget_reuse", str4);
            if (this.LJI == 5) {
                linkedHashMap.put("enter_from_merge", "search");
            }
            linkedHashMap.put("step", "talk_room_feed_view_ui_first_frame");
            if (((Number) C668970Q5s.h1.getValue(null, C668970Q5s.LIZ[344])).longValue() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("预览流首帧：\n ");
                sb2.append(linkedHashMap);
                ToastUtil.showDebugToast(StringBuilderCache.release(sb2));
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_preview_loading_duration", linkedHashMap, IRoom.class);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                C625202Pf.LIZ((String) entry.getKey(), entry.getValue(), jSONObject);
            }
            int i = this.LJIIIIZZ;
            C0C3N c0c3n = new C0C3N();
            c0c3n.LIZ = "ttlive_chat_room_business_logic_sampling";
            c0c3n.LIZIZ = "business_api_name";
            c0c3n.LIZJ = "talk_room_feed_view_ui_first_frame";
            c0c3n.LIZLLL = i;
            IRoom iRoom2 = this.LIZLLL;
            if (iRoom2 != null) {
                zIsLiveTypeAudio = iRoom2.isLiveTypeAudio();
            }
            c0c3n.LJ = zIsLiveTypeAudio;
            c0c3n.LJFF = jSONObject;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("extra=");
            sb3.append(jSONObject);
            ALogger.d("livesdk_audience_preview_loading_statistics", StringBuilderCache.release(sb3));
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).monitor(c0c3n);
            return;
        }
        throw new NoSuchElementException();
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics
    public final void LIZJ(IRoom iRoom, String str, String str2, int i, long j) {
        this.LIZLLL = iRoom;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = i;
        BehaviorSubject<Long> behaviorSubject = this.LJIILJJIL.get("bind");
        if (behaviorSubject != null) {
            behaviorSubject.onNext(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics
    public final void recordAudiencePreviewStayDuration(String viewName, IRoom iRoom, boolean z, int i, int i2, String str, String str2) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        if (!LJFF() || this.LIZJ.containsKey(viewName)) {
            return;
        }
        this.LIZJ.put(viewName, Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordAudiencePreviewStayDuration: ");
        sb.append(viewName);
        sb.append(" ;; cost == ");
        sb.append(System.currentTimeMillis() - this.LIZ);
        ALogger.d("livesdk_audience_preview_loading_statistics", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJII(iRoom, linkedHashMap);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_from_merge", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("enter_method", str2);
        linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.LIZ));
        if (z) {
            str3 = "click";
        } else {
            str3 = "slide";
        }
        linkedHashMap.put("leave_way", str3);
        if (i == 3 && i2 == 9) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        linkedHashMap.put("is_mv", str4);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_preview_stay_duration", linkedHashMap, IRoom.class);
    }
}
