package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.model_selection.SmartBlockPredictionConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12yR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19972012yR extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int n = 0;
    public boolean e;
    public SmartBlockPredictionConfig f;
    public SmartService g;
    public C131T h;
    public int i;
    public boolean j;
    public long k;
    public Object l;

    /* renamed from: m, reason: collision with root package name */
    public long f4026m;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    public C19972012yR() {
        super("smart_block_prediction");
        this.l = 0;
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

    public final boolean LJIILJJIL(SmartInputData smartInputData) {
        SmartBlockPredictionConfig smartBlockPredictionConfig;
        int i;
        if (!enable() || (smartBlockPredictionConfig = this.f) == null) {
            return true;
        }
        int i2 = smartBlockPredictionConfig.skipCount;
        if (i2 > 0 && (i = this.i) < i2) {
            this.i = i + 1;
            return true;
        }
        if (smartBlockPredictionConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.k < smartBlockPredictionConfig.runTimeGap) {
                return true;
            }
            this.k = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartBlockPredictionConfig.getFilters();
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
        SmartBlockPredictionConfig smartBlockPredictionConfig;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "play_first_frame")) {
            if (c19948512ue != null) {
                SmartBlockPredictionConfig smartBlockPredictionConfig2 = this.f;
                if ((smartBlockPredictionConfig2 != null && smartBlockPredictionConfig2.getOpenForTrack()) || ((smartBlockPredictionConfig = this.f) != null && smartBlockPredictionConfig.getTriggerByDefault())) {
                    runAsync(C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType")), new SmartService.Callback() { // from class: X.12yT
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) {
                            String nickname2;
                            User author2;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("runAsync curAid: ");
                            sb.append(this.LIZ.l);
                            sb.append(" authorname:");
                            Aweme awemeLIZ3 = C19947612uV.LIZ(c19948512ue);
                            if (awemeLIZ3 != null && (author2 = awemeLIZ3.getAuthor()) != null) {
                                nickname2 = author2.getNickname();
                            } else {
                                nickname2 = null;
                            }
                            sb.append(nickname2);
                            sb.append(" onSmartResult:");
                            sb.append(smartOutputData);
                            StringBuilderCache.release(sb);
                        }
                    });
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

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            long j2 = this.f4026m;
            final long jCurrentTimeMillis = 0;
            if (j2 > 0) {
                j = j2;
            }
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12yA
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
