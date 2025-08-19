package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMTCFConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.playerkit.model.meta.PlayTimeInfo;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12yL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19971412yL extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int s = 0;
    public boolean e;
    public SmartMTCFConfig f;
    public SmartService g;
    public C131T h;
    public int i;
    public boolean j;
    public long k;
    public Object l;

    /* renamed from: m, reason: collision with root package name */
    public long f4025m;
    public final String n;
    public final float o;
    public final float p;
    public String q;
    public PlayTimeInfo r;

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
        if (this.j || (smartService = this.g) == null) {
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

    public C19971412yL() {
        super("smart_multi_task_client_feeds");
        this.l = 0;
        this.n = "play_time_prob_dist";
        this.o = 0.9999f;
        this.p = 1.0E-4f;
    }

    public final boolean LJIILJJIL(SmartInputData smartInputData) {
        SmartMTCFConfig smartMTCFConfig;
        int i;
        if (!enable() || (smartMTCFConfig = this.f) == null) {
            return true;
        }
        int i2 = smartMTCFConfig.skipCount;
        if (i2 > 0 && (i = this.i) < i2) {
            this.i = i + 1;
            return true;
        }
        if (smartMTCFConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.k < smartMTCFConfig.runTimeGap) {
                return true;
            }
            this.k = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartMTCFConfig.getFilters();
        if (filters != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.j = true;
                return true;
            }
            this.j = false;
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        long jCurrentTimeMillis;
        SmartOutputData smartOutputDataRunSync = null;
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            boolean z = C20011013Bh.LIZ;
            if (z) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartOutputDataRunSync = smartService.runSync(smartInputData);
            }
            if (z) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runSync end cost:");
                sb.append(jCurrentTimeMillis2);
                sb.append(" result:");
                sb.append(smartOutputDataRunSync);
                sb.append(" extInputs:");
                sb.append(C199875132g.LJIIJ(smartInputData));
                StringBuilderCache.release(sb);
            }
        }
        return smartOutputDataRunSync;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        Object obj = this.l;
        InputFeaturesConfig realConfig = monitorData.LIZ.getRealConfig();
        if (realConfig != null && realConfig.getFeatureFilterKeys() != null) {
            C19956312vu.LIZIZ(monitorData, realExtData, C199875132g.LJFF(C19948912ui.LIZ(String.valueOf(obj)), null));
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, final C19948512ue c19948512ue) {
        String aid;
        String nickname;
        Aweme awemeLIZ;
        User author;
        Aweme awemeLIZ2;
        List<String> triggerEventType;
        SmartMTCFConfig smartMTCFConfig;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "play_first_frame")) {
            SmartMTCFConfig smartMTCFConfig2 = this.f;
            if (smartMTCFConfig2 != null && (triggerEventType = smartMTCFConfig2.getTriggerEventType()) != null && c19948512ue != null && c19948512ue.LJIIIZ("enterType") != null) {
                if (CollectionsKt___CollectionsKt.contains(triggerEventType, c19948512ue.LJIIIZ("enterType")) || triggerEventType.contains("all")) {
                    SmartMTCFConfig smartMTCFConfig3 = this.f;
                    if ((smartMTCFConfig3 != null && smartMTCFConfig3.getOpenForTrack()) || ((smartMTCFConfig = this.f) != null && smartMTCFConfig.getTriggerByDefault())) {
                        runAsync(C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType")), new SmartService.Callback() { // from class: X.12vy
                            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                            public final void onSmartResult(SmartOutputData smartOutputData) {
                                String aid2;
                                String strLJIIIZ;
                                String strLJIIIZ2;
                                String strLJIIIZ3;
                                C131T c131t;
                                String aid3;
                                SmartMTCFConfig smartMTCFConfig4 = this.LIZ.f;
                                if (smartMTCFConfig4 != null && smartMTCFConfig4.getConvertCurveForTest()) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    C19948512ue c19948512ue2 = new C19948512ue();
                                    Aweme awemeLIZ3 = C19947612uV.LIZ(c19948512ue);
                                    if (awemeLIZ3 == null || (aid2 = awemeLIZ3.getAid()) == null) {
                                        aid2 = "";
                                    }
                                    c19948512ue2.LJIIJJI(aid2, "awemeId");
                                    C19948512ue c19948512ueLIZLLL = this.LIZ.LIZLLL("getCurveParam", c19948512ue2);
                                    String aid4 = null;
                                    if (c19948512ueLIZLLL != null) {
                                        strLJIIIZ = c19948512ueLIZLLL.LJIIIZ("gamma");
                                        strLJIIIZ2 = c19948512ueLIZLLL.LJIIIZ("beta");
                                        strLJIIIZ3 = c19948512ueLIZLLL.LJIIIZ("eta");
                                    } else {
                                        strLJIIIZ = null;
                                        strLJIIIZ2 = null;
                                        strLJIIIZ3 = null;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("runAsync aid:");
                                    Aweme awemeLIZ4 = C19947612uV.LIZ(c19948512ue);
                                    if (awemeLIZ4 != null) {
                                        aid4 = awemeLIZ4.getAid();
                                    }
                                    sb.append(aid4);
                                    sb.append(", gamma:");
                                    sb.append(strLJIIIZ);
                                    sb.append(", beta:");
                                    sb.append(strLJIIIZ2);
                                    sb.append(", eta:");
                                    sb.append(strLJIIIZ3);
                                    sb.append(" cost:");
                                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    StringBuilderCache.release(sb);
                                    if (strLJIIIZ != null && strLJIIIZ2 != null && strLJIIIZ3 != null && (c131t = this.LIZ.h) != null) {
                                        C19948512ue c19948512ue3 = c19948512ue;
                                        ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
                                        Aweme awemeLIZ5 = C19947612uV.LIZ(c19948512ue3);
                                        if (awemeLIZ5 == null || (aid3 = awemeLIZ5.getAid()) == null) {
                                            aid3 = "";
                                        }
                                        concurrentHashMapLIZLLL.put("aid_0_curve", aid3);
                                        concurrentHashMapLIZLLL.put("aid_0_curve_gamma", strLJIIIZ);
                                        concurrentHashMapLIZLLL.put("aid_0_curve_beta", strLJIIIZ2);
                                        concurrentHashMapLIZLLL.put("aid_0_curve_eta", strLJIIIZ3);
                                        concurrentHashMapLIZLLL.put("aid_0_convert_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                    }
                                }
                                C19971412yL c19971412yL = this.LIZ;
                                synchronized (c19971412yL.a) {
                                    Iterator<InterfaceC19956812vz> it = c19971412yL.a.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                    while (it.hasNext()) {
                                        InterfaceC19956812vz next = it.next();
                                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                        next.LJIIZILJ(smartOutputData);
                                    }
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, "play_stop")) {
            return;
        }
        if (c19948512ue != null && (awemeLIZ2 = C19947612uV.LIZ(c19948512ue)) != null) {
            aid = awemeLIZ2.getAid();
        } else {
            aid = null;
        }
        this.l = aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curAid: ");
        sb.append(this.l);
        sb.append(" authorname:");
        if (c19948512ue != null && (awemeLIZ = C19947612uV.LIZ(c19948512ue)) != null && (author = awemeLIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        C131T c131t = this.h;
        if (c131t == null) {
            return;
        }
        c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x027b A[EDGE_INSN: B:118:0x027b->B:23:0x004f BREAK  A[LOOP:0: B:79:0x013a->B:90:0x019d]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19948512ue LIZLLL(java.lang.String r29, X.C19948512ue r30) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19971412yL.LIZLLL(java.lang.String, X.12ue):X.12ue");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            long j2 = this.f4025m;
            final long jCurrentTimeMillis = 0;
            if (j2 > 0) {
                j = j2;
            }
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12y8
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                        if (C20011013Bh.LIZ) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("runAsyncDelay end cost:");
                            sb.append(jCurrentTimeMillis2);
                            sb.append(" result:");
                            sb.append(smartOutputData);
                            sb.append(" extInputs:");
                            sb.append(C199875132g.LJIIJ(smartInputData));
                            StringBuilderCache.release(sb);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
