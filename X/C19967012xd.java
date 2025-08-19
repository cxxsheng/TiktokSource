package X;

import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.app_exit.SmartAppExitModelConfig;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19967012xd extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int o = 0;
    public boolean e;
    public SmartAppExitModelConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public FeatureCombineTypeConfig f4020m;
    public C131T n;

    public C19967012xd() {
        super("smart_app_exit_predict");
    }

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
        if (this.i || (smartService = this.g) == null) {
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
        SmartAppExitModelConfig smartAppExitModelConfig;
        int i;
        if (!enable() || (smartAppExitModelConfig = this.f) == null) {
            return true;
        }
        int i2 = smartAppExitModelConfig.skipCount;
        if (i2 > 0 && (i = this.h) < i2) {
            this.h = i + 1;
            return true;
        }
        if (smartAppExitModelConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.j < smartAppExitModelConfig.runTimeGap) {
                return true;
            }
            this.j = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartAppExitModelConfig.getFilters();
        if (filters != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.i = true;
                return true;
            }
            this.i = false;
        }
        C131T c131t = this.n;
        if (c131t != null) {
            ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
            C19961712wm.LIZIZ.getClass();
            concurrentHashMapLIZLLL.put("app_start_time", Long.valueOf(C19961712wm.LJ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ignoreRun monitor put ext:");
            sb.append(concurrentHashMapLIZLLL);
            StringBuilderCache.release(sb);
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
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        JSONObject jSONObject2 = monitorData.LJFF;
        if (jSONObject2.has("app_start_time")) {
            long jOptLong = jSONObject2.optLong("app_start_time");
            C19961712wm.LIZIZ.getClass();
            if (jOptLong != C19961712wm.LJ) {
                str = "true";
            } else {
                str = "false";
            }
            jSONObject.put("ss_result", str);
        }
        C19961712wm.LIZIZ.getClass();
        jSONObject.put("ff_result", C19961712wm.LJIIJ);
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, final C19948512ue c19948512ue) {
        String strLJIIIZ;
        SmartAppExitModelConfig smartAppExitModelConfig;
        Aweme awemeLIZ;
        FeatureCombineTypeConfig featureCombineTypeConfig;
        String strLJIIIZ2;
        C131T c131t;
        Intrinsics.checkNotNullParameter(type, "type");
        boolean z = true;
        String strLJIIIZ3 = null;
        switch (type.hashCode()) {
            case -1704536429:
                if (type.equals("play_first_frame")) {
                    if (c19948512ue != null) {
                        strLJIIIZ = c19948512ue.LJIIIZ("enterType");
                    } else {
                        strLJIIIZ = null;
                    }
                    if (TextUtils.equals(strLJIIIZ, "homepage_hot") && (smartAppExitModelConfig = this.f) != null && smartAppExitModelConfig.getOpenForTrack()) {
                        if (c19948512ue != null) {
                            awemeLIZ = C19947612uV.LIZ(c19948512ue);
                            strLJIIIZ3 = c19948512ue.LJIIIZ("enterType");
                        } else {
                            awemeLIZ = null;
                        }
                        runAsync(C199875132g.LJFF(awemeLIZ, strLJIIIZ3), new SmartService.Callback() { // from class: X.12vQ
                            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                            public final void onSmartResult(SmartOutputData smartOutputData) {
                                C19948512ue c19948512ue2;
                                Aweme awemeLIZ2;
                                String aid;
                                if (smartOutputData != null && (c19948512ue2 = c19948512ue) != null && (awemeLIZ2 = C19947612uV.LIZ(c19948512ue2)) != null && (aid = awemeLIZ2.getAid()) != null) {
                                    AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(aid);
                                    if (abstractC19939512tCLJ == null) {
                                        return;
                                    } else {
                                        abstractC19939512tCLJ.LJI("app_exit_v1_prob", smartOutputData.getValue(), false);
                                    }
                                }
                                this.LJIIIIZZ(smartOutputData);
                            }
                        });
                        break;
                    }
                }
                break;
            case -936587874:
                if (type.equals("homepage_resume")) {
                    C19961712wm.LIZIZ.getClass();
                    C19961712wm.LIZLLL = true;
                    break;
                }
                break;
            case -467404904:
                if (type.equals("play_resume")) {
                    C19961712wm c19961712wm = C19961712wm.LIZIZ;
                    if (c19948512ue != null) {
                        strLJIIIZ3 = c19948512ue.LJIIIZ("enterType");
                    }
                    boolean zEquals = "homepage_hot".equals(strLJIIIZ3);
                    c19961712wm.getClass();
                    C19961712wm.LIZLLL = zEquals;
                    break;
                }
                break;
            case -155972111:
                if (type.equals("app_restart")) {
                    C19948512ue c19948512ue2 = new C19948512ue();
                    c19948512ue2.LJIIJJI("app_restart", "real_trigger_event");
                    C131T c131t2 = this.n;
                    if (c131t2 != null) {
                        c131t2.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
                    }
                    this.h = 0;
                    break;
                }
                break;
            case 910800307:
                if (type.equals("homepage_stop")) {
                    C19961712wm.LIZIZ.getClass();
                    C19961712wm.LIZLLL = false;
                    break;
                }
                break;
            case 1032536588:
                if (type.equals("app_background") && AppMonitor.INSTANCE.isAppBackground() && (featureCombineTypeConfig = this.f4020m) != null) {
                    if (this.k <= 0 || System.currentTimeMillis() - this.k >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        long j = this.l;
                        C19961712wm.LIZIZ.getClass();
                        if (j == C19961712wm.LJ) {
                            z = false;
                        }
                        AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
                        if (abstractC19939512tC != null) {
                            strLJIIIZ3 = abstractC19939512tC.LIZIZ;
                        }
                        SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19948912ui.LIZ(strLJIIIZ3), null);
                        MLDataCenterService.Companion.getClass();
                        C19940212tJ.LIZ.updateCombineTrackInfo(this.c, featureCombineTypeConfig, smartInputDataLJFF, z);
                        this.k = System.currentTimeMillis();
                        this.l = C19961712wm.LJ;
                        break;
                    }
                }
                break;
            case 1274399484:
                if (type.equals("play_prepare")) {
                    if (c19948512ue != null) {
                        strLJIIIZ2 = c19948512ue.LJIIIZ("enterType");
                    } else {
                        strLJIIIZ2 = null;
                    }
                    boolean zEquals2 = "homepage_hot".equals(strLJIIIZ2);
                    C19961712wm.LIZIZ.getClass();
                    C19961712wm.LIZLLL = zEquals2;
                    if (zEquals2 && (c131t = this.n) != null) {
                        c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        final long jCurrentTimeMillis;
        if (smartInputData != null && !LJIILJJIL(smartInputData)) {
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12xf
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
