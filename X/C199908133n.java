package X;

import com.ss.android.ugc.aweme.ml.impl.art_score.SmartArtScoreConfigV2;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.133n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199908133n extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4057t = 0;
    public boolean e;
    public SmartArtScoreConfigV2 f;
    public SmartService g;
    public int h;
    public long i;
    public long j;
    public long k;
    public List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public List<String> f4058m;
    public List<String> n;
    public boolean o;
    public boolean p;
    public final C199910133p q;
    public ScheduledFuture<?> r;
    public final RunnableC199907133m s;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.133m] */
    public C199908133n() {
        super("smart_art_score_service_v2");
        this.j = 500L;
        this.k = 30000L;
        this.q = new C199910133p(0);
        this.s = new Runnable() { // from class: X.133m
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
            
                if (X.C1760140vnN.LIZ(r1) == false) goto L13;
             */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r11 = this;
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    boolean r0 = r0.isAppBackground()
                    if (r0 != 0) goto L30
                    X.133n r5 = r11.a
                    boolean r0 = r5.enable()
                    r7 = 0
                    r6 = 1
                    if (r0 == 0) goto L22
                    com.ss.android.ugc.aweme.ml.impl.art_score.SmartArtScoreConfigV2 r10 = r5.f
                    if (r10 == 0) goto L22
                    int r1 = r10.skipCount
                    if (r1 <= 0) goto L31
                    int r0 = r5.h
                    if (r0 >= r1) goto L31
                    int r0 = r0 + 1
                    r5.h = r0
                L22:
                    X.133p r0 = r5.q
                    boolean r0 = r0.LIZJ
                    if (r0 == 0) goto L30
                    X.0jEs r0 = X.C1277470jEs.b
                    r0.getClass()
                    X.C1277470jEs.LJIIJ()
                L30:
                    return
                L31:
                    long r0 = r10.runTimeGap
                    r3 = 0
                    int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                    if (r2 <= 0) goto L49
                    long r2 = java.lang.System.currentTimeMillis()
                    long r0 = r5.i
                    long r8 = r2 - r0
                    long r0 = r10.runTimeGap
                    int r4 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                    if (r4 < 0) goto L22
                    r5.i = r2
                L49:
                    com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig r1 = r10.getFilters()
                    if (r1 == 0) goto L5b
                    X.0vnN r0 = com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig.Companion
                    r0.getClass()
                    boolean r0 = X.C1760140vnN.LIZ(r1)
                    if (r0 != 0) goto L5b
                    goto L22
                L5b:
                    X.133p r0 = r5.q
                    boolean r0 = r0.LIZJ
                    if (r0 == 0) goto L69
                    X.0jEs r0 = X.C1277470jEs.b
                    r0.getClass()
                    X.C1277470jEs.LJIIJJI()
                L69:
                    com.ss.ugc.clientai.core.api.SmartInputData r4 = new com.ss.ugc.clientai.core.api.SmartInputData
                    r0 = 0
                    r4.<init>(r7, r6, r0)
                    boolean r0 = r5.p
                    if (r0 == 0) goto L84
                    java.util.Map r2 = r4.LIZLLL()
                    int r0 = r5.LJIILJJIL()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "current_scene"
                    r2.put(r0, r1)
                L84:
                    com.ss.ugc.clientai.core.api.SmartService r3 = r5.g
                    if (r3 == 0) goto L30
                    long r1 = r5.j
                    X.131Q r0 = new X.131Q
                    r0.<init>()
                    r3.LJIIJJI(r1, r4, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC199907133m.run():void");
            }
        };
    }

    public final void LJIILL() {
        this.r = C20010613Bd.LIZ().scheduleWithFixedDelay(this.s, 0L, this.k, TimeUnit.MILLISECONDS);
    }

    public final int LJIILJJIL() {
        int i;
        int i2;
        int i3;
        int i4;
        C199910133p c199910133p = this.q;
        boolean z = c199910133p.LIZIZ;
        int i5 = 0;
        if (c199910133p.LIZJ) {
            i = 2;
        } else {
            i = 0;
        }
        int i6 = (z ? 1 : 0) + i;
        if (c199910133p.LIZLLL) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        int i7 = i6 + i2;
        if (c199910133p.LJ) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        int i8 = i7 + i3;
        if (c199910133p.LJFF) {
            i4 = 16;
        } else {
            i4 = 0;
        }
        int i9 = i8 + i4;
        if (c199910133p.LJI) {
            i5 = 32;
        }
        return i9 + i5;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        InputFeaturesConfig realConfig = monitorData.LIZ.getRealConfig();
        if (realConfig == null || realConfig.getFeatureFilterKeys() == null) {
            return true;
        }
        SmartInputData smartInputData = new SmartInputData(0, 1, null);
        if (this.p) {
            smartInputData.LIZLLL().put("current_scene", Integer.valueOf(LJIILJJIL()));
        }
        C19956312vu.LIZIZ(monitorData, realExtData, smartInputData);
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013b  */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r8, X.C19948512ue r9) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199908133n.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }
}
