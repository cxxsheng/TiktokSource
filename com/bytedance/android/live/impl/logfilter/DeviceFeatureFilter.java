package com.bytedance.android.live.impl.logfilter;

import X.AbstractC918200ZtP;
import X.C08EE;
import X.C1621630sBy;
import X.C393701Ye;
import X.InterfaceC912780Zkf;
import X.InterfaceC912790Zkg;
import X.RunnableC918260ZtV;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_AI_ASR_CONFIG;
import com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.LimitSizeQueue;
import com.bytedance.android.live.impl.utils.TimeUtils;
import com.bytedance.android.live.impl.utils.json.JsonHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdkapi.service.IMiddleWarePerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class DeviceFeatureFilter extends AbstractC918200ZtP implements InterfaceC912790Zkg, InterfaceC912780Zkf {
    public static long A;
    public static volatile boolean B;
    public static final Object C;
    public static volatile boolean D;
    public static volatile boolean E;
    public static volatile boolean F;
    public static volatile boolean G;
    public static C393701Ye H;
    public static JSONObject I;

    /* renamed from: J, reason: collision with root package name */
    public static final List<String> f5797J;
    public static long K;
    public static long L;
    public static final Lazy M;
    public static ScheduledFuture<?> N;

    /* renamed from: O, reason: collision with root package name */
    public static final RunnableC918260ZtV f5798O;
    public static final DeviceFeatureFilter b;
    public static float c;
    public static float d;
    public static final Deque<Float> e;
    public static final Deque<Integer> f;
    public static float g;
    public static float h;
    public static int i;
    public static final ArrayList<Float> j;
    public static final ArrayList<Float> k;
    public static final ArrayList<Float> l;

    /* renamed from: m, reason: collision with root package name */
    public static final LongSparseArray<Float> f5799m;
    public static final LongSparseArray<Float> n;
    public static final LongSparseArray<Float> o;
    public static long p;
    public static long q;
    public static final LimitSizeQueue<Long> r;
    public static final LimitSizeQueue<Long> s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f5800t;
    public static volatile long u;
    public static boolean v;
    public static boolean w;
    public static int x;
    public static final Deque<Long> y;
    public static long z;

    @Override // X.AbstractC918200ZtP
    public final void LIZLLL(String event, String name) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public final IKevaOrSpHelper LJI() {
        return (IKevaOrSpHelper) M.getValue();
    }

    public final int LJIIIIZZ() {
        try {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                return resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            }
            return 255;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.im.log13.dev14", "gsysmaxbrira", "java/lang/Exception", ProfileManager.VERSION);
            boolean z2 = C08EE.LIZ;
            C08EE.LIZIZ(this.a, new Function0<String>() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$getSystemMaxBrightnessRaw$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getSystemMaxBrightnessRaw, failed due to: ");
                    sb.append(e2.getMessage());
                    return StringBuilderCache.release(sb);
                }
            });
            return 255;
        }
    }

    public static Pair LJII() {
        FeatureManager featureManager = FeatureManager.LIZ;
        if (System.currentTimeMillis() - ((Number) featureManager.getFeature("media_volume_obtain_time", 0L)).longValue() > ImSdkSlowDbOpCostLimitSettings.DEFAULT && !D) {
            D = true;
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0ZtW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object systemService;
                    AudioManager audioManager;
                    Integer numValueOf;
                    Context context;
                    IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                    Integer numValueOf2 = null;
                    if (iMiddleWareHostContext != null && (context = iMiddleWareHostContext.context()) != null) {
                        systemService = context.getSystemService("audio");
                    } else {
                        systemService = null;
                    }
                    if (systemService instanceof AudioManager) {
                        audioManager = (AudioManager) systemService;
                    } else {
                        audioManager = null;
                    }
                    if (audioManager != null) {
                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3));
                        numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3));
                    } else {
                        numValueOf = null;
                    }
                    FeatureManager featureManager2 = FeatureManager.LIZ;
                    featureManager2.LJIILL("current_media_volume", numValueOf, FeatureType.DYNAMIC);
                    featureManager2.LJIILL("max_media_volume", numValueOf2, FeatureType.DYNAMIC);
                    DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                    DeviceFeatureFilter.D = false;
                    featureManager2.LJIILL("media_volume_obtain_time", Long.valueOf(System.currentTimeMillis()), FeatureType.DYNAMIC);
                }
            });
        }
        return TuplesKt.to(featureManager.getFeature("current_media_volume", 0), featureManager.getFeature("max_media_volume", 0));
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0ZtV] */
    static {
        DeviceFeatureFilter deviceFeatureFilter = new DeviceFeatureFilter();
        b = deviceFeatureFilter;
        c = -1.0f;
        d = -1.0f;
        e = new LinkedList();
        f = new LinkedList();
        j = new ArrayList<>();
        k = new ArrayList<>();
        l = new ArrayList<>();
        f5799m = new LongSparseArray<>();
        n = new LongSparseArray<>();
        o = new LongSparseArray<>();
        p = -1L;
        q = -1L;
        r = new LimitSizeQueue<>(0, 1, null);
        s = new LimitSizeQueue<>(0, 1, null);
        f5800t = true;
        u = System.currentTimeMillis();
        y = new LinkedList();
        z = Long.MAX_VALUE;
        A = Long.MAX_VALUE;
        C = new Object();
        f5797J = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cpu_rate", "gpu_rate", "fps_ui", "fps_stream", "temperature_android", "ui_total_stall_rate", "video_total_stall_rate", "ui_slight_stall_rate", "ui_moderate_stall_rate", "ui_serious_stall_rate", "video_ui_total_stall_rate"});
        M = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(335));
        FeatureManager featureManager = FeatureManager.LIZ;
        featureManager.LJFF(deviceFeatureFilter);
        featureManager.LJIILLIIL(deviceFeatureFilter, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"livesdk_performance_monitor_base_new", "livesdk_performance_base_data_ready", "livesdk_performance_fps_data_ready"}));
        TTExecutors.getNormalExecutor().submit(new DeviceFeatureFilter$updateStallSp$1(false));
        LJIIL(false);
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.08GO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair pair = TuplesKt.to(Integer.valueOf(C1621630sBy.LJIILL(C1621630sBy.LJI()).widthPixels), Integer.valueOf(C1621630sBy.LJIILL(C1621630sBy.LJI()).heightPixels));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((Number) pair.getFirst()).intValue());
                sb.append('*');
                sb.append(((Number) pair.getSecond()).intValue());
                String strRelease = StringBuilderCache.release(sb);
                FeatureManager featureManager2 = FeatureManager.LIZ;
                if (featureManager2.LJIILL("real_metrics", strRelease, FeatureType.DYNAMIC)) {
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    featureManager2.LJIILL("real_metrics_width", Integer.valueOf(iIntValue), FeatureType.DYNAMIC);
                    featureManager2.LJIILL("real_metrics_height", Integer.valueOf(iIntValue2), FeatureType.DYNAMIC);
                    int iMax = Math.max(iIntValue, iIntValue2);
                    int iMin = Math.min(iIntValue, iIntValue2);
                    featureManager2.LJIILL("real_metrics_long", Integer.valueOf(iMax), FeatureType.DYNAMIC);
                    featureManager2.LJIILL("real_metrics_short", Integer.valueOf(iMin), FeatureType.DYNAMIC);
                }
            }
        });
        H = new C393701Ye();
        LJIIJ(true);
        TTExecutors.getNormalExecutor().submit(new DeviceFeatureFilter$updateFirstRoomPerformance$1(false));
        TTExecutors.getNormalExecutor().submit(new DeviceFeatureFilter$updateStopLiveReasonCount$1(true, null));
        f5798O = new Runnable() { // from class: X.0ZtV
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r14 = this;
                    com.bytedance.android.live.impl.service.FeedFeatureManager r2 = com.bytedance.android.live.impl.service.FeedFeatureManager.LIZ
                    r0 = 0
                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                    java.lang.String r0 = "aweme_common_cpu_proc_rate"
                    java.lang.Object r11 = r2.getFeature(r0, r1)
                    java.lang.String r0 = "aweme_common_cpu_rate"
                    java.lang.Object r10 = r2.getFeature(r0, r1)
                    com.bytedance.android.live.impl.service.FeatureManager r5 = com.bytedance.android.live.impl.service.FeatureManager.LIZ
                    java.lang.String r1 = "preview_cpu_proc_rate"
                    com.bytedance.android.live.feature.api.FeatureType r0 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC
                    r5.LJIILL(r1, r11, r0)
                    java.lang.String r1 = "preview_cpu_rate"
                    com.bytedance.android.live.feature.api.FeatureType r0 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC
                    r5.LJIILL(r1, r10, r0)
                    r9 = 0
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
                    java.lang.String r0 = "downstream_throughput_kbps"
                    java.lang.Object r0 = r5.getFeature(r0, r1)
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    float r13 = (float) r0
                    java.lang.String r0 = "net_quality"
                    java.lang.Object r0 = r5.getFeature(r0, r1)
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    float r12 = (float) r0
                    X.01Ye r4 = com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter.H
                    r6 = 6
                    r7 = 5
                    r8 = 4
                    r3 = 3
                    r2 = 0
                    if (r4 == 0) goto L69
                    r0 = 7
                    java.lang.Float[] r1 = new java.lang.Float[r0]
                    r1[r9] = r2
                    r0 = 1
                    r1[r0] = r2
                    r0 = 2
                    r1[r0] = r2
                    java.lang.Float r0 = java.lang.Float.valueOf(r13)
                    r1[r3] = r0
                    java.lang.Float r0 = java.lang.Float.valueOf(r12)
                    r1[r8] = r0
                    r1[r7] = r11
                    r1[r6] = r10
                    r4.LIZIZ(r9, r1)
                L69:
                    X.01Ye r0 = com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter.H
                    if (r0 == 0) goto Lb8
                    java.util.List r4 = r0.LIZ()
                    if (r4 == 0) goto Lb9
                    java.lang.Object r3 = r4.get(r3)
                L77:
                    java.lang.String r1 = "downstream_throughput_kbps_in_last_minute"
                    com.bytedance.android.live.feature.api.FeatureType r0 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC
                    r5.LJIILL(r1, r3, r0)
                    if (r4 == 0) goto Lb6
                    java.lang.Object r3 = r4.get(r8)
                L84:
                    java.lang.String r1 = "net_quality_in_last_minute"
                    com.bytedance.android.live.feature.api.FeatureType r0 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC
                    r5.LJIILL(r1, r3, r0)
                    if (r4 == 0) goto Lb4
                    java.lang.Object r3 = r4.get(r7)
                L91:
                    java.lang.String r1 = "preview_cpu_proc_rate_in_last_minute"
                    com.bytedance.android.live.feature.api.FeatureType r0 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC
                    r5.LJIILL(r1, r3, r0)
                    if (r4 == 0) goto L9e
                    java.lang.Object r2 = r4.get(r6)
                L9e:
                    java.lang.String r1 = "preview_cpu_rate_in_last_minute"
                    com.bytedance.android.live.feature.api.FeatureType r0 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC
                    r5.LJIILL(r1, r2, r0)
                    java.util.concurrent.ScheduledExecutorService r3 = com.bytedance.common.utility.concurrent.TTExecutors.getScheduledThreadPool()
                    r1 = 10
                    java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
                    java.util.concurrent.ScheduledFuture r0 = r3.schedule(r14, r1, r0)
                    com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter.N = r0
                    return
                Lb4:
                    r3 = r2
                    goto L91
                Lb6:
                    r3 = r2
                    goto L84
                Lb8:
                    r4 = r2
                Lb9:
                    r3 = r2
                    goto L77
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC918260ZtV.run():void");
            }
        };
    }

    public static void LJIIJ(boolean z2) {
        if (!LIVE_FEATURE_CONFIG.INSTANCE.getValue().getTimerUpdatePreviewPerformanceDataEnable()) {
            return;
        }
        if (z2) {
            GlobalHandler.LIZIZ().postDelayed(f5798O, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            return;
        }
        FeatureManager featureManager = FeatureManager.LIZ;
        featureManager.removeFeature("preview_cpu_proc_rate_in_last_minute");
        featureManager.removeFeature("preview_cpu_rate_in_last_minute");
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), f5798O);
        ScheduledFuture<?> scheduledFuture = N;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
        N = null;
    }

    public static void LJIIL(final boolean z2) {
        final boolean z3 = false;
        if (z2) {
            if (u - A > 4000) {
                if (w) {
                    final boolean z4 = true;
                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateStallLiveSensitivity$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws ParseException {
                            long stallLiveCount;
                            long watchLiveCount;
                            long jLIZJ;
                            long j2;
                            ArrayList arrayList = new ArrayList();
                            DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                            String string = deviceFeatureFilter.LJI().getString("stall_live_sensitivity", arrayList.toString());
                            if (string != null) {
                                boolean z5 = z2;
                                boolean z6 = z4;
                                SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                                String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                                List<JsonItemHelper.StallLiveSensitivity> listLJ = JsonHelper.LJ(string, JsonItemType.STALL_LIVE_SENSITIVITY);
                                if ((listLJ instanceof List) && listLJ != null) {
                                    if (z5) {
                                        if (z6) {
                                            j2 = 1;
                                        } else {
                                            j2 = 0;
                                        }
                                        boolean z7 = false;
                                        stallLiveCount = 0;
                                        watchLiveCount = 0;
                                        for (JsonItemHelper.StallLiveSensitivity stallLiveSensitivity : listLJ) {
                                            if (Intrinsics.areEqual(stallLiveSensitivity.getDate(), strLIZIZ)) {
                                                stallLiveSensitivity.setStallLiveCount(stallLiveSensitivity.getStallLiveCount() + j2);
                                                stallLiveSensitivity.setWatchLiveCount(stallLiveSensitivity.getWatchLiveCount() + 1);
                                                arrayList.add(JsonHelper.LJFF(stallLiveSensitivity));
                                                z7 = true;
                                            } else {
                                                arrayList.add(JsonHelper.LJFF(stallLiveSensitivity));
                                            }
                                            stallLiveCount += stallLiveSensitivity.getStallLiveCount();
                                            watchLiveCount += stallLiveSensitivity.getWatchLiveCount();
                                        }
                                        if (!z7) {
                                            arrayList.add(JsonHelper.LJFF(new JsonItemHelper.StallRoomSensitivity(strLIZIZ, 1L, j2)));
                                            stallLiveCount += j2;
                                            watchLiveCount++;
                                        }
                                    } else {
                                        stallLiveCount = 0;
                                        watchLiveCount = 0;
                                        for (JsonItemHelper.StallLiveSensitivity stallLiveSensitivity2 : listLJ) {
                                            String date = stallLiveSensitivity2.getDate();
                                            if (date != null) {
                                                jLIZJ = TimeUtils.LIZJ(date);
                                            } else {
                                                jLIZJ = 0;
                                            }
                                            SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                            long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                            FeatureManager.LIZ.getClass();
                                            if (jLIZ < FeatureManager.LJIIIIZZ) {
                                                arrayList.add(JsonHelper.LJFF(stallLiveSensitivity2));
                                                stallLiveCount += stallLiveSensitivity2.getStallLiveCount();
                                                watchLiveCount += stallLiveSensitivity2.getWatchLiveCount();
                                            }
                                        }
                                    }
                                    Long lValueOf = Long.valueOf(watchLiveCount);
                                    lValueOf.longValue();
                                    if (watchLiveCount != 0) {
                                        lValueOf.longValue();
                                        FeatureManager.LIZ.LJIILL("stall_live_sensitivity", Long.valueOf(stallLiveCount / watchLiveCount), FeatureType.DYNAMIC);
                                    }
                                    IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                                    String string2 = arrayList.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    iKevaOrSpHelperLJI.put("stall_live_sensitivity", string2);
                                    return;
                                }
                                boolean z8 = C08EE.LIZ;
                                C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(340));
                            }
                        }
                    });
                } else {
                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateStallLiveSensitivity$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws ParseException {
                            long stallLiveCount;
                            long watchLiveCount;
                            long jLIZJ;
                            long j2;
                            ArrayList arrayList = new ArrayList();
                            DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                            String string = deviceFeatureFilter.LJI().getString("stall_live_sensitivity", arrayList.toString());
                            if (string != null) {
                                boolean z5 = z2;
                                boolean z6 = z3;
                                SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                                String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                                List<JsonItemHelper.StallLiveSensitivity> listLJ = JsonHelper.LJ(string, JsonItemType.STALL_LIVE_SENSITIVITY);
                                if ((listLJ instanceof List) && listLJ != null) {
                                    if (z5) {
                                        if (z6) {
                                            j2 = 1;
                                        } else {
                                            j2 = 0;
                                        }
                                        boolean z7 = false;
                                        stallLiveCount = 0;
                                        watchLiveCount = 0;
                                        for (JsonItemHelper.StallLiveSensitivity stallLiveSensitivity : listLJ) {
                                            if (Intrinsics.areEqual(stallLiveSensitivity.getDate(), strLIZIZ)) {
                                                stallLiveSensitivity.setStallLiveCount(stallLiveSensitivity.getStallLiveCount() + j2);
                                                stallLiveSensitivity.setWatchLiveCount(stallLiveSensitivity.getWatchLiveCount() + 1);
                                                arrayList.add(JsonHelper.LJFF(stallLiveSensitivity));
                                                z7 = true;
                                            } else {
                                                arrayList.add(JsonHelper.LJFF(stallLiveSensitivity));
                                            }
                                            stallLiveCount += stallLiveSensitivity.getStallLiveCount();
                                            watchLiveCount += stallLiveSensitivity.getWatchLiveCount();
                                        }
                                        if (!z7) {
                                            arrayList.add(JsonHelper.LJFF(new JsonItemHelper.StallRoomSensitivity(strLIZIZ, 1L, j2)));
                                            stallLiveCount += j2;
                                            watchLiveCount++;
                                        }
                                    } else {
                                        stallLiveCount = 0;
                                        watchLiveCount = 0;
                                        for (JsonItemHelper.StallLiveSensitivity stallLiveSensitivity2 : listLJ) {
                                            String date = stallLiveSensitivity2.getDate();
                                            if (date != null) {
                                                jLIZJ = TimeUtils.LIZJ(date);
                                            } else {
                                                jLIZJ = 0;
                                            }
                                            SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                            long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                            FeatureManager.LIZ.getClass();
                                            if (jLIZ < FeatureManager.LJIIIIZZ) {
                                                arrayList.add(JsonHelper.LJFF(stallLiveSensitivity2));
                                                stallLiveCount += stallLiveSensitivity2.getStallLiveCount();
                                                watchLiveCount += stallLiveSensitivity2.getWatchLiveCount();
                                            }
                                        }
                                    }
                                    Long lValueOf = Long.valueOf(watchLiveCount);
                                    lValueOf.longValue();
                                    if (watchLiveCount != 0) {
                                        lValueOf.longValue();
                                        FeatureManager.LIZ.LJIILL("stall_live_sensitivity", Long.valueOf(stallLiveCount / watchLiveCount), FeatureType.DYNAMIC);
                                    }
                                    IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                                    String string2 = arrayList.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    iKevaOrSpHelperLJI.put("stall_live_sensitivity", string2);
                                    return;
                                }
                                boolean z8 = C08EE.LIZ;
                                C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(340));
                            }
                        }
                    });
                }
            }
            w = false;
            A = Long.MAX_VALUE;
            return;
        }
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateStallLiveSensitivity$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws ParseException {
                long stallLiveCount;
                long watchLiveCount;
                long jLIZJ;
                long j2;
                ArrayList arrayList = new ArrayList();
                DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                String string = deviceFeatureFilter.LJI().getString("stall_live_sensitivity", arrayList.toString());
                if (string != null) {
                    boolean z5 = z2;
                    boolean z6 = z3;
                    SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                    String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                    List<JsonItemHelper.StallLiveSensitivity> listLJ = JsonHelper.LJ(string, JsonItemType.STALL_LIVE_SENSITIVITY);
                    if ((listLJ instanceof List) && listLJ != null) {
                        if (z5) {
                            if (z6) {
                                j2 = 1;
                            } else {
                                j2 = 0;
                            }
                            boolean z7 = false;
                            stallLiveCount = 0;
                            watchLiveCount = 0;
                            for (JsonItemHelper.StallLiveSensitivity stallLiveSensitivity : listLJ) {
                                if (Intrinsics.areEqual(stallLiveSensitivity.getDate(), strLIZIZ)) {
                                    stallLiveSensitivity.setStallLiveCount(stallLiveSensitivity.getStallLiveCount() + j2);
                                    stallLiveSensitivity.setWatchLiveCount(stallLiveSensitivity.getWatchLiveCount() + 1);
                                    arrayList.add(JsonHelper.LJFF(stallLiveSensitivity));
                                    z7 = true;
                                } else {
                                    arrayList.add(JsonHelper.LJFF(stallLiveSensitivity));
                                }
                                stallLiveCount += stallLiveSensitivity.getStallLiveCount();
                                watchLiveCount += stallLiveSensitivity.getWatchLiveCount();
                            }
                            if (!z7) {
                                arrayList.add(JsonHelper.LJFF(new JsonItemHelper.StallRoomSensitivity(strLIZIZ, 1L, j2)));
                                stallLiveCount += j2;
                                watchLiveCount++;
                            }
                        } else {
                            stallLiveCount = 0;
                            watchLiveCount = 0;
                            for (JsonItemHelper.StallLiveSensitivity stallLiveSensitivity2 : listLJ) {
                                String date = stallLiveSensitivity2.getDate();
                                if (date != null) {
                                    jLIZJ = TimeUtils.LIZJ(date);
                                } else {
                                    jLIZJ = 0;
                                }
                                SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                FeatureManager.LIZ.getClass();
                                if (jLIZ < FeatureManager.LJIIIIZZ) {
                                    arrayList.add(JsonHelper.LJFF(stallLiveSensitivity2));
                                    stallLiveCount += stallLiveSensitivity2.getStallLiveCount();
                                    watchLiveCount += stallLiveSensitivity2.getWatchLiveCount();
                                }
                            }
                        }
                        Long lValueOf = Long.valueOf(watchLiveCount);
                        lValueOf.longValue();
                        if (watchLiveCount != 0) {
                            lValueOf.longValue();
                            FeatureManager.LIZ.LJIILL("stall_live_sensitivity", Long.valueOf(stallLiveCount / watchLiveCount), FeatureType.DYNAMIC);
                        }
                        IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                        String string2 = arrayList.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        iKevaOrSpHelperLJI.put("stall_live_sensitivity", string2);
                        return;
                    }
                    boolean z8 = C08EE.LIZ;
                    C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(340));
                }
            }
        });
    }

    public static void LJIILIIL(final boolean z2) {
        final boolean z3 = false;
        if (z2) {
            if (u - z > 4000) {
                final boolean z4 = true;
                if (v) {
                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateStallRoomSensitivity$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws ParseException {
                            long stallRoomCount;
                            long watchRoomCount;
                            long jLIZJ;
                            long j2;
                            long j3;
                            ArrayList arrayList = new ArrayList();
                            DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                            String string = deviceFeatureFilter.LJI().getString("stall_room_sensitivity", arrayList.toString());
                            if (string != null) {
                                boolean z5 = z2;
                                boolean z6 = z4;
                                boolean z7 = z4;
                                SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                                String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                                List<JsonItemHelper.StallRoomSensitivity> listLJ = JsonHelper.LJ(string, JsonItemType.STALL_ROOM_SENSITIVITY);
                                if ((listLJ instanceof List) && listLJ != null) {
                                    if (z5) {
                                        if (z6) {
                                            j2 = 1;
                                        } else {
                                            j2 = 0;
                                        }
                                        if (z7) {
                                            j3 = 1;
                                        } else {
                                            j3 = 0;
                                        }
                                        boolean z8 = false;
                                        stallRoomCount = 0;
                                        watchRoomCount = 0;
                                        for (JsonItemHelper.StallRoomSensitivity stallRoomSensitivity : listLJ) {
                                            if (Intrinsics.areEqual(stallRoomSensitivity.getDate(), strLIZIZ)) {
                                                stallRoomSensitivity.setStallRoomCount(stallRoomSensitivity.getStallRoomCount() + j2);
                                                stallRoomSensitivity.setWatchRoomCount(stallRoomSensitivity.getWatchRoomCount() + j3);
                                                arrayList.add(JsonHelper.LJFF(stallRoomSensitivity));
                                                z8 = true;
                                            } else {
                                                arrayList.add(JsonHelper.LJFF(stallRoomSensitivity));
                                            }
                                            stallRoomCount += stallRoomSensitivity.getStallRoomCount();
                                            watchRoomCount += stallRoomSensitivity.getWatchRoomCount();
                                        }
                                        if (!z8) {
                                            arrayList.add(JsonHelper.LJFF(new JsonItemHelper.StallRoomSensitivity(strLIZIZ, j3, j2)));
                                            stallRoomCount += j2;
                                            watchRoomCount += j3;
                                        }
                                    } else {
                                        stallRoomCount = 0;
                                        watchRoomCount = 0;
                                        for (JsonItemHelper.StallRoomSensitivity stallRoomSensitivity2 : listLJ) {
                                            String date = stallRoomSensitivity2.getDate();
                                            if (date != null) {
                                                jLIZJ = TimeUtils.LIZJ(date);
                                            } else {
                                                jLIZJ = 0;
                                            }
                                            SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                            long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                            FeatureManager.LIZ.getClass();
                                            if (jLIZ < FeatureManager.LJIIIIZZ) {
                                                arrayList.add(JsonHelper.LJFF(stallRoomSensitivity2));
                                                stallRoomCount += stallRoomSensitivity2.getStallRoomCount();
                                                watchRoomCount += stallRoomSensitivity2.getWatchRoomCount();
                                            }
                                        }
                                    }
                                    Long lValueOf = Long.valueOf(watchRoomCount);
                                    lValueOf.longValue();
                                    if (watchRoomCount != 0) {
                                        lValueOf.longValue();
                                        FeatureManager.LIZ.LJIILL("stall_room_sensitivity", Long.valueOf(stallRoomCount / watchRoomCount), FeatureType.DYNAMIC);
                                    }
                                    IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                                    String string2 = arrayList.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    iKevaOrSpHelperLJI.put("stall_room_sensitivity", string2);
                                    return;
                                }
                                boolean z9 = C08EE.LIZ;
                                C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(341));
                            }
                        }
                    });
                } else {
                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateStallRoomSensitivity$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws ParseException {
                            long stallRoomCount;
                            long watchRoomCount;
                            long jLIZJ;
                            long j2;
                            long j3;
                            ArrayList arrayList = new ArrayList();
                            DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                            String string = deviceFeatureFilter.LJI().getString("stall_room_sensitivity", arrayList.toString());
                            if (string != null) {
                                boolean z5 = z2;
                                boolean z6 = z3;
                                boolean z7 = z4;
                                SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                                String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                                List<JsonItemHelper.StallRoomSensitivity> listLJ = JsonHelper.LJ(string, JsonItemType.STALL_ROOM_SENSITIVITY);
                                if ((listLJ instanceof List) && listLJ != null) {
                                    if (z5) {
                                        if (z6) {
                                            j2 = 1;
                                        } else {
                                            j2 = 0;
                                        }
                                        if (z7) {
                                            j3 = 1;
                                        } else {
                                            j3 = 0;
                                        }
                                        boolean z8 = false;
                                        stallRoomCount = 0;
                                        watchRoomCount = 0;
                                        for (JsonItemHelper.StallRoomSensitivity stallRoomSensitivity : listLJ) {
                                            if (Intrinsics.areEqual(stallRoomSensitivity.getDate(), strLIZIZ)) {
                                                stallRoomSensitivity.setStallRoomCount(stallRoomSensitivity.getStallRoomCount() + j2);
                                                stallRoomSensitivity.setWatchRoomCount(stallRoomSensitivity.getWatchRoomCount() + j3);
                                                arrayList.add(JsonHelper.LJFF(stallRoomSensitivity));
                                                z8 = true;
                                            } else {
                                                arrayList.add(JsonHelper.LJFF(stallRoomSensitivity));
                                            }
                                            stallRoomCount += stallRoomSensitivity.getStallRoomCount();
                                            watchRoomCount += stallRoomSensitivity.getWatchRoomCount();
                                        }
                                        if (!z8) {
                                            arrayList.add(JsonHelper.LJFF(new JsonItemHelper.StallRoomSensitivity(strLIZIZ, j3, j2)));
                                            stallRoomCount += j2;
                                            watchRoomCount += j3;
                                        }
                                    } else {
                                        stallRoomCount = 0;
                                        watchRoomCount = 0;
                                        for (JsonItemHelper.StallRoomSensitivity stallRoomSensitivity2 : listLJ) {
                                            String date = stallRoomSensitivity2.getDate();
                                            if (date != null) {
                                                jLIZJ = TimeUtils.LIZJ(date);
                                            } else {
                                                jLIZJ = 0;
                                            }
                                            SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                            long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                            FeatureManager.LIZ.getClass();
                                            if (jLIZ < FeatureManager.LJIIIIZZ) {
                                                arrayList.add(JsonHelper.LJFF(stallRoomSensitivity2));
                                                stallRoomCount += stallRoomSensitivity2.getStallRoomCount();
                                                watchRoomCount += stallRoomSensitivity2.getWatchRoomCount();
                                            }
                                        }
                                    }
                                    Long lValueOf = Long.valueOf(watchRoomCount);
                                    lValueOf.longValue();
                                    if (watchRoomCount != 0) {
                                        lValueOf.longValue();
                                        FeatureManager.LIZ.LJIILL("stall_room_sensitivity", Long.valueOf(stallRoomCount / watchRoomCount), FeatureType.DYNAMIC);
                                    }
                                    IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                                    String string2 = arrayList.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    iKevaOrSpHelperLJI.put("stall_room_sensitivity", string2);
                                    return;
                                }
                                boolean z9 = C08EE.LIZ;
                                C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(341));
                            }
                        }
                    });
                }
            }
            z = Long.MAX_VALUE;
            return;
        }
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateStallRoomSensitivity$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws ParseException {
                long stallRoomCount;
                long watchRoomCount;
                long jLIZJ;
                long j2;
                long j3;
                ArrayList arrayList = new ArrayList();
                DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                String string = deviceFeatureFilter.LJI().getString("stall_room_sensitivity", arrayList.toString());
                if (string != null) {
                    boolean z5 = z2;
                    boolean z6 = z3;
                    boolean z7 = z3;
                    SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                    String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                    List<JsonItemHelper.StallRoomSensitivity> listLJ = JsonHelper.LJ(string, JsonItemType.STALL_ROOM_SENSITIVITY);
                    if ((listLJ instanceof List) && listLJ != null) {
                        if (z5) {
                            if (z6) {
                                j2 = 1;
                            } else {
                                j2 = 0;
                            }
                            if (z7) {
                                j3 = 1;
                            } else {
                                j3 = 0;
                            }
                            boolean z8 = false;
                            stallRoomCount = 0;
                            watchRoomCount = 0;
                            for (JsonItemHelper.StallRoomSensitivity stallRoomSensitivity : listLJ) {
                                if (Intrinsics.areEqual(stallRoomSensitivity.getDate(), strLIZIZ)) {
                                    stallRoomSensitivity.setStallRoomCount(stallRoomSensitivity.getStallRoomCount() + j2);
                                    stallRoomSensitivity.setWatchRoomCount(stallRoomSensitivity.getWatchRoomCount() + j3);
                                    arrayList.add(JsonHelper.LJFF(stallRoomSensitivity));
                                    z8 = true;
                                } else {
                                    arrayList.add(JsonHelper.LJFF(stallRoomSensitivity));
                                }
                                stallRoomCount += stallRoomSensitivity.getStallRoomCount();
                                watchRoomCount += stallRoomSensitivity.getWatchRoomCount();
                            }
                            if (!z8) {
                                arrayList.add(JsonHelper.LJFF(new JsonItemHelper.StallRoomSensitivity(strLIZIZ, j3, j2)));
                                stallRoomCount += j2;
                                watchRoomCount += j3;
                            }
                        } else {
                            stallRoomCount = 0;
                            watchRoomCount = 0;
                            for (JsonItemHelper.StallRoomSensitivity stallRoomSensitivity2 : listLJ) {
                                String date = stallRoomSensitivity2.getDate();
                                if (date != null) {
                                    jLIZJ = TimeUtils.LIZJ(date);
                                } else {
                                    jLIZJ = 0;
                                }
                                SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                FeatureManager.LIZ.getClass();
                                if (jLIZ < FeatureManager.LJIIIIZZ) {
                                    arrayList.add(JsonHelper.LJFF(stallRoomSensitivity2));
                                    stallRoomCount += stallRoomSensitivity2.getStallRoomCount();
                                    watchRoomCount += stallRoomSensitivity2.getWatchRoomCount();
                                }
                            }
                        }
                        Long lValueOf = Long.valueOf(watchRoomCount);
                        lValueOf.longValue();
                        if (watchRoomCount != 0) {
                            lValueOf.longValue();
                            FeatureManager.LIZ.LJIILL("stall_room_sensitivity", Long.valueOf(stallRoomCount / watchRoomCount), FeatureType.DYNAMIC);
                        }
                        IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                        String string2 = arrayList.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        iKevaOrSpHelperLJI.put("stall_room_sensitivity", string2);
                        return;
                    }
                    boolean z9 = C08EE.LIZ;
                    C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(341));
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04f1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(java.util.Map r16) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter.LJIIIZ(java.util.Map):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0273  */
    @Override // X.InterfaceC912620ZkP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T getFeature(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter.getFeature(java.lang.String):java.lang.Object");
    }

    @Override // X.InterfaceC912780Zkf
    public final void LIZJ(Object obj, String name) throws JSONException, NumberFormatException {
        Map map;
        Intrinsics.checkNotNullParameter(name, "name");
        int iHashCode = name.hashCode();
        if (iHashCode != -1235807369) {
            if (iHashCode != 1938029796) {
                if (iHashCode == 2061061116 && name.equals("livesdk_performance_base_data_ready")) {
                    IMiddleWarePerformanceManager iMiddleWarePerformanceManager = (IMiddleWarePerformanceManager) ServiceManager.getService(IMiddleWarePerformanceManager.class);
                    if (iMiddleWarePerformanceManager != null) {
                        FeatureManager featureManager = FeatureManager.LIZ;
                        featureManager.LJIILL("cpu_rate", Double.valueOf(iMiddleWarePerformanceManager.getCpuRate()), FeatureType.DYNAMIC);
                        featureManager.LJIILL("gpu_rate", Double.valueOf(iMiddleWarePerformanceManager.getGpuUsed()), FeatureType.DYNAMIC);
                        featureManager.LJIILL("battery_level", Float.valueOf(iMiddleWarePerformanceManager.getBatteryLevel()), FeatureType.DYNAMIC);
                        featureManager.LJIILL("net_quality", Integer.valueOf(iMiddleWarePerformanceManager.getNetQuality()), FeatureType.DYNAMIC);
                        featureManager.LJIILL("battery_state_android", Integer.valueOf(iMiddleWarePerformanceManager.getBatteryChange()), FeatureType.DYNAMIC);
                        featureManager.LJIILL("temperature_android", Float.valueOf(iMiddleWarePerformanceManager.getTemperature()), FeatureType.DYNAMIC);
                        featureManager.LJIILL("mem_summary_native_heap", Long.valueOf(iMiddleWarePerformanceManager.getNativeHeapSum()), FeatureType.DYNAMIC);
                        featureManager.LJIILL("mem_summary_java_heap", Long.valueOf(iMiddleWarePerformanceManager.getJavaHeapSum()), FeatureType.DYNAMIC);
                    }
                    FeatureManager featureManager2 = FeatureManager.LIZ;
                    Boolean bool = Boolean.FALSE;
                    if (((Boolean) featureManager2.getFeature("client_asr_enable", bool)).booleanValue()) {
                        LiveAiAsrConfig value = LIVE_AI_ASR_CONFIG.INSTANCE.getValue();
                        Float fValueOf = Float.valueOf(((Number) featureManager2.getFeature("cpu_rate", Float.valueOf(0.0f))).floatValue());
                        if (fValueOf.floatValue() < value.LJI()) {
                            fValueOf.floatValue();
                            featureManager2.LJIILL("asr_cpu_rate_fit", bool, FeatureType.DYNAMIC);
                            return;
                        }
                        Float fValueOf2 = Float.valueOf(((Number) featureManager2.getFeature("memory_available_rate", Float.valueOf(0.0f))).floatValue());
                        if (fValueOf2.floatValue() < value.LJIILIIL()) {
                            fValueOf2.floatValue();
                            featureManager2.LJIILL("asr_memory_available_rate_fit", bool, FeatureType.DYNAMIC);
                            return;
                        }
                        float fFloatValue = ((Number) featureManager2.getFeature("battery_level", Float.valueOf(0.0f))).floatValue();
                        int iIntValue = ((Number) featureManager2.getFeature("battery_state_android", 1)).intValue();
                        Float fValueOf3 = Float.valueOf(fFloatValue);
                        if (fValueOf3.floatValue() < value.LJFF()) {
                            fValueOf3.floatValue();
                            if (iIntValue == 3 || iIntValue == 4) {
                                featureManager2.LJIILL("asr_battery_rate_fit", bool, FeatureType.DYNAMIC);
                                return;
                            }
                        }
                        if (!NetworkUtils.LJFF(C1621630sBy.LJI()) && value.LJIJ()) {
                            featureManager2.LJIILL("asr_wifi_fit", bool, FeatureType.DYNAMIC);
                            return;
                        }
                        Integer numValueOf = Integer.valueOf(((Number) featureManager2.getFeature("net_quality", 0)).intValue());
                        if (numValueOf.intValue() < value.LJIILL()) {
                            numValueOf.intValue();
                            featureManager2.LJIILL("asr_net_quality_fit", bool, FeatureType.DYNAMIC);
                            return;
                        }
                        Float fValueOf4 = Float.valueOf(((Number) featureManager2.getFeature("gpu_rate", Float.valueOf(0.0f))).floatValue());
                        if (fValueOf4.floatValue() < value.LJIIJ()) {
                            fValueOf4.floatValue();
                            featureManager2.LJIILL("asr_gpu_rate_fit", bool, FeatureType.DYNAMIC);
                            return;
                        } else {
                            featureManager2.LJIILL("asr_performance_fit", Boolean.TRUE, FeatureType.DYNAMIC);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            name.equals("livesdk_performance_fps_data_ready");
            return;
        }
        if (!name.equals("livesdk_performance_monitor_base_new") || B || !TypeIntrinsics.isMutableMap(obj) || (map = (Map) obj) == null) {
            return;
        }
        b.getClass();
        LJIIIZ(map);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC912790Zkg
    public void onEvent(String eventName, Map<String, String> params) throws JSONException, NumberFormatException {
        Long lValueOf;
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        u = System.currentTimeMillis();
        int iHashCode = eventName.hashCode();
        Float fValueOf = Float.valueOf(0.0f);
        final boolean z2 = true;
        final boolean z3 = false;
        switch (iHashCode) {
            case -1284480695:
                if (eventName.equals("livesdk_room_enter_success")) {
                    return;
                }
                break;
            case -1235807369:
                if (eventName.equals("livesdk_performance_monitor_base_new")) {
                    if (!B) {
                        B = true;
                        FeatureManager.LIZ.LJIILL("performance_monitor_ready", Boolean.valueOf(B), FeatureType.DYNAMIC);
                    }
                    LJIIIZ(params);
                    return;
                }
                break;
            case -901624339:
                if (eventName.equals("livesdk_anchor_close_live_confirm")) {
                    FeatureManager featureManager = FeatureManager.LIZ;
                    featureManager.removeFeature("cpu_rate_in_last_minute");
                    featureManager.removeFeature("stall_ui_rate_in_last_minute");
                    featureManager.removeFeature("stall_video_rate_in_last_minute");
                    featureManager.removeFeature("live_loading_show_num");
                    featureManager.removeFeature("performance_report_count");
                    LJIIJ(true);
                    return;
                }
                break;
            case -70209228:
                if (eventName.equals("livesdk_live_take_room_start")) {
                    LJIIJ(false);
                    return;
                }
                break;
            case 228634976:
                if (eventName.equals("livesdk_enter_room_duration")) {
                    if (f5800t) {
                        LJIIJ(false);
                        A = u;
                        f5800t = false;
                    }
                    z = u;
                    ((LinkedList) e).offerLast(fValueOf);
                    ((LinkedList) f).offerLast(0);
                    while (true) {
                        LinkedList linkedList = (LinkedList) e;
                        int size = linkedList.size();
                        FeatureManager featureManager2 = FeatureManager.LIZ;
                        featureManager2.getClass();
                        if (size > FeatureManager.LJFF) {
                            linkedList.pollFirst();
                            ((LinkedList) f).pollFirst();
                        } else {
                            String str2 = params.get("duration");
                            if (str2 != null && (lValueOf = Long.valueOf(Long.parseLong(str2))) != null) {
                                final long jLongValue = lValueOf.longValue();
                                Long lValueOf2 = Long.valueOf(jLongValue);
                                FeatureType featureType = FeatureType.DYNAMIC;
                                if (featureManager2.LJIILL("enter_room_duration_single", lValueOf2, featureType)) {
                                    b.getClass();
                                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateEnterRoomDuration$1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() throws ParseException {
                                            int frequency;
                                            long jLIZJ;
                                            ArrayList arrayList = new ArrayList();
                                            DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                                            String string = deviceFeatureFilter.LJI().getString("enter_duration", arrayList.toString());
                                            if (string != null) {
                                                boolean z4 = z3;
                                                long j2 = jLongValue;
                                                SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                                                String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                                                List<JsonItemHelper.EnterRoomDurationItem> listLJ = JsonHelper.LJ(string, JsonItemType.ENTER_ROOM_DURATION_ITEM);
                                                if ((listLJ instanceof List) && listLJ != null) {
                                                    int frequency2 = 0;
                                                    long enterDurationSum = 0;
                                                    if (!z4) {
                                                        frequency = 0;
                                                        for (JsonItemHelper.EnterRoomDurationItem enterRoomDurationItem : listLJ) {
                                                            if (Intrinsics.areEqual(enterRoomDurationItem.getDate(), strLIZIZ)) {
                                                                enterRoomDurationItem.setFrequency(enterRoomDurationItem.getFrequency() + 1);
                                                                enterRoomDurationItem.setEnterDurationSum(enterRoomDurationItem.getEnterDurationSum() + j2);
                                                                arrayList.add(JsonHelper.LJFF(enterRoomDurationItem));
                                                                frequency2 = 1;
                                                            } else {
                                                                arrayList.add(JsonHelper.LJFF(enterRoomDurationItem));
                                                            }
                                                            enterDurationSum += enterRoomDurationItem.getEnterDurationSum();
                                                            frequency += enterRoomDurationItem.getFrequency();
                                                        }
                                                        if (frequency2 == 0) {
                                                            arrayList.add(JsonHelper.LJFF(new JsonItemHelper.EnterRoomDurationItem(strLIZIZ, j2, 1)));
                                                            enterDurationSum += j2;
                                                            frequency++;
                                                        }
                                                    } else {
                                                        enterDurationSum = 0;
                                                        for (JsonItemHelper.EnterRoomDurationItem enterRoomDurationItem2 : listLJ) {
                                                            String date = enterRoomDurationItem2.getDate();
                                                            if (date != null) {
                                                                jLIZJ = TimeUtils.LIZJ(date);
                                                            } else {
                                                                jLIZJ = 0;
                                                            }
                                                            SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                                            long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                                            FeatureManager.LIZ.getClass();
                                                            if (jLIZ < FeatureManager.LJIIIIZZ) {
                                                                arrayList.add(JsonHelper.LJFF(enterRoomDurationItem2));
                                                                enterDurationSum += enterRoomDurationItem2.getEnterDurationSum();
                                                                frequency2 += enterRoomDurationItem2.getFrequency();
                                                            }
                                                        }
                                                        frequency = frequency2;
                                                    }
                                                    if (frequency != 0) {
                                                        DeviceFeatureFilter deviceFeatureFilter2 = DeviceFeatureFilter.b;
                                                        DeviceFeatureFilter.p = enterDurationSum / frequency;
                                                        IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                                                        String string2 = arrayList.toString();
                                                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                        iKevaOrSpHelperLJI.put("enter_duration", string2);
                                                        FeatureManager.LIZ.LJIILL("avg_enter_room_duration_per_week", Long.valueOf(DeviceFeatureFilter.p), FeatureType.DYNAMIC);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                boolean z5 = C08EE.LIZ;
                                                C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(336));
                                            }
                                        }
                                    });
                                    LimitSizeQueue<Long> limitSizeQueue = r;
                                    limitSizeQueue.add(Long.valueOf(jLongValue));
                                    LimitSizeQueue<Long> limitSizeQueue2 = s;
                                    limitSizeQueue2.add(Long.valueOf(jLongValue));
                                    featureManager2.LJIILL("avg_enter_room_duration_recent", Long.valueOf(CollectionsKt___CollectionsKt.sumOfLong(limitSizeQueue) / limitSizeQueue.size()), featureType);
                                    featureManager2.LJIILL("avg_enter_room_duration_recent_live", Long.valueOf(CollectionsKt___CollectionsKt.sumOfLong(limitSizeQueue2) / limitSizeQueue2.size()), featureType);
                                }
                            }
                            LJIILIIL(false);
                            j.clear();
                            k.clear();
                            l.clear();
                            return;
                        }
                    }
                }
                break;
            case 272490898:
                if (eventName.equals("livesdk_restart_live_alert_show")) {
                    TTExecutors.getNormalExecutor().submit(new DeviceFeatureFilter$updateStopLiveReasonCount$1(false, params.get(MiPushCommandMessage.KEY_REASON)));
                    return;
                }
                break;
        }
        if (!f5800t) {
            int iHashCode2 = eventName.hashCode();
            if (iHashCode2 != -1617503898) {
                if (iHashCode2 != -1115849514) {
                    if (iHashCode2 == -773966155 && eventName.equals("livesdk_live_leave")) {
                        for (String str3 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"live_end", "drawer"})) {
                            String str4 = params.get("enter_from_merge");
                            if (str4 != null && StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) str3, false, 2, (Object) null) && TextUtils.equals(params.get("leave_type"), "draw")) {
                                return;
                            }
                        }
                        f5800t = true;
                        final long j2 = 0;
                        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateEnterRoomDuration$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws ParseException {
                                int frequency;
                                long jLIZJ;
                                ArrayList arrayList = new ArrayList();
                                DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                                String string = deviceFeatureFilter.LJI().getString("enter_duration", arrayList.toString());
                                if (string != null) {
                                    boolean z4 = z2;
                                    long j22 = j2;
                                    SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                                    String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                                    List<JsonItemHelper.EnterRoomDurationItem> listLJ = JsonHelper.LJ(string, JsonItemType.ENTER_ROOM_DURATION_ITEM);
                                    if ((listLJ instanceof List) && listLJ != null) {
                                        int frequency2 = 0;
                                        long enterDurationSum = 0;
                                        if (!z4) {
                                            frequency = 0;
                                            for (JsonItemHelper.EnterRoomDurationItem enterRoomDurationItem : listLJ) {
                                                if (Intrinsics.areEqual(enterRoomDurationItem.getDate(), strLIZIZ)) {
                                                    enterRoomDurationItem.setFrequency(enterRoomDurationItem.getFrequency() + 1);
                                                    enterRoomDurationItem.setEnterDurationSum(enterRoomDurationItem.getEnterDurationSum() + j22);
                                                    arrayList.add(JsonHelper.LJFF(enterRoomDurationItem));
                                                    frequency2 = 1;
                                                } else {
                                                    arrayList.add(JsonHelper.LJFF(enterRoomDurationItem));
                                                }
                                                enterDurationSum += enterRoomDurationItem.getEnterDurationSum();
                                                frequency += enterRoomDurationItem.getFrequency();
                                            }
                                            if (frequency2 == 0) {
                                                arrayList.add(JsonHelper.LJFF(new JsonItemHelper.EnterRoomDurationItem(strLIZIZ, j22, 1)));
                                                enterDurationSum += j22;
                                                frequency++;
                                            }
                                        } else {
                                            enterDurationSum = 0;
                                            for (JsonItemHelper.EnterRoomDurationItem enterRoomDurationItem2 : listLJ) {
                                                String date = enterRoomDurationItem2.getDate();
                                                if (date != null) {
                                                    jLIZJ = TimeUtils.LIZJ(date);
                                                } else {
                                                    jLIZJ = 0;
                                                }
                                                SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                                long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                                FeatureManager.LIZ.getClass();
                                                if (jLIZ < FeatureManager.LJIIIIZZ) {
                                                    arrayList.add(JsonHelper.LJFF(enterRoomDurationItem2));
                                                    enterDurationSum += enterRoomDurationItem2.getEnterDurationSum();
                                                    frequency2 += enterRoomDurationItem2.getFrequency();
                                                }
                                            }
                                            frequency = frequency2;
                                        }
                                        if (frequency != 0) {
                                            DeviceFeatureFilter deviceFeatureFilter2 = DeviceFeatureFilter.b;
                                            DeviceFeatureFilter.p = enterDurationSum / frequency;
                                            IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                                            String string2 = arrayList.toString();
                                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                            iKevaOrSpHelperLJI.put("enter_duration", string2);
                                            FeatureManager.LIZ.LJIILL("avg_enter_room_duration_per_week", Long.valueOf(DeviceFeatureFilter.p), FeatureType.DYNAMIC);
                                            return;
                                        }
                                        return;
                                    }
                                    boolean z5 = C08EE.LIZ;
                                    C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(336));
                                }
                            }
                        });
                        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateFirstFrameLoadDuration$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws ParseException {
                                int frequency;
                                long jLIZJ;
                                ArrayList arrayList = new ArrayList();
                                DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
                                String string = deviceFeatureFilter.LJI().getString("first_frame_load_duration", arrayList.toString());
                                if (string != null) {
                                    boolean z4 = z2;
                                    long j3 = j2;
                                    SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                                    String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                                    List<JsonItemHelper.FirstFrameLoadDurationItem> listLJ = JsonHelper.LJ(string, JsonItemType.FIRST_FRAME_LOAD_DURATION_ITEM);
                                    if ((listLJ instanceof List) && listLJ != null) {
                                        int frequency2 = 0;
                                        long loadDurationSum = 0;
                                        if (!z4) {
                                            frequency = 0;
                                            for (JsonItemHelper.FirstFrameLoadDurationItem firstFrameLoadDurationItem : listLJ) {
                                                if (Intrinsics.areEqual(firstFrameLoadDurationItem.getDate(), strLIZIZ)) {
                                                    firstFrameLoadDurationItem.setFrequency(firstFrameLoadDurationItem.getFrequency() + 1);
                                                    firstFrameLoadDurationItem.setLoadDurationSum(firstFrameLoadDurationItem.getLoadDurationSum() + j3);
                                                    arrayList.add(JsonHelper.LJFF(firstFrameLoadDurationItem));
                                                    frequency2 = 1;
                                                } else {
                                                    arrayList.add(JsonHelper.LJFF(firstFrameLoadDurationItem));
                                                }
                                                loadDurationSum += firstFrameLoadDurationItem.getLoadDurationSum();
                                                frequency += firstFrameLoadDurationItem.getFrequency();
                                            }
                                            if (frequency2 == 0) {
                                                arrayList.add(JsonHelper.LJFF(new JsonItemHelper.FirstFrameLoadDurationItem(strLIZIZ, j3, 1)));
                                                loadDurationSum += j3;
                                                frequency++;
                                            }
                                        } else {
                                            loadDurationSum = 0;
                                            for (JsonItemHelper.FirstFrameLoadDurationItem firstFrameLoadDurationItem2 : listLJ) {
                                                String date = firstFrameLoadDurationItem2.getDate();
                                                if (date != null) {
                                                    jLIZJ = TimeUtils.LIZJ(date);
                                                } else {
                                                    jLIZJ = 0;
                                                }
                                                SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                                long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                                FeatureManager.LIZ.getClass();
                                                if (jLIZ < FeatureManager.LJIIIIZZ) {
                                                    arrayList.add(JsonHelper.LJFF(firstFrameLoadDurationItem2));
                                                    loadDurationSum += firstFrameLoadDurationItem2.getLoadDurationSum();
                                                    frequency2 += firstFrameLoadDurationItem2.getFrequency();
                                                }
                                            }
                                            frequency = frequency2;
                                        }
                                        if (frequency != 0) {
                                            DeviceFeatureFilter deviceFeatureFilter2 = DeviceFeatureFilter.b;
                                            DeviceFeatureFilter.q = loadDurationSum / frequency;
                                            IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                                            String string2 = arrayList.toString();
                                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                            iKevaOrSpHelperLJI.put("first_frame_load_duration", string2);
                                            FeatureManager.LIZ.LJIILL("first_frame_load_duration_avg_in_week", Long.valueOf(DeviceFeatureFilter.q), FeatureType.DYNAMIC);
                                            return;
                                        }
                                        return;
                                    }
                                    boolean z5 = C08EE.LIZ;
                                    C08EE.LIZLLL(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(337));
                                }
                            }
                        });
                        LJIIL(true);
                        B = false;
                        s.clear();
                        C393701Ye c393701Ye = H;
                        if (c393701Ye != null) {
                            c393701Ye.LIZIZ(true, null, null, null, fValueOf, fValueOf, null, null);
                        }
                        FeatureManager featureManager3 = FeatureManager.LIZ;
                        featureManager3.removeFeature("cpu_rate_in_last_minute");
                        featureManager3.removeFeature("stall_ui_rate_in_last_minute");
                        featureManager3.removeFeature("stall_video_rate_in_last_minute");
                        featureManager3.removeFeature("live_loading_show_num");
                        featureManager3.removeFeature("performance_report_count");
                        LJIIJ(true);
                        TTExecutors.getNormalExecutor().submit(new DeviceFeatureFilter$updateFirstRoomPerformance$1(true));
                        return;
                    }
                    return;
                }
                if (eventName.equals("livesdk_live_duration")) {
                    LJIILIIL(true);
                    if (v) {
                        AbstractC918200ZtP.LJFF("stall_room_count_in_last_minute", y, 1, u);
                        v = false;
                    }
                    if (CollectionsKt___CollectionsKt.sumOfInt(f) != 0) {
                        FeatureManager.LIZ.LJIILL("pre_room_video_ui_total_stall_rate_avg", Float.valueOf(CollectionsKt___CollectionsKt.sumOfFloat(e) / CollectionsKt___CollectionsKt.sumOfInt(r3)), FeatureType.DYNAMIC);
                    }
                    TTExecutors.getNormalExecutor().submit(new DeviceFeatureFilter$updateStallSp$1(true));
                    FeatureManager.LIZ.removeFeature("room_loading_show_num");
                    return;
                }
                return;
            }
            if (eventName.equals("livesdk_first_frame_duration") && (str = params.get("duration")) != null) {
                FeatureManager.LIZ.LJIILL("first_frame_load_duration", Long.valueOf(Long.parseLong(str)), FeatureType.DYNAMIC);
                DeviceFeatureFilter deviceFeatureFilter = b;
                final long j3 = Long.parseLong(str);
                deviceFeatureFilter.getClass();
                TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter$updateFirstFrameLoadDuration$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws ParseException {
                        int frequency;
                        long jLIZJ;
                        ArrayList arrayList = new ArrayList();
                        DeviceFeatureFilter deviceFeatureFilter2 = DeviceFeatureFilter.b;
                        String string = deviceFeatureFilter2.LJI().getString("first_frame_load_duration", arrayList.toString());
                        if (string != null) {
                            boolean z4 = z3;
                            long j32 = j3;
                            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
                            String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
                            List<JsonItemHelper.FirstFrameLoadDurationItem> listLJ = JsonHelper.LJ(string, JsonItemType.FIRST_FRAME_LOAD_DURATION_ITEM);
                            if ((listLJ instanceof List) && listLJ != null) {
                                int frequency2 = 0;
                                long loadDurationSum = 0;
                                if (!z4) {
                                    frequency = 0;
                                    for (JsonItemHelper.FirstFrameLoadDurationItem firstFrameLoadDurationItem : listLJ) {
                                        if (Intrinsics.areEqual(firstFrameLoadDurationItem.getDate(), strLIZIZ)) {
                                            firstFrameLoadDurationItem.setFrequency(firstFrameLoadDurationItem.getFrequency() + 1);
                                            firstFrameLoadDurationItem.setLoadDurationSum(firstFrameLoadDurationItem.getLoadDurationSum() + j32);
                                            arrayList.add(JsonHelper.LJFF(firstFrameLoadDurationItem));
                                            frequency2 = 1;
                                        } else {
                                            arrayList.add(JsonHelper.LJFF(firstFrameLoadDurationItem));
                                        }
                                        loadDurationSum += firstFrameLoadDurationItem.getLoadDurationSum();
                                        frequency += firstFrameLoadDurationItem.getFrequency();
                                    }
                                    if (frequency2 == 0) {
                                        arrayList.add(JsonHelper.LJFF(new JsonItemHelper.FirstFrameLoadDurationItem(strLIZIZ, j32, 1)));
                                        loadDurationSum += j32;
                                        frequency++;
                                    }
                                } else {
                                    loadDurationSum = 0;
                                    for (JsonItemHelper.FirstFrameLoadDurationItem firstFrameLoadDurationItem2 : listLJ) {
                                        String date = firstFrameLoadDurationItem2.getDate();
                                        if (date != null) {
                                            jLIZJ = TimeUtils.LIZJ(date);
                                        } else {
                                            jLIZJ = 0;
                                        }
                                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                                        long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                                        FeatureManager.LIZ.getClass();
                                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                                            arrayList.add(JsonHelper.LJFF(firstFrameLoadDurationItem2));
                                            loadDurationSum += firstFrameLoadDurationItem2.getLoadDurationSum();
                                            frequency2 += firstFrameLoadDurationItem2.getFrequency();
                                        }
                                    }
                                    frequency = frequency2;
                                }
                                if (frequency != 0) {
                                    DeviceFeatureFilter deviceFeatureFilter22 = DeviceFeatureFilter.b;
                                    DeviceFeatureFilter.q = loadDurationSum / frequency;
                                    IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                                    String string2 = arrayList.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    iKevaOrSpHelperLJI.put("first_frame_load_duration", string2);
                                    FeatureManager.LIZ.LJIILL("first_frame_load_duration_avg_in_week", Long.valueOf(DeviceFeatureFilter.q), FeatureType.DYNAMIC);
                                    return;
                                }
                                return;
                            }
                            boolean z5 = C08EE.LIZ;
                            C08EE.LIZLLL(deviceFeatureFilter2.a, AFLambdaS320S0000000_22.get$arr$(337));
                        }
                    }
                });
            }
        }
    }

    public static void LJIIJJI(String str, float f2, LongSparseArray longSparseArray) {
        longSparseArray.put(u, Float.valueOf(f2));
        float fFloatValue = 0.0f;
        for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
            long jKeyAt = longSparseArray.keyAt(i2);
            if (u - jKeyAt > 60000) {
                longSparseArray.removeAt(i2);
            } else {
                Object obj = longSparseArray.get(jKeyAt);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                fFloatValue += ((Number) obj).floatValue();
            }
        }
        FeatureManager.LIZ.LJIILL(str, Float.valueOf(fFloatValue / longSparseArray.size()), FeatureType.DYNAMIC);
    }
}
