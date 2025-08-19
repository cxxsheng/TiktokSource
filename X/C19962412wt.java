package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SmartShowTimeStrategyConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19962412wt extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4012t = 0;
    public boolean e;
    public SmartShowTimeStrategyConfig f;
    public SmartService g;
    public C131T h;
    public int i;
    public int j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f4013m;
    public long n;
    public ScheduledFuture<?> o;
    public final RunnableC19956212vt p;
    public SmartOutputData q;
    public boolean r;
    public boolean s;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.q;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.12vt] */
    public C19962412wt() {
        super("smart_show_time_strategy");
        this.l = 120000L;
        this.f4013m = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.n = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.p = new Runnable() { // from class: X.12vt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    Aweme awemeLIZLLL = null;
                    SmartInputData smartInputData = new SmartInputData(0, 1, null);
                    this.a.getClass();
                    MLCommonService.Companion.getClass();
                    InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
                    if (awemeAdapter != null) {
                        awemeLIZLLL = ((C19895012m1) awemeAdapter).LIZLLL();
                    }
                    smartInputData.LJII = awemeLIZLLL;
                    this.a.LJIILJJIL(smartInputData);
                }
            }
        };
    }

    public final void LJIILJJIL(SmartInputData smartInputData) {
        final long jCurrentTimeMillis;
        Map<String, Object> mapImportantMap;
        if (C20011013Bh.LIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        SmartShowTimeStrategyConfig smartShowTimeStrategyConfig = this.f;
        if (smartShowTimeStrategyConfig != null && smartShowTimeStrategyConfig.getUseHistoryInfo() && (mapImportantMap = smartInputData.importantMap()) != null) {
            mapImportantMap.put("show", Integer.valueOf(C19935512sY.LIZ("show")));
            mapImportantMap.put("click", Integer.valueOf(C19935512sY.LIZ("click")));
            mapImportantMap.put("close", Integer.valueOf(C19935512sY.LIZ("close")));
            mapImportantMap.put("continue_close", Integer.valueOf(C19935512sY.LIZ("continue_close")));
        }
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.runAsync(smartInputData, new SmartService.Callback() { // from class: X.12wv
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    int errorCode;
                    boolean zSuccess;
                    String label;
                    C131T c131t;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (smartOutputData != null) {
                        errorCode = smartOutputData.getErrorCode();
                        zSuccess = smartOutputData.success();
                    } else {
                        errorCode = -4;
                        zSuccess = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("runAsync duration:");
                    sb.append(jCurrentTimeMillis2);
                    sb.append(", errCode:");
                    sb.append(errorCode);
                    sb.append(", success:");
                    sb.append(zSuccess);
                    sb.append(", label:");
                    if (smartOutputData != null) {
                        label = smartOutputData.getLabel();
                    } else {
                        label = null;
                    }
                    sb.append(label);
                    StringBuilderCache.release(sb);
                    C19962412wt c19962412wt = this;
                    if (c19962412wt.r) {
                        c19962412wt.LJIIIIZZ(smartOutputData);
                    }
                    if (zSuccess && smartOutputData != null) {
                        this.q = smartOutputData;
                    }
                    SmartShowTimeStrategyConfig smartShowTimeStrategyConfig2 = this.f;
                    if (smartShowTimeStrategyConfig2 != null && smartShowTimeStrategyConfig2.getRealFeatureKeys() != null && (c131t = this.h) != null) {
                        c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) {
        Aweme awemeLIZLLL;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        MLCommonService.Companion.getClass();
        InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
        String aid = null;
        if (awemeAdapter != null && (awemeLIZLLL = ((C19895012m1) awemeAdapter).LIZLLL()) != null) {
            aid = awemeLIZLLL.getAid();
        }
        InputFeaturesConfig realConfig = monitorData.LIZ.getRealConfig();
        if (realConfig != null && realConfig.getFeatureFilterKeys() != null) {
            C19956312vu.LIZIZ(monitorData, realExtData, C199875132g.LJFF(C19948912ui.LIZ(String.valueOf(aid)), null));
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19948512ue LIZLLL(java.lang.String r13, X.C19948512ue r14) {
        /*
            r12 = this;
            java.lang.String r0 = "method"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "getSignInSensitive"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r0)
            if (r0 == 0) goto L91
            X.12ue r2 = new X.12ue
            r2.<init>()
            boolean r0 = X.C19962712ww.LIZIZ
            r7 = 1
            if (r0 != 0) goto L2c
            com.bytedance.ies.abmock.ABManager r6 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r8 = "sensitive_portrait_experiment"
            r9 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SensitivePortraitConfig> r10 = com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SensitivePortraitConfig.class
            r11 = 0
            java.lang.Object r0 = r6.getValueSafely(r7, r8, r9, r10, r11)
            com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SensitivePortraitConfig r0 = (com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SensitivePortraitConfig) r0
            X.C19962712ww.LIZ = r0
            X.C19962712ww.LIZIZ = r7
        L2c:
            com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SensitivePortraitConfig r6 = X.C19962712ww.LIZ
            if (r6 == 0) goto L8f
            X.12rW r0 = com.ss.android.portrait.api.PortraitCenterService.LJIIJ
            r0.getClass()
            com.ss.android.portrait.api.PortraitCenterService r1 = X.C19929112rW.LIZ()
            java.lang.String r0 = "long_sign_in_pop_show_cnt_30d"
            java.lang.String r0 = r1.LIZJ(r0)
            r5 = 0
            float r4 = X.C1760160vnP.LIZIZ(r5, r0)
            com.ss.android.portrait.api.PortraitCenterService r1 = X.C19929112rW.LIZ()
            java.lang.String r0 = "long_sign_in_pop_click_rate_30d"
            java.lang.String r0 = r1.LIZJ(r0)
            float r3 = X.C1760160vnP.LIZIZ(r5, r0)
            com.ss.android.portrait.api.PortraitCenterService r1 = X.C19929112rW.LIZ()
            java.lang.String r0 = "long_sign_in_pop_close_rate_30d"
            java.lang.String r0 = r1.LIZJ(r0)
            float r1 = X.C1760160vnP.LIZIZ(r5, r0)
            float r0 = r6.getShowCntThreshold()
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L82
            float r0 = r6.getClickRatioThreshold()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L78
            float r0 = r6.getCloseRatioThreshold()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L82
        L78:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r7)
            java.lang.String r0 = "is_sensitive"
            r2.LJIIJJI(r1, r0)
            return r2
        L82:
            java.lang.String r0 = "continue_close"
            int r1 = X.C19935512sY.LIZ(r0)
            int r0 = r6.getContinueCloseThreshold()
            if (r1 < r0) goto L8f
            goto L78
        L8f:
            r7 = 0
            goto L78
        L91:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19962412wt.LIZLLL(java.lang.String, X.12ue):X.12ue");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        List<String> triggerEventType;
        SmartShowTimeStrategyConfig smartShowTimeStrategyConfig;
        int i;
        ScheduledFuture<?> scheduledFuture;
        Intrinsics.checkNotNullParameter(event, "event");
        String strLJIIIZ = null;
        switch (event.hashCode()) {
            case -1704536429:
                if (event.equals("play_first_frame")) {
                    if (this.i == 2 && (scheduledFuture = this.o) != null) {
                        scheduledFuture.cancel(false);
                    }
                    SmartShowTimeStrategyConfig smartShowTimeStrategyConfig2 = this.f;
                    if (smartShowTimeStrategyConfig2 != null && (triggerEventType = smartShowTimeStrategyConfig2.getTriggerEventType()) != null && c19948512ue != null && c19948512ue.LJIIIZ("enterType") != null) {
                        if (CollectionsKt___CollectionsKt.contains(triggerEventType, c19948512ue.LJIIIZ("enterType")) || triggerEventType.contains("all")) {
                            SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType"));
                            if (enable() && (smartShowTimeStrategyConfig = this.f) != null) {
                                int i2 = smartShowTimeStrategyConfig.skipCount;
                                if (i2 > 0 && (i = this.j) < i2) {
                                    this.j = i + 1;
                                    break;
                                } else {
                                    if (smartShowTimeStrategyConfig.runTimeGap > 0) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        if (jCurrentTimeMillis - this.k >= smartShowTimeStrategyConfig.runTimeGap) {
                                            this.k = jCurrentTimeMillis;
                                        }
                                    }
                                    int i3 = this.i;
                                    if (i3 != 0) {
                                        if (i3 == 2) {
                                            this.o = C20010613Bd.LIZ().scheduleWithFixedDelay(this.p, 0L, this.f4013m, TimeUnit.MILLISECONDS);
                                            break;
                                        }
                                    } else {
                                        LJIILJJIL(smartInputDataLJFF);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case -1052297754:
                if (event.equals("long_sign_in_pop_show")) {
                    if (c19948512ue != null) {
                        strLJIIIZ = c19948512ue.LJIIIZ(Scene.SCENE_SERVICE);
                    }
                    if (Intrinsics.areEqual(strLJIIIZ, "feed")) {
                        C19935512sY.LIZLLL("show");
                        break;
                    }
                }
                break;
            case 1032536588:
                if (event.equals("app_background")) {
                    if (AppMonitor.INSTANCE.isAppBackground()) {
                        ScheduledFuture<?> scheduledFuture2 = this.o;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                            break;
                        }
                    } else if (this.i == 1) {
                        this.o = C20010613Bd.LIZ().scheduleWithFixedDelay(this.p, 0L, this.l, TimeUnit.MILLISECONDS);
                        break;
                    }
                }
                break;
            case 1723844543:
                if (event.equals("long_sign_in_pop_click")) {
                    if (c19948512ue != null) {
                        strLJIIIZ = c19948512ue.LJIIIZ(Scene.SCENE_SERVICE);
                    }
                    if (Intrinsics.areEqual(strLJIIIZ, "feed")) {
                        String strLJIIIZ2 = c19948512ue.LJIIIZ("position");
                        if (Intrinsics.areEqual(strLJIIIZ2, "3")) {
                            C19935512sY.LIZLLL("click");
                            break;
                        } else if (Intrinsics.areEqual(strLJIIIZ2, "4")) {
                            C19935512sY.LIZLLL("close");
                            break;
                        }
                    }
                }
                break;
        }
    }
}
