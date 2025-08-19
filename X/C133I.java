package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SmartAssistantConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.133I, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C133I extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int G = 0;
    public int A;
    public ScheduledFuture<?> B;
    public final C133L C;
    public long D;
    public boolean E;
    public int F;
    public boolean e;
    public SmartAssistantConfig f;
    public SmartService g;
    public C131T h;
    public int i;
    public int j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f4051m;
    public long n;
    public ScheduledFuture<?> o;
    public final RunnableC19956112vs p;
    public SmartOutputData q;
    public boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public int f4052t;
    public double u;
    public int v;
    public int w;
    public long x;
    public long y;
    public boolean z;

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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.12vs] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.133L] */
    public C133I() {
        super("smart_assistant_service");
        this.l = 120000L;
        this.f4051m = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.n = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.p = new Runnable() { // from class: X.12vs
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
        this.u = 0.8d;
        this.x = 180000L;
        this.y = 120000L;
        this.A = 2;
        this.C = new Runnable() { // from class: X.133L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    C133I c133i = this.a;
                    if (c133i.E) {
                        c133i.x *= c133i.A;
                        i = 1;
                    } else {
                        i = 2;
                    }
                    c133i.F = i;
                    ScheduledFuture<?> scheduledFuture = c133i.B;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                }
            }
        };
        this.D = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public final void LJIILJJIL(SmartInputData smartInputData) {
        final long jCurrentTimeMillis;
        long j;
        boolean z;
        if (C20011013Bh.LIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        int i = this.f4052t;
        if (i == 0) {
            j = this.y;
        } else {
            j = this.x;
        }
        long j2 = this.s + j;
        long j3 = this.k;
        if (j2 <= j3) {
            this.s = j3;
            z = true;
            this.f4052t = i + 1;
        } else {
            z = false;
        }
        Map<String, Object> mapImportantMap = smartInputData.importantMap();
        if (mapImportantMap != null) {
            mapImportantMap.put("high_score_cnt", Integer.valueOf(this.v));
            mapImportantMap.put("low_score_cnt", Integer.valueOf(this.w));
            mapImportantMap.put("is_last_predict", Boolean.valueOf(z));
            if (this.z) {
                mapImportantMap.put("strategy_opt_mode", Integer.valueOf(this.F));
            }
        }
        if (z) {
            this.v = 0;
            this.w = 0;
        }
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.runAsync(smartInputData, new SmartService.Callback() { // from class: X.133K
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
                    C133I c133i = this;
                    if (c133i.r) {
                        c133i.LJIIIIZZ(smartOutputData);
                    }
                    if (zSuccess && smartOutputData != null) {
                        this.q = smartOutputData;
                        if (smartOutputData.getValue() != null) {
                            C133I c133i2 = this;
                            if (r0.floatValue() >= c133i2.u) {
                                c133i2.v++;
                            } else {
                                c133i2.w++;
                            }
                        }
                    }
                    SmartAssistantConfig smartAssistantConfig = this.f;
                    if (smartAssistantConfig != null && smartAssistantConfig.getRealFeatureKeys() != null && (c131t = this.h) != null) {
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

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        List<String> triggerEventType;
        SmartAssistantConfig smartAssistantConfig;
        int i;
        ScheduledFuture<?> scheduledFuture;
        ScheduledFuture<?> scheduledFuture2;
        Intrinsics.checkNotNullParameter(event, "event");
        int iHashCode = event.hashCode();
        if (iHashCode != -2039541956) {
            if (iHashCode != -1704536429) {
                if (iHashCode == 1032536588 && event.equals("app_background")) {
                    if (AppMonitor.INSTANCE.isAppBackground()) {
                        ScheduledFuture<?> scheduledFuture3 = this.o;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        if (this.z && (scheduledFuture2 = this.B) != null) {
                            scheduledFuture2.cancel(false);
                            return;
                        }
                        return;
                    }
                    this.s = System.currentTimeMillis();
                    this.v = 0;
                    this.w = 0;
                    if (this.i == 1) {
                        this.o = C20010613Bd.LIZ().scheduleWithFixedDelay(this.p, 0L, this.l, TimeUnit.MILLISECONDS);
                    }
                    if (!this.z) {
                        return;
                    }
                    this.F = 0;
                    this.E = false;
                    this.B = C20010613Bd.LIZ().schedule(this.C, this.D, TimeUnit.MILLISECONDS);
                    return;
                }
                return;
            }
            if (!event.equals("play_first_frame")) {
                return;
            }
            if (this.i == 2 && (scheduledFuture = this.o) != null) {
                scheduledFuture.cancel(false);
            }
            SmartAssistantConfig smartAssistantConfig2 = this.f;
            if (smartAssistantConfig2 == null || (triggerEventType = smartAssistantConfig2.getTriggerEventType()) == null || c19948512ue == null || c19948512ue.LJIIIZ("enterType") == null) {
                return;
            }
            if (!CollectionsKt___CollectionsKt.contains(triggerEventType, c19948512ue.LJIIIZ("enterType")) && !triggerEventType.contains("all")) {
                return;
            }
            SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType"));
            if (!enable() || (smartAssistantConfig = this.f) == null) {
                return;
            }
            int i2 = smartAssistantConfig.skipCount;
            if (i2 > 0 && (i = this.j) < i2) {
                this.j = i + 1;
                return;
            }
            if (smartAssistantConfig.runTimeGap > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.k < smartAssistantConfig.runTimeGap) {
                    return;
                } else {
                    this.k = jCurrentTimeMillis;
                }
            }
            int i3 = this.i;
            if (i3 != 0) {
                if (i3 != 2) {
                    return;
                }
                this.o = C20010613Bd.LIZ().scheduleWithFixedDelay(this.p, 0L, this.f4051m, TimeUnit.MILLISECONDS);
                return;
            }
            LJIILJJIL(smartInputDataLJFF);
            return;
        }
        if (!event.equals("task_page_visible")) {
            return;
        }
        this.E = true;
    }
}
