package com.bytedance.android.live.impl.logfilter;

import X.AbstractC918200ZtP;
import X.C1631590sS2;
import X.InterfaceC1591810rPs;
import X.InterfaceC912780Zkf;
import X.InterfaceC912790Zkg;
import X.RunnableC918180ZtN;
import X.RunnableC918210ZtQ;
import X.RunnableC918380Zth;
import X.RunnableC918410Ztk;
import X.RunnableC918430Ztm;
import X.RunnableC918440Ztn;
import Y.AConsumerS109S0100000_22;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.android.live.commonui.LIVE_AI_ASR_CONFIG;
import com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.TimeUtils;
import com.bytedance.android.live.impl.utils.json.JsonHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class UserFeatureInRoomFilter extends AbstractC918200ZtP implements InterfaceC912790Zkg, InterfaceC912780Zkf {
    public static int A;
    public static final Deque<Long> B;
    public static final Deque<Long> C;
    public static final Lazy C1;
    public static final Deque<Long> D;
    public static final Deque<Long> E;
    public static final Deque<Long> F;
    public static final Deque<Long> G;
    public static final Deque<Long> H;
    public static long H0;
    public static final Lazy H1;
    public static final Deque<Long> I;

    /* renamed from: J, reason: collision with root package name */
    public static final Deque<Long> f5803J;
    public static final Deque<Long> K;
    public static final Deque<Long> L;
    public static long L0;
    public static final Lazy L1;
    public static final Deque<Long> M;
    public static LongSparseArray<Integer> N;

    /* renamed from: O, reason: collision with root package name */
    public static LongSparseArray<Integer> f5804O;
    public static final Deque<Long> P;
    public static long P0;
    public static boolean Q;
    public static volatile long R;
    public static long S;
    public static int T;
    public static int U;
    public static final SparseArray<Long> V;
    public static long V0;
    public static final List<String> W;

    /* renamed from: X, reason: collision with root package name */
    public static final HashMap<Integer, String> f5805X;

    /* renamed from: Y, reason: collision with root package name */
    public static final HashMap<Integer, String> f5806Y;
    public static final List<String> Z;
    public static final UserFeatureInRoomFilter b;
    public static long b1;
    public static int c;
    public static final Deque<Long> d;
    public static final Deque<Long> e;
    public static long f;
    public static long g;
    public static long g1;
    public static int h;
    public static int i;
    public static int j;
    public static int k;
    public static int l;

    /* renamed from: m, reason: collision with root package name */
    public static int f5807m;
    public static int n;
    public static int o;
    public static int p;
    public static long p1;
    public static int q;
    public static int r;
    public static int s;

    /* renamed from: t, reason: collision with root package name */
    public static int f5808t;
    public static int u;
    public static Disposable u1;
    public static int v;
    public static final Lazy v1;
    public static int w;
    public static int x;
    public static final Lazy x1;
    public static int y;
    public static final Lazy y1;
    public static int z;

    @Override // X.AbstractC918200ZtP
    public final void LIZLLL(String event, String name) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:286:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x09b4  */
    @Override // X.InterfaceC912790Zkg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(java.lang.String r23, java.util.Map<java.lang.String, java.lang.String> r24) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.onEvent(java.lang.String, java.util.Map):void");
    }

    public final IKevaOrSpHelper LJII() {
        return (IKevaOrSpHelper) L1.getValue();
    }

    public final ILivePlayerClient LJI() {
        InterfaceC1591810rPs roomDataContext;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null) {
            return null;
        }
        return roomDataContext.sb();
    }

    public static void LJIIIIZZ() {
        FeatureManager featureManager = FeatureManager.LIZ;
        Integer numValueOf = Integer.valueOf(c);
        FeatureType featureType = FeatureType.DYNAMIC;
        featureManager.LJIILL("live_watch_count", numValueOf, featureType);
        g = 0L;
        featureManager.LJIILL("live_watch_duration", 0L, FeatureType.DYNAMIC);
        featureManager.LJIILL("live_watch_count_in_last_minute", 0, FeatureType.DYNAMIC);
        h = 0;
        featureManager.LJIILL("live_like_amount", 0, featureType);
        ((LinkedList) B).clear();
        featureManager.LJIILL("live_like_amount_in_last_minute", 0, featureType);
        k = 0;
        featureManager.LJIILL("live_gift_panel_show_count", 0, featureType);
        ((LinkedList) E).clear();
        featureManager.LJIILL("live_gift_panel_show_count_in_last_minute", 0, featureType);
        n = 0;
        featureManager.LJIILL("live_gift_send_count", 0, featureType);
        ((LinkedList) H).clear();
        featureManager.LJIILL("live_gift_send_count_in_last_minute", 0, featureType);
        q = 0;
        featureManager.LJIILL("live_recharge_count", 0, featureType);
        ((LinkedList) K).clear();
        featureManager.LJIILL("live_recharge_count_in_last_minute", 0, featureType);
        f5808t = 0;
        featureManager.LJIILL("live_recharge_money_amount", 0, featureType);
        featureManager.LJIILL("live_recharge_money_amount_in_last_minute", 0, featureType);
        w = 0;
        x = 0;
        y = 0;
        z = 0;
        A = 0;
        featureManager.LJIILL("live_comment_count", 0, FeatureType.DYNAMIC);
        featureManager.LJIILL("live_ecom_popup_card_click_count", Integer.valueOf(x), FeatureType.DYNAMIC);
        featureManager.LJIILL("live_ecom_live_cart_tag_click_count", Integer.valueOf(y), FeatureType.DYNAMIC);
        featureManager.LJIILL("live_redpackage_click_count", Integer.valueOf(z), FeatureType.DYNAMIC);
        featureManager.LJIILL("live_lucky_bag_click_count", Integer.valueOf(A), FeatureType.DYNAMIC);
    }

    static {
        UserFeatureInRoomFilter userFeatureInRoomFilter = new UserFeatureInRoomFilter();
        b = userFeatureInRoomFilter;
        d = new LinkedList();
        e = new ConcurrentLinkedDeque();
        B = new LinkedList();
        C = new LinkedList();
        D = new LinkedList();
        E = new LinkedList();
        F = new LinkedList();
        G = new LinkedList();
        H = new LinkedList();
        I = new LinkedList();
        f5803J = new LinkedList();
        K = new LinkedList();
        L = new LinkedList();
        M = new LinkedList();
        N = new LongSparseArray<>();
        f5804O = new LongSparseArray<>();
        P = new LinkedList();
        Q = true;
        R = System.currentTimeMillis();
        V = new SparseArray<>();
        W = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"watchLdRoomCount", "watchSdRoomCount", "watchHdRoomCount", "watchUhdRoomCount", "watchOtherRoomCount"});
        f5805X = MapsKt__MapsKt.hashMapOf(TuplesKt.to(0, "标清"), TuplesKt.to(1, "高清"), TuplesKt.to(2, "超清"), TuplesKt.to(3, "蓝光"), TuplesKt.to(4, "其他"));
        f5806Y = MapsKt__MapsKt.hashMapOf(TuplesKt.to(0, "ld"), TuplesKt.to(1, "sd"), TuplesKt.to(2, "hd"), TuplesKt.to(3, "uhd"), TuplesKt.to(4, "other"));
        Z = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"标清", "高清", "超清", "蓝光", "其他"});
        b1 = Long.MAX_VALUE;
        g1 = Long.MAX_VALUE;
        p1 = Long.MAX_VALUE;
        v1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(358));
        x1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(357));
        y1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(354));
        C1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(361));
        H1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(356));
        L1 = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(355));
        FeatureManager featureManager = FeatureManager.LIZ;
        featureManager.LJFF(userFeatureInRoomFilter);
        featureManager.LJIILLIIL(userFeatureInRoomFilter, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"livesdk_product_entrance_click", "livesdk_redpackage_click", "livesdk_short_task_banner_click"}));
        g1 = System.currentTimeMillis();
        p1 = System.currentTimeMillis();
        LJIIL(false);
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Ztl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws ParseException {
                long jLIZ;
                long jLIZJ;
                ArrayList arrayList = new ArrayList();
                String string = UserFeatureInRoomFilter.b.LJII().getString("key_watch_live_day_count", arrayList.toString());
                if (string != null) {
                    SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                    String strLIZIZ = TimeUtils.LIZIZ(UserFeatureInRoomFilter.R);
                    List<JsonItemHelper.WatchLiveDateItem> listLJ = JsonHelper.LJ(string, JsonItemType.WATCH_LIVE_DATE_ITEM);
                    if (!(listLJ instanceof List)) {
                        listLJ = null;
                    }
                    if (listLJ != null) {
                        boolean z2 = false;
                        int i2 = 0;
                        int i3 = 0;
                        jLIZ = 0;
                        for (JsonItemHelper.WatchLiveDateItem watchLiveDateItem : listLJ) {
                            if (Intrinsics.areEqual(watchLiveDateItem.getDate(), strLIZIZ)) {
                                z2 = true;
                            }
                            String date = watchLiveDateItem.getDate();
                            if (date != null) {
                                jLIZJ = TimeUtils.LIZJ(date);
                            } else {
                                jLIZJ = 0;
                            }
                            SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                            long jLIZ2 = TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R);
                            FeatureManager featureManager2 = FeatureManager.LIZ;
                            featureManager2.getClass();
                            if (jLIZ2 < FeatureManager.LJIIIIZZ) {
                                arrayList.add(JsonHelper.LJFF(watchLiveDateItem));
                                i2++;
                                if (TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R) < 7) {
                                    i3++;
                                }
                            }
                            if (TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R) > ((Number) featureManager2.getFeature("install_app_days", 0L)).longValue()) {
                                jLIZ = TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R);
                            }
                        }
                        if (!z2) {
                            arrayList.add(JsonHelper.LJFF(new JsonItemHelper.WatchLiveDateItem(strLIZIZ)));
                            i2++;
                            i3++;
                        }
                        FeatureManager featureManager3 = FeatureManager.LIZ;
                        Integer numValueOf = Integer.valueOf(i2);
                        FeatureType featureType = FeatureType.DYNAMIC;
                        featureManager3.LJIILL("watch_live_day_count_in_month", numValueOf, featureType);
                        featureManager3.LJIILL("watch_live_day_count_in_week", Integer.valueOf(i3), featureType);
                    } else {
                        jLIZ = 0;
                    }
                    FeatureManager.LIZ.LJIILL("install_app_days", Long.valueOf(jLIZ), FeatureType.DYNAMIC);
                    IKevaOrSpHelper iKevaOrSpHelperLJII = UserFeatureInRoomFilter.b.LJII();
                    String string2 = arrayList.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    iKevaOrSpHelperLJII.put("key_watch_live_day_count", string2);
                }
            }
        });
        TTExecutors.getNormalExecutor().submit(new RunnableC918430Ztm(true));
        TTExecutors.getNormalExecutor().submit(new RunnableC918210ZtQ(false));
        TTExecutors.getNormalExecutor().submit(new RunnableC918180ZtN(true, null));
        TTExecutors.getNormalExecutor().submit(new RunnableC918440Ztn(false));
        TTExecutors.getNormalExecutor().submit(new RunnableC918410Ztk(true, null));
        TTExecutors.getNormalExecutor().submit(new UserFeatureInRoomFilter$updateMiniWindowLoadDuration$1(true, 0L));
        TTExecutors.getNormalExecutor().submit(new UserFeatureInRoomFilter$updateMiniWindowShowDuration$1(true, 0L));
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0ZtM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeatureManager featureManager2 = FeatureManager.LIZ;
                UserFeatureInRoomFilter userFeatureInRoomFilter2 = UserFeatureInRoomFilter.b;
                featureManager2.LJIILL("live_fuzzy_feedback_count", Integer.valueOf(userFeatureInRoomFilter2.LJII().getInt("key_live_fuzzy_feedback_count", 0)), FeatureType.DYNAMIC);
                featureManager2.LJIILL("live_fuzzy_comment_count", Integer.valueOf(userFeatureInRoomFilter2.LJII().getInt("key_live_fuzzy_comment_count", 0)), FeatureType.DYNAMIC);
            }
        });
        LJIIIIZZ();
        featureManager.LJIILL("drawer_preload_count", 0, FeatureType.DYNAMIC);
        featureManager.LJIILL("drawer_preload_count_app", 0, FeatureType.DYNAMIC);
        if (LIVE_AI_ASR_CONFIG.INSTANCE.getValue().getStartLiveCountRecordDays() > 0) {
            TTExecutors.getNormalExecutor().submit(new RunnableC918380Zth(true));
        }
    }

    public static void LJIIL(final boolean z2) {
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zti
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws ParseException {
                long watchCount;
                long jLIZJ;
                ArrayList arrayList = new ArrayList();
                String string = UserFeatureInRoomFilter.b.LJII().getString("watch_room_pv_per_day", arrayList.toString());
                if (string != null) {
                    boolean z3 = z2;
                    SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                    String strLIZIZ = TimeUtils.LIZIZ(UserFeatureInRoomFilter.R);
                    List<JsonItemHelper.WatchRoomPvItem> listLJ = JsonHelper.LJ(string, JsonItemType.WATCH_ROOM_PV_ITEM);
                    if ((listLJ instanceof List) && listLJ != null) {
                        int watchCount2 = 0;
                        if (z3) {
                            boolean z4 = false;
                            for (JsonItemHelper.WatchRoomPvItem watchRoomPvItem : listLJ) {
                                if (Intrinsics.areEqual(watchRoomPvItem.getDate(), strLIZIZ)) {
                                    watchRoomPvItem.setWatchCount(watchRoomPvItem.getWatchCount() + UserFeatureInRoomFilter.U);
                                    arrayList.add(JsonHelper.LJFF(watchRoomPvItem));
                                    watchRoomPvItem.getWatchCount();
                                    z4 = true;
                                } else {
                                    arrayList.add(JsonHelper.LJFF(watchRoomPvItem));
                                }
                            }
                            if (!z4) {
                                arrayList.add(JsonHelper.LJFF(new JsonItemHelper.WatchRoomPvItem(strLIZIZ, UserFeatureInRoomFilter.U)));
                            }
                            watchCount = 0;
                        } else {
                            int i2 = 0;
                            int watchCount3 = 0;
                            watchCount = 0;
                            for (JsonItemHelper.WatchRoomPvItem watchRoomPvItem2 : listLJ) {
                                watchCount += watchRoomPvItem2.getWatchCount();
                                String date = watchRoomPvItem2.getDate();
                                if (date != null) {
                                    jLIZJ = TimeUtils.LIZJ(date);
                                } else {
                                    jLIZJ = 0;
                                }
                                SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                long jLIZ = TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R);
                                FeatureManager.LIZ.getClass();
                                if (jLIZ < FeatureManager.LJIIIIZZ) {
                                    arrayList.add(JsonHelper.LJFF(watchRoomPvItem2));
                                    watchCount3 += watchRoomPvItem2.getWatchCount();
                                    if (watchRoomPvItem2.getWatchCount() <= 2) {
                                        i2++;
                                    }
                                }
                                if (Intrinsics.areEqual(watchRoomPvItem2.getDate(), strLIZIZ)) {
                                    watchCount2 = watchRoomPvItem2.getWatchCount() + UserFeatureInRoomFilter.U;
                                }
                            }
                            FeatureManager featureManager = FeatureManager.LIZ;
                            Integer numValueOf = Integer.valueOf(watchCount2);
                            FeatureType featureType = FeatureType.DYNAMIC;
                            featureManager.LJIILL("watch_room_pv_today", numValueOf, featureType);
                            featureManager.LJIILL("low_vv_days_in_week", Integer.valueOf(i2), featureType);
                            watchCount2 = watchCount3;
                        }
                        FeatureManager featureManager2 = FeatureManager.LIZ;
                        featureManager2.getClass();
                        featureManager2.LJIILL("watch_room_pv_week_avg", Integer.valueOf(watchCount2 / FeatureManager.LJIIIIZZ), FeatureType.DYNAMIC);
                        UserFeatureInRoomFilter userFeatureInRoomFilter = UserFeatureInRoomFilter.b;
                        IKevaOrSpHelper iKevaOrSpHelperLJII = userFeatureInRoomFilter.LJII();
                        String string2 = arrayList.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        iKevaOrSpHelperLJII.put("watch_room_pv_per_day", string2);
                        long jMax = Math.max(watchCount, userFeatureInRoomFilter.LJII().getLong("key_live_inner_show_total_count", 0L));
                        userFeatureInRoomFilter.LJII().put("key_live_inner_show_total_count", Long.valueOf(UserFeatureInRoomFilter.U + jMax));
                        featureManager2.LJIILL("live_inner_show_total_count", Long.valueOf(jMax + UserFeatureInRoomFilter.U), FeatureType.DYNAMIC);
                    }
                }
            }
        });
    }

    public static void LJIIJJI(int i2) {
        SparseArray<Long> sparseArray = V;
        sparseArray.put(i2, Long.valueOf(sparseArray.get(i2, 0L).longValue() + 1));
    }

    public static void LJIIJ(boolean z2) {
        Disposable disposable;
        LIVE_FEATURE_CONFIG live_feature_config = LIVE_FEATURE_CONFIG.INSTANCE;
        if (live_feature_config.getValue().getRoomStayDurationUpdatePeriod() <= 0) {
            return;
        }
        Disposable disposable2 = u1;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = u1) != null) {
            disposable.dispose();
        }
        u1 = null;
        if (z2) {
            u1 = C1631590sS2.LIZLLL(live_feature_config.getValue().getRoomStayDurationUpdatePeriod(), TimeUnit.MILLISECONDS).observeOn(Schedulers.computation()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(38), 14));
        }
    }

    public final void LJIIIZ(IRoom iRoom) {
        String currentResolution;
        IBaseStreamUrl streamUrl;
        ILiveCoreSDKData liveCoreSDKData;
        List<? extends IQuality> qualityList;
        Object next;
        String sdkKey;
        ILivePlayerClient iLivePlayerClientLJI = LJI();
        if (iLivePlayerClientLJI == null || (currentResolution = iLivePlayerClientLJI.getCurrentResolution()) == null) {
            currentResolution = "";
        }
        Integer numValueOf = null;
        if (iRoom != null && (streamUrl = iRoom.getStreamUrl()) != null && (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) != null && (qualityList = liveCoreSDKData.getQualityList()) != null) {
            Iterator<T> it = qualityList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IQuality iQuality = (IQuality) next;
                    if (iQuality != null) {
                        sdkKey = iQuality.getSdkKey();
                    } else {
                        sdkKey = null;
                    }
                    if (Intrinsics.areEqual(sdkKey, currentResolution)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IQuality iQuality2 = (IQuality) next;
            if (iQuality2 != null) {
                numValueOf = Integer.valueOf(iQuality2.getLevel());
            }
        }
        FeatureManager.LIZ.LJIILL("last_resolution_level", numValueOf, FeatureType.DYNAMIC);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04e3  */
    /* JADX WARN: Type inference failed for: r1v24, types: [X.0ZkM, com.bytedance.android.live.impl.service.FeatureManager] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // X.InterfaceC912620ZkP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T getFeature(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 1454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.getFeature(java.lang.String):java.lang.Object");
    }

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String name) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(name, "name");
        int iHashCode = name.hashCode();
        String strOptString = null;
        if (iHashCode != -1499742021) {
            if (iHashCode != -917606481) {
                if (iHashCode == 1522908064 && name.equals("livesdk_product_entrance_click")) {
                    if ((obj instanceof JSONObject) && (jSONObject2 = (JSONObject) obj) != null) {
                        strOptString = jSONObject2.optString("ecom_entrance_form");
                    }
                    if (Intrinsics.areEqual(strOptString, "live_popup_card")) {
                        x++;
                        FeatureManager.LIZ.LJII(Integer.valueOf(x), "live_ecom_popup_card_click_count");
                        return;
                    } else {
                        if (!Intrinsics.areEqual(strOptString, "live_cart_tag")) {
                            return;
                        }
                        y++;
                        FeatureManager.LIZ.LJII(Integer.valueOf(y), "live_ecom_live_cart_tag_click_count");
                        return;
                    }
                }
                return;
            }
            if (!name.equals("livesdk_redpackage_click")) {
                return;
            }
            z++;
            FeatureManager.LIZ.LJII(Integer.valueOf(z), "live_redpackage_click_count");
            return;
        }
        if (!name.equals("livesdk_short_task_banner_click")) {
            return;
        }
        if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
            strOptString = jSONObject.optString("task_name");
        }
        if (!Intrinsics.areEqual(strOptString, "福袋")) {
            return;
        }
        A++;
        FeatureManager.LIZ.LJII(Integer.valueOf(A), "live_lucky_bag_click_count");
    }
}
