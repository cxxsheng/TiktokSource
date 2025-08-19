package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.app_exit.SmartAppUseInterestConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.132T, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C132T extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int s = 0;
    public boolean e;
    public SmartAppUseInterestConfig f;
    public SmartService g;
    public C131T h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f4042m;
    public long n;
    public long o;
    public long p;
    public ScheduledFuture<?> q;
    public final C132U r;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.k || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.132U] */
    public C132T() {
        super("smart_app_use_interest");
        this.n = 120000L;
        this.o = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.p = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.r = new Runnable() { // from class: X.132U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    SmartInputData smartInputData = new SmartInputData(0, 1, null);
                    smartInputData.LJII = C19948912ui.LJ();
                    final C132T c132t = this.a;
                    c132t.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.132W
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) {
                            C131T c131t;
                            SmartAppUseInterestConfig smartAppUseInterestConfig = c132t.f;
                            if (smartAppUseInterestConfig != null && smartAppUseInterestConfig.getRealFeatureKeys() != null && (c131t = c132t.h) != null) {
                                c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                            }
                        }
                    });
                }
            }
        };
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) {
        String aid;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        Aweme awemeLJ = C19948912ui.LJ();
        if (awemeLJ != null) {
            aid = awemeLJ.getAid();
        } else {
            aid = null;
        }
        monitorData.getClass();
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
        ScheduledFuture<?> scheduledFuture;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "play_first_frame")) {
            if (this.i == 2 && (scheduledFuture = this.q) != null) {
                scheduledFuture.cancel(false);
            }
            SmartAppUseInterestConfig smartAppUseInterestConfig = this.f;
            if (smartAppUseInterestConfig != null && (triggerEventType = smartAppUseInterestConfig.getTriggerEventType()) != null && c19948512ue != null && c19948512ue.LJIIIZ("enterType") != null) {
                if (CollectionsKt___CollectionsKt.contains(triggerEventType, c19948512ue.LJIIIZ("enterType")) || triggerEventType.contains("all")) {
                    SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType"));
                    int i = this.i;
                    if (i != 0) {
                        if (i == 2) {
                            this.q = C20010613Bd.LIZ().scheduleWithFixedDelay(this.r, 0L, this.o, TimeUnit.MILLISECONDS);
                            return;
                        }
                        return;
                    }
                    LJIIJJI(0L, smartInputDataLJFF, new SmartService.Callback() { // from class: X.132V
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) {
                            C131T c131t;
                            SmartAppUseInterestConfig smartAppUseInterestConfig2 = this.LIZ.f;
                            if (smartAppUseInterestConfig2 != null && smartAppUseInterestConfig2.getRealFeatureKeys() != null && (c131t = this.LIZ.h) != null) {
                                c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(event, "app_background")) {
            return;
        }
        if (AppMonitor.INSTANCE.isAppBackground()) {
            ScheduledFuture<?> scheduledFuture2 = this.q;
            if (scheduledFuture2 == null) {
                return;
            }
            scheduledFuture2.cancel(false);
            return;
        }
        if (this.i != 1) {
            return;
        }
        this.q = C20010613Bd.LIZ().scheduleWithFixedDelay(this.r, 0L, this.n, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(long r12, final com.ss.ugc.clientai.core.api.SmartInputData r14, final com.ss.ugc.clientai.core.api.SmartService.Callback r15) {
        /*
            r11 = this;
            if (r14 == 0) goto L1b
            boolean r2 = r11.enable()
            r0 = 0
            r7 = 1
            if (r2 == 0) goto L1b
            com.ss.android.ugc.aweme.ml.impl.app_exit.SmartAppUseInterestConfig r6 = r11.f
            if (r6 == 0) goto L1b
            int r3 = r6.skipCount
            if (r3 <= 0) goto L22
            int r2 = r11.j
            if (r2 >= r3) goto L22
            int r0 = r2 + 1
            r11.j = r0
        L1b:
            if (r15 == 0) goto L21
            r0 = 0
            r15.onSmartResult(r0)
        L21:
            return
        L22:
            long r2 = r6.runTimeGap
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L38
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r11.l
            long r9 = r2 - r4
            long r4 = r6.runTimeGap
            int r8 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r8 < 0) goto L1b
            r11.l = r2
        L38:
            com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig r4 = r6.getFilters()
            r3 = 0
            if (r4 == 0) goto L4f
            X.0vnN r2 = com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig.Companion
            r2.getClass()
            boolean r2 = X.C1760140vnN.LIZ(r4)
            if (r2 != 0) goto L4d
            r11.k = r7
            goto L1b
        L4d:
            r11.k = r3
        L4f:
            long r2 = r11.f4042m
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L56
            r12 = r2
        L56:
            boolean r2 = X.C20011013Bh.LIZ
            if (r2 == 0) goto L5e
            long r0 = java.lang.System.currentTimeMillis()
        L5e:
            com.ss.ugc.clientai.core.api.SmartService r3 = r11.g
            if (r3 == 0) goto L6a
            X.12y7 r2 = new X.12y7
            r2.<init>()
            r3.LJIIJJI(r12, r14, r2)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C132T.LJIIJJI(long, com.ss.ugc.clientai.core.api.SmartInputData, com.ss.ugc.clientai.core.api.SmartService$Callback):void");
    }
}
