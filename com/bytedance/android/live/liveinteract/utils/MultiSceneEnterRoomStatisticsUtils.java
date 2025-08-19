package com.bytedance.android.live.liveinteract.utils;

import X.C0CKT;
import X.C0Q4C;
import X.C0Q4F;
import X.C0Q6W;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C625202Pf;
import X.C936650aNA;
import X.InterfaceC1162204Zt;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.linkbase.api.LoadDurationItemId;
import com.bytedance.android.live.liveinteract.linkbase.api.LoadDurationItemType;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.android.livesdkapi.util.PlayModeStatisticsItem;
import com.bytedance.android.livesdkapi.util.StatisticsItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function5;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS85S1300000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class MultiSceneEnterRoomStatisticsUtils implements IMultiSceneCommonStatistics {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public int LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public final BehaviorSubject<Long> LIZLLL;
    public final BehaviorSubject<Long> LJ;
    public final BehaviorSubject<Long> LJFF;
    public boolean LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final Map<String, Long> LJIIJ;
    public final List<LinkedHashMap<String, Pair<String, String>>> LJIIJJI;
    public final Map<String, BehaviorSubject<Long>> LJIIL;
    public final List<BehaviorSubject<Long>> LJIILIIL;
    public final List<BehaviorSubject<Long>> LJIILJJIL;
    public final HashMap<String, StatisticsItem> LJIILL;
    public Disposable LJIILLIIL;

    public final long LJFF() {
        return LJI("start");
    }

    public final boolean LJIIIIZZ() {
        return ((Boolean) C0Q6W.LJIJI.getValue(null, C0Q6W.LIZ[17])).booleanValue();
    }

    public final void LJIIIZ() {
        Long value;
        if (LJIIIIZZ() && (value = this.LIZLLL.getValue()) != null) {
            long jLongValue = 0;
            if (value.longValue() == 0) {
                this.LIZLLL.onNext(Long.valueOf(System.currentTimeMillis()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recordPlayModePrefetchRequest: use ");
                Long value2 = this.LIZLLL.getValue();
                if (value2 != null) {
                    jLongValue = value2.longValue();
                }
                sb.append(jLongValue - LJI("start"));
                sb.append("ms");
                StringBuilderCache.release(sb);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void clearUploadUIData() {
        if (!LJIIIIZZ()) {
            return;
        }
        Collection<StatisticsItem> collectionValues = this.LJIILL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((StatisticsItem) it.next()).getDiposable().clear();
        }
        Iterator<T> it2 = this.LJIIL.values().iterator();
        while (it2.hasNext()) {
            ((BehaviorSubject) it2.next()).onNext(0L);
        }
        ((LinkedHashMap) this.LJIIJ).clear();
        Disposable disposable = this.LJIILLIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIIZZ = false;
        this.LJIIIZ = false;
        this.LIZLLL.onNext(0L);
        this.LJ.onNext(0L);
        this.LJFF.onNext(0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiSceneEnterRoomStatisticsUtils() {
        BehaviorSubject<Long> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(0L);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZLLL = behaviorSubjectCreateDefault;
        BehaviorSubject<Long> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(0L);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LJ = behaviorSubjectCreateDefault2;
        BehaviorSubject<Long> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(0L);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(...)");
        this.LJFF = behaviorSubjectCreateDefault3;
        this.LJIIJ = new LinkedHashMap();
        List<LinkedHashMap<String, Pair<String, String>>> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new LinkedHashMap[]{MapsKt__MapsKt.linkedMapOf(TuplesKt.to("p0_widget", new Pair("P0 Widget加载", "p0_widget")), TuplesKt.to("ui_container_mount_duration", new Pair("聊天室Widget加载", "widget_load")), TuplesKt.to("window_manager_load", new Pair("WindowManager加载", "window_manager_load")), TuplesKt.to("data_listener", new Pair("用户数据监听注册", "data_listener")), TuplesKt.to("hybriyd_main_did_constructor", new Pair("主容器Ready", "hybriyd_main_did_constructor")), TuplesKt.to("hybriyd_render_did_constructor", new Pair("渲染容器Ready", "hybriyd_render_did_constructor")), TuplesKt.to("hybriyd_main_did_mount", new Pair("主容器Start", "hybriyd_main_did_mount")), TuplesKt.to("hybriyd_render_did_mount", new Pair("渲染容器Start", "hybriyd_render_did_mount"))), MapsKt__MapsKt.linkedMapOf(TuplesKt.to("native_receive_ui_layout", new Pair("Native收到UILayout", "native_receive_ui_layout")), TuplesKt.to("native_send_ui_layout", new Pair("Native派发UILayout", "native_send_ui_layout")), TuplesKt.to("native_receive_layout_config", new Pair("Native布局信息计算完成", "native_receive_layout_config")), TuplesKt.to("first_user_list_duration", new Pair("Native收到嘉宾列表", "list_v2_time")), TuplesKt.to("data_center_receive_guest_list", new Pair("数据中心收到用户数据", "data_center_receive_guest_list"))), MapsKt__MapsKt.linkedMapOf(TuplesKt.to("jsb_receive_linkmic_info", new Pair("Lynx收到LinkMicInfo", "jsb_receive_linkmic_info")), TuplesKt.to("lynx_receive_linkmic_info", new Pair("Lynx麦位收到LinkMicInfo", "lynx_receive_linkmic_info")), TuplesKt.to("native_ready_send_layout_info", new Pair("Native准备派发布局信息", "native_ready_send_layout_info")), TuplesKt.to("native_send_layout_info", new Pair("Native派发布局信息", "native_send_layout_info")), TuplesKt.to("jsb_receive_layout_info", new Pair("Lynx收到布局信息", "jsb_receive_layout_info")), TuplesKt.to("lynx_receive_layout_info", new Pair("Lynx麦位收到布局信息", "lynx_receive_layout_info")), TuplesKt.to("lynx_empty_seat_list", new Pair("Lynx空麦位首帧", "lynx_empty_seat_list")), TuplesKt.to("native_ready_send_guest_list", new Pair("Native准备派发嘉宾列表", "native_ready_send_guest_list")), TuplesKt.to("native_send_guest_list", new Pair("Native派发嘉宾列表", "native_send_guest_list")), TuplesKt.to("lynx_listener_user_list_data", new Pair("Lynx开始监听嘉宾列表", "lynx_listener_user_list_data")), TuplesKt.to("jsb_receive_guest_list", new Pair("Lynx收到嘉宾列表", "jsb_receive_guest_list")), TuplesKt.to("lynx_receive_guest_list", new Pair("Lynx麦位收到嘉宾列表", "lynx_receive_guest_list")), TuplesKt.to("lynx_guest_seat_list", new Pair("Lynx有人麦位首帧", "lynx_guest_seat_list"))), MapsKt__MapsKt.linkedMapOf(TuplesKt.to("native_micseat_receive_layout_config", new Pair("Native麦位收到布局信息", "native_micseat_receive_layout_config")), TuplesKt.to("empty_seat_list_data", new Pair("Native收到空麦位列表", "empty_seat_list_data")), TuplesKt.to("empty_seat_render", new Pair("Native渲染空麦位", "empty_seat_render")), TuplesKt.to("native_micseat_receive_guest_list", new Pair("Native麦位收到嘉宾列表", "native_micseat_receive_guest_list")), TuplesKt.to("guest_seat_render", new Pair("Native渲染有人麦位", "guest_seat_render")))});
        this.LJIIJJI = listListOf;
        Map<String, BehaviorSubject<Long>> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("start", BehaviorSubject.createDefault(0L)), TuplesKt.to("widget_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("background_Load", BehaviorSubject.createDefault(0L)), TuplesKt.to("list_v2_time", BehaviorSubject.createDefault(0L)), TuplesKt.to("empty_seat_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("guest_seat_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("midi_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("mv_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("lyric_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("container_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("lynx_container_load_start", BehaviorSubject.createDefault(0L)), TuplesKt.to("lynx_container_load", BehaviorSubject.createDefault(0L)), TuplesKt.to("send_start_event", BehaviorSubject.createDefault(0L)), TuplesKt.to("playmode_start", BehaviorSubject.createDefault(0L)), TuplesKt.to("playmode_end", BehaviorSubject.createDefault(0L)));
        Iterator<T> it = listListOf.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((LinkedHashMap) it.next()).entrySet().iterator();
            while (it2.hasNext()) {
                Object key = ((Map.Entry) it2.next()).getKey();
                if (mapMutableMapOf.get(key) == null) {
                    BehaviorSubject behaviorSubjectCreateDefault4 = BehaviorSubject.createDefault(0L);
                    Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault4, "createDefault(...)");
                    mapMutableMapOf.put(key, behaviorSubjectCreateDefault4);
                }
            }
        }
        this.LJIIL = mapMutableMapOf;
        this.LJIILIIL = CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJII("start"), LJII("widget_load"), LJII("background_Load"), LJII("lynx_empty_seat_list"), LJII("lynx_listener_user_list_data"), LJII("jsb_receive_guest_list"), LJII("lynx_receive_guest_list"), LJII("lynx_guest_seat_list"), LJII("list_v2_time")});
        List<BehaviorSubject<Long>> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJII("start"), LJII("widget_load"), LJII("guest_seat_load"), LJII("background_Load"), LJII("hybriyd_main_did_mount"), LJII("hybriyd_render_did_mount"), LJII("guest_seat_render")});
        this.LJIILJJIL = listListOf2;
        HashMap<String, StatisticsItem> map = new HashMap<>();
        map.putAll(MapsKt__MapsKt.mapOf(TuplesKt.to("link_mic", new StatisticsItem("link_mic", listListOf2, new CompositeDisposable())), TuplesKt.to("ktv", new StatisticsItem("ktv", CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJII("start"), LJII("widget_load"), LJII("guest_seat_load"), LJII("midi_load"), LJII("mv_load"), LJII("lyric_load"), LJII("container_load")}), new CompositeDisposable())), TuplesKt.to("chorus", new StatisticsItem("chorus", CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJII("start"), LJII("widget_load"), LJII("empty_seat_load"), LJII("guest_seat_load"), LJII("background_Load"), LJII("midi_load"), LJII("lyric_load"), LJII("container_load")}), new CompositeDisposable())), TuplesKt.to("grouppk", new PlayModeStatisticsItem(7, "grouppk", CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJII("start"), LJII("guest_seat_load"), LJII("background_Load"), LJII("playmode_start"), LJII("playmode_end")}), new CompositeDisposable())), TuplesKt.to("room_grouppk", new PlayModeStatisticsItem(16, "room_grouppk", CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJII("start"), LJII("guest_seat_load"), LJII("background_Load"), LJII("playmode_start"), LJII("playmode_end")}), new CompositeDisposable())), TuplesKt.to("guest_battle", new PlayModeStatisticsItem(5, "guest_battle", CollectionsKt__CollectionsKt.listOf((Object[]) new BehaviorSubject[]{LJII("start"), LJII("guest_seat_load"), LJII("background_Load"), LJII("playmode_start"), LJII("playmode_end")}), new CompositeDisposable()))));
        this.LJIILL = map;
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final long checkDurationValid(long j) {
        return IMultiSceneCommonStatistics.DefaultImpls.checkDurationValid(this, j);
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void startObservePlayModeElementLoadEnd(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJIIIIZZ();
    }

    public final long LJI(String subElement) {
        Long value;
        Intrinsics.checkNotNullParameter(subElement, "subElement");
        BehaviorSubject<Long> behaviorSubject = this.LJIIL.get(subElement);
        if (behaviorSubject != null && (value = behaviorSubject.getValue()) != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final BehaviorSubject<Long> LJII(String subElement) {
        Intrinsics.checkNotNullParameter(subElement, "subElement");
        BehaviorSubject<Long> behaviorSubjectCreateDefault = this.LJIIL.get(subElement);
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
        StatisticsItem statisticsItem = this.LJIILL.get(type);
        if (statisticsItem != null && (concernList = statisticsItem.getConcernList()) != null) {
            startObserveUIElementLoadEnd(type, concernList, (AnonymousClass1) new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils.startObserveBaseElementLoadEnd.1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                    return MapsKt__MapsKt.emptyMap();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(Map<String, String> map) {
        for (Map.Entry entry : ((LinkedHashMap) this.LJIIJ).entrySet()) {
            map.put(entry.getKey(), String.valueOf(IMultiSceneCommonStatistics.DefaultImpls.checkDurationValid(this, ((Number) entry.getValue()).longValue() - LJI("start"))));
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void startObserveKtvElementLoadEnd(String type) {
        List<BehaviorSubject<Long>> concernList;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LJIIIIZZ()) {
            return;
        }
        if (Intrinsics.areEqual(type, "chorus")) {
            recordSubElementShow("midi_load", -1L);
        }
        StatisticsItem statisticsItem = this.LJIILL.get(type);
        if (statisticsItem != null && (concernList = statisticsItem.getConcernList()) != null) {
            startObserveUIElementLoadEnd(type, concernList, new ALambdaS846S0100000_15(this, 184));
        }
    }

    public static void LIZLLL(Map map) {
        InterfaceC1162204Zt<Map<String, String>> interfaceC1162204ZtGb;
        Map<String, String> value;
        ReadOnlyProperty readOnlyProperty = C0Q6W.LJIIIIZZ;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[7])).booleanValue() && (interfaceC1162204ZtGb = C309360Bxj.LJIIJ().Gb()) != null && (value = interfaceC1162204ZtGb.getValue()) != null) {
            for (Object obj : (List) C0Q6W.LJIILJJIL.getValue(null, kPropertyArr[12])) {
                String str = value.get(obj);
                if (str != null) {
                    map.put(obj, str);
                }
            }
        }
    }

    public final void LJIIJ(Long l) {
        Long value;
        long jCurrentTimeMillis;
        if (LJIIIIZZ() && (value = this.LJFF.getValue()) != null) {
            long jLongValue = 0;
            if (value.longValue() == 0) {
                BehaviorSubject<Long> behaviorSubject = this.LJFF;
                if (l != null) {
                    jCurrentTimeMillis = l.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                behaviorSubject.onNext(Long.valueOf(jCurrentTimeMillis));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recordPlayModeUIEndLoad: use ");
                Long value2 = this.LJFF.getValue();
                if (value2 != null) {
                    jLongValue = value2.longValue();
                }
                sb.append(jLongValue - LJI("start"));
                sb.append("ms");
                StringBuilderCache.release(sb);
            }
        }
    }

    public final void LJIIJJI(Long l) {
        Long value;
        long jCurrentTimeMillis;
        long jLongValue = 0;
        IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(this, "playmode_start", 0L, 2, null);
        if (LJIIIIZZ() && (value = this.LJ.getValue()) != null && value.longValue() == 0) {
            BehaviorSubject<Long> behaviorSubject = this.LJ;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            behaviorSubject.onNext(Long.valueOf(jCurrentTimeMillis));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordPlayModeUIStartLoad: use ");
            Long value2 = this.LJ.getValue();
            if (value2 != null) {
                jLongValue = value2.longValue();
            }
            sb.append(jLongValue - LJI("start"));
            sb.append("ms");
            StringBuilderCache.release(sb);
        }
    }

    public final void LJIILLIIL(int i) {
        List<BehaviorSubject<Long>> list;
        CompositeDisposable diposable;
        this.LJII = i;
        List<String> listLIZ = C0Q6W.LJJLIIIJJIZ().LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJI = listLIZ.contains(String.valueOf(i));
        StatisticsItem statisticsItem = this.LJIILL.get("link_mic");
        if (statisticsItem != null && (diposable = statisticsItem.getDiposable()) != null) {
            diposable.clear();
        }
        HashMap<String, StatisticsItem> map = this.LJIILL;
        if (this.LJI) {
            list = this.LJIILIIL;
        } else {
            list = this.LJIILJJIL;
        }
        map.put("link_mic", new StatisticsItem("link_mic", list, new CompositeDisposable()));
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void handleDynamicViewLoadDuration(Object durationInfo) {
        C0Q4C c0q4c;
        String strLIZ;
        Intrinsics.checkNotNullParameter(durationInfo, "durationInfo");
        if ((durationInfo instanceof C0Q4C) && (c0q4c = (C0Q4C) durationInfo) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (KtExtFunsKt.parseLong(c0q4c.LIZJ()) <= jCurrentTimeMillis) {
                jCurrentTimeMillis = KtExtFunsKt.parseLong(c0q4c.LIZJ());
            }
            if (c0q4c.LIZIZ() == LoadDurationItemType.LYNX_DYNAMIC_ITEM_TYPE.getValue() && (strLIZ = c0q4c.LIZ()) != null) {
                this.LJIIJ.put(strLIZ, Long.valueOf(jCurrentTimeMillis));
            }
            String strLIZ2 = c0q4c.LIZ();
            if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.CHORUS_EMPTY_SEAT_LIST.getValue())) {
                recordSubElementShow("empty_seat_load", jCurrentTimeMillis);
                return;
            }
            if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.CHORUS_GUEST_SEAT_LIST.getValue())) {
                recordSubElementShow("guest_seat_load", jCurrentTimeMillis);
                return;
            }
            if (!Intrinsics.areEqual(strLIZ2, LoadDurationItemId.TEAM_FIGHT_START_LOAD.getValue()) && !Intrinsics.areEqual(strLIZ2, LoadDurationItemId.ROOM_BATTLE_START_LOAD.getValue())) {
                if (!Intrinsics.areEqual(strLIZ2, LoadDurationItemId.TEAM_FIGHT_SCORE_BAR.getValue()) && !Intrinsics.areEqual(strLIZ2, LoadDurationItemId.TEAM_FIGHT_FOREGROUND.getValue())) {
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.HYBRIYD_MAIN_DID_CONSTRUCTOR.getValue())) {
                        recordSubElementShow("hybriyd_main_did_constructor", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.HYBRIYD_RENDER_DID_CONSTRUCTOR.getValue())) {
                        recordSubElementShow("hybriyd_render_did_constructor", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.HYBRIYD_MAIN_DID_MOUNT.getValue())) {
                        recordSubElementShow("hybriyd_main_did_mount", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.HYBRIYD_RENDER_DID_MOUNT.getValue())) {
                        recordSubElementShow("hybriyd_render_did_mount", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.JSB_RECEIVE_LINKMIC_INFO.getValue())) {
                        recordSubElementShow("jsb_receive_linkmic_info", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.JSB_RECEIVE_LAYOUT_INFO.getValue())) {
                        recordSubElementShow("jsb_receive_layout_info", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.JSB_RECEIVE_USER_LIST.getValue())) {
                        recordSubElementShow("jsb_receive_guest_list", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.LYNX_ERCEIVE_LINKMIC_INFO.getValue())) {
                        recordSubElementShow("lynx_receive_linkmic_info", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.LYNX_RECEIVE_LAYOUT_INFO.getValue())) {
                        recordSubElementShow("lynx_receive_layout_info", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.LYNX_RECEIVE_USER_LIST.getValue())) {
                        recordSubElementShow("lynx_receive_guest_list", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.RENDER_LYNX_EMPTY_SEAT_LIST.getValue())) {
                        recordSubElementShow("lynx_empty_seat_list", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.RENDER_LYNX_GUEST_SEAT_LIST.getValue())) {
                        recordSubElementShow("lynx_guest_seat_list", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.RENDER_LYNX_RECEIVE_FRAME_INFO.getValue())) {
                        recordSubElementShow("lynx_receive_frame_info", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.RENDER_LYNX_LISTENER_USER_LIST_DATA.getValue())) {
                        recordSubElementShow("lynx_listener_user_list_data", jCurrentTimeMillis);
                        return;
                    }
                    if (Intrinsics.areEqual(strLIZ2, LoadDurationItemId.RENDER_LYNX_SETUP_DRAW_END.getValue())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setup_draw_end_duration: ");
                        sb.append(jCurrentTimeMillis);
                        ALogger.e("livesdk_audience_loading_statistics", StringBuilderCache.release(sb));
                        return;
                    }
                    if (!Intrinsics.areEqual(strLIZ2, LoadDurationItemId.RENDER_LYNX_UPDATE_DRAW_END.getValue())) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update_draw_end_duration: ");
                    sb2.append(jCurrentTimeMillis);
                    ALogger.e("livesdk_audience_loading_statistics", StringBuilderCache.release(sb2));
                    return;
                }
                recordSubElementShow("playmode_end", jCurrentTimeMillis);
                LJIIJ(Long.valueOf(jCurrentTimeMillis));
                return;
            }
            LJIIJJI(Long.valueOf(jCurrentTimeMillis));
        }
    }

    public final void LJIILIIL(final int i, final boolean z) {
        if (!LJIIIIZZ()) {
            return;
        }
        Disposable disposable = this.LJIILLIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIILLIIL = Observable.combineLatest(LJII("start"), LJII("guest_seat_load"), LJII("background_Load"), this.LJ, this.LJFF, new Function5() { // from class: X.0Q4B
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0091  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0200  */
            @Override // io.reactivex.functions.Function5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r18, java.lang.Object r19, java.lang.Object r20, java.lang.Object r21, java.lang.Object r22) {
                /*
                    Method dump skipped, instructions count: 563
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0Q4B.apply(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(73), 125), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(74), 125));
    }

    public final void LJIILJJIL(final int i, final boolean z) {
        Object next;
        String type;
        StatisticsItem statisticsItem;
        List<BehaviorSubject<Long>> concernList;
        if (!LJIIIIZZ()) {
            return;
        }
        Collection<StatisticsItem> collectionValues = this.LJIILL.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                StatisticsItem statisticsItem2 = (StatisticsItem) next;
                if ((statisticsItem2 instanceof PlayModeStatisticsItem) && ((PlayModeStatisticsItem) statisticsItem2).getPlaymode() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        StatisticsItem statisticsItem3 = (StatisticsItem) next;
        if (statisticsItem3 != null && (type = statisticsItem3.getType()) != null && (statisticsItem = this.LJIILL.get(type)) != null && (concernList = statisticsItem.getConcernList()) != null) {
            startObserveUIElementLoadEnd(type, concernList, new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils$startObservePlayModeLoadEndNew$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                    Object obj;
                    Object obj2;
                    Object obj3;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils = this.this$0;
                    int i2 = i;
                    boolean z2 = z;
                    multiSceneEnterRoomStatisticsUtils.getClass();
                    String str = ProfileManager.VERSION;
                    if (!z2) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_prefetch", obj);
                    if (!LinkMicPlayMode.consumeEnterInfoConfig(i2).getFirst().booleanValue()) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_prefetch_ab", obj2);
                    Long value = multiSceneEnterRoomStatisticsUtils.LIZLLL.getValue();
                    long jLongValue = 0;
                    if (value == null || value.longValue() != 0) {
                        Long value2 = multiSceneEnterRoomStatisticsUtils.LIZLLL.getValue();
                        if (value2 != null) {
                            jLongValue = value2.longValue();
                        }
                        linkedHashMap.put("prefetch_request", String.valueOf(jLongValue - multiSceneEnterRoomStatisticsUtils.LJI("start")));
                    }
                    if (i2 == 7 || i2 == 16) {
                        linkedHashMap.put("is_dynamic", ProfileManager.VERSION);
                    }
                    linkedHashMap.put("lynx_container_load_duration", String.valueOf(IMultiSceneCommonStatistics.DefaultImpls.checkDurationValid(multiSceneEnterRoomStatisticsUtils, multiSceneEnterRoomStatisticsUtils.LJI("lynx_container_load") - multiSceneEnterRoomStatisticsUtils.LJI("start"))));
                    linkedHashMap.put("playmode_first_frame_duration", String.valueOf(IMultiSceneCommonStatistics.DefaultImpls.checkDurationValid(multiSceneEnterRoomStatisticsUtils, multiSceneEnterRoomStatisticsUtils.LJI("playmode_end") - multiSceneEnterRoomStatisticsUtils.LJI("start"))));
                    linkedHashMap.put("playmode_create_dynamic_widget_start_duration", String.valueOf(multiSceneEnterRoomStatisticsUtils.LJI("lynx_container_load_start") - multiSceneEnterRoomStatisticsUtils.LJI("start")));
                    linkedHashMap.put("playmode_create_dynamic_widget_end_duration", String.valueOf(multiSceneEnterRoomStatisticsUtils.LJI("lynx_container_load") - multiSceneEnterRoomStatisticsUtils.LJI("start")));
                    linkedHashMap.put("send_start_event", String.valueOf(multiSceneEnterRoomStatisticsUtils.LJI("send_start_event") - multiSceneEnterRoomStatisticsUtils.LJI("start")));
                    if (!multiSceneEnterRoomStatisticsUtils.LJIIIIZZ) {
                        obj3 = "0";
                    } else {
                        obj3 = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("root_widget_reuse", obj3);
                    if (!multiSceneEnterRoomStatisticsUtils.LJIIIZ) {
                        str = "0";
                    }
                    linkedHashMap.put("render_widget_reuse", str);
                    return linkedHashMap;
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void recordSubElementShow(String subElement, long j) {
        Intrinsics.checkNotNullParameter(subElement, "subElement");
        if (!LJIIIIZZ() || LJI(subElement) != 0) {
            return;
        }
        BehaviorSubject<Long> behaviorSubject = this.LJIIL.get(subElement);
        if (behaviorSubject != null) {
            behaviorSubject.onNext(Long.valueOf(j));
        }
        if (this.LJII != 24) {
            Intrinsics.areEqual(subElement, "guest_seat_load");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordSubElementShow: subElement = ");
        sb.append(subElement);
        sb.append(" , use ");
        sb.append(LJI(subElement) - LJI("start"));
        sb.append("ms");
        C0Q4F.LJ("livesdk_audience_loading_statistics", StringBuilderCache.release(sb));
    }

    public final void LJIIL(long j, int i, long j2) {
        if (!LJIIIIZZ()) {
            return;
        }
        clearUploadUIData();
        this.LIZ = i;
        BehaviorSubject<Long> behaviorSubject = this.LJIIL.get("start");
        if (behaviorSubject != null) {
            behaviorSubject.onNext(Long.valueOf(j));
        }
        if (j2 != 0) {
            this.LIZIZ = true;
            this.LIZJ = j2;
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    public final void startObserveUIElementLoadEnd(final String type, final List<BehaviorSubject<Long>> subElementList, final Function0<? extends Map<String, String>> getExtraParamsAction) {
        final CompositeDisposable diposable;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subElementList, "subElementList");
        Intrinsics.checkNotNullParameter(getExtraParamsAction, "getExtraParamsAction");
        StatisticsItem statisticsItem = this.LJIILL.get(type);
        if (statisticsItem != null && (diposable = statisticsItem.getDiposable()) != null) {
            diposable.clear();
            Disposable disposableSubscribe = Observable.combineLatest(subElementList, new AFunctionS448S0100000_15(new Function1<Object[], Unit>() { // from class: com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils$startObserveUIElementLoadEnd$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr) throws JSONException, NumberFormatException {
                    Object[] args = objArr;
                    Intrinsics.checkNotNullParameter(args, "args");
                    ArrayList arrayList = new ArrayList();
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
                        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils = this;
                        String str = type;
                        multiSceneEnterRoomStatisticsUtils.uploadUILoadEnd(str, getExtraParamsAction, new ALambdaS85S1300000_15(str, (String) arrayList, (List<Long>) subElementList, (List<BehaviorSubject<Long>>) multiSceneEnterRoomStatisticsUtils, (MultiSceneEnterRoomStatisticsUtils) 0));
                        diposable.clear();
                    } else {
                        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils2 = this;
                        String str2 = type;
                        multiSceneEnterRoomStatisticsUtils2.uploadUILoadEnd(str2, getExtraParamsAction, new ALambdaS85S1300000_15(str2, (String) arrayList, (List<Long>) subElementList, (List<BehaviorSubject<Long>>) multiSceneEnterRoomStatisticsUtils2, (MultiSceneEnterRoomStatisticsUtils) 0));
                        diposable.clear();
                    }
                    return Unit.INSTANCE;
                }
            }, 2)).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(75), 125), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(76), 125));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, diposable);
            }
        }
    }

    public static void LJIILL(MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils, Map map, LinkMonitorData linkMonitorData) {
        boolean z;
        Map<String, String> map2;
        Map<String, String> map3;
        multiSceneEnterRoomStatisticsUtils.getClass();
        if (((Boolean) C0Q6W.LJJIFFI.getValue(null, C0Q6W.LIZ[23])).booleanValue()) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                C625202Pf.LIZ((String) entry.getKey(), entry.getValue(), jSONObject);
            }
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter != null && (map3 = filter.getMap()) != null && map3.containsKey("enter_from_merge")) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String value = Mob.CC.getValue("enter_from_merge", filter);
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                C625202Pf.LIZ("enter_from_merge", value, jSONObject);
            }
            if (filter != null && (map2 = filter.getMap()) != null && map2.containsKey("enter_method")) {
                String value2 = Mob.CC.getValue("enter_method", filter);
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                C625202Pf.LIZ("enter_method", value2, jSONObject);
            }
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.EnterRoomStatistics, "enterRoom", 0, null, jSONObject, 88);
            C0CKT.LJIJJ(linkMonitorData, jSONObject, 0, null, false, 28);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0350, code lost:
    
        r4.put(r8.getKey(), r8.getValue());
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02dd  */
    @Override // com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uploadUILoadEnd(final java.lang.String r24, kotlin.jvm.functions.Function0<? extends java.util.Map<java.lang.String, java.lang.String>> r25, kotlin.jvm.functions.Function0<java.lang.Long> r26) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils.uploadUILoadEnd(java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }
}
