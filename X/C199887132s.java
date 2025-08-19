package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.volume.SmartLoudnessPredictConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.132s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199887132s extends C19968312xq {
    public static final /* synthetic */ int u = 0;
    public SmartLoudnessPredictConfig l;

    /* renamed from: m, reason: collision with root package name */
    public long f4047m;
    public List<String> n;
    public String o;
    public int p;
    public int q;
    public List<String> r;
    public SmartOutputData s;

    /* renamed from: t, reason: collision with root package name */
    public final C199894132z f4048t;

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        if (this.i) {
            return null;
        }
        return this.s;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.132z] */
    public C199887132s() {
        super("smart_loudness_predict");
        this.o = "";
        this.p = 1;
        this.q = 1;
        this.f4048t = new InterfaceC19936012sd() { // from class: X.132z
            @Override // X.InterfaceC19936012sd
            public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                String strLJIIIZ;
                List<String> list;
                Intrinsics.checkNotNullParameter(event, "event");
                Aweme awemeLIZ = null;
                if (c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("enterType")) != null && strLJIIIZ.length() != 0) {
                    List<String> list2 = this.a.n;
                    if ((list2 != null && !list2.contains(strLJIIIZ) && (list = this.a.n) != null && !list.contains("all")) || !Intrinsics.areEqual(event, "play_first_frame")) {
                        return;
                    }
                    List listLJIIJJI = C19948912ui.LJIIJJI(strLJIIIZ, true);
                    C199887132s c199887132s = this.a;
                    c199887132s.getClass();
                    if (c19948512ue != null) {
                        awemeLIZ = C19947612uV.LIZ(c19948512ue);
                    }
                    SmartInputData smartInputDataLJFF = C199875132g.LJFF(awemeLIZ, strLJIIIZ);
                    if (listLJIIJJI == null || listLJIIJJI.isEmpty()) {
                        return;
                    }
                    smartInputDataLJFF.importantMap().put(c199887132s.o, listLJIIJJI.subList(0, RangesKt___RangesKt.coerceAtMost(c199887132s.p, listLJIIJJI.size())));
                    c199887132s.LJIIJJI(0L, smartInputDataLJFF, new SmartService.Callback() { // from class: X.133C
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) {
                        }
                    });
                }
            }
        };
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!C133A.LIZIZ) {
            C133A.LIZ = (SmartLoudnessPredictConfig) ABManager.getInstance().getValueSafely(true, "smart_loudness_predict", 31744, SmartLoudnessPredictConfig.class, null);
            C133A.LIZIZ = true;
        }
        SmartLoudnessPredictConfig smartLoudnessPredictConfig = C133A.LIZ;
        if (smartLoudnessPredictConfig == null) {
            return null;
        }
        this.l = smartLoudnessPredictConfig;
        this.f4047m = smartLoudnessPredictConfig.runDelay;
        this.n = smartLoudnessPredictConfig.getTriggerEventType();
        this.o = smartLoudnessPredictConfig.getParamsName();
        this.p = smartLoudnessPredictConfig.LIZ();
        this.q = smartLoudnessPredictConfig.getResultNum();
        this.r = smartLoudnessPredictConfig.getTaskNameList();
        return smartLoudnessPredictConfig;
    }

    @Override // X.C19968312xq
    public final void LJIIZILJ(SmartSceneConfig sceneConfig, String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        C199894132z c199894132z = this.f4048t;
        c199894132z.getClass();
        MLCommonService.Companion.getClass();
        C03W1.LIZ.addCommonEventListener("play_first_frame", c199894132z);
        C131T c131tLIZ = C19951012v3.LIZ(serviceName);
        if (c131tLIZ != null) {
            this.h = c131tLIZ;
            c131tLIZ.LJIIIIZZ(sceneConfig, this);
        }
    }

    @Override // X.C19968312xq, X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String aid;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        Aweme awemeLJ = C19948912ui.LJ();
        JSONObject jSONObjectLJIIL = null;
        if (awemeLJ != null) {
            aid = awemeLJ.getAid();
        } else {
            aid = null;
        }
        if (monitorData.LIZ.getRealConfig() == null) {
            return true;
        }
        SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19948912ui.LIZ(String.valueOf(aid)), null);
        try {
            JSONObject jSONObject = monitorData.LJFF;
            SmartOutputData smartOutputData = this.s;
            if (smartOutputData != null) {
                jSONObjectLJIIL = C199875132g.LJIIL(smartOutputData, null, null);
            }
            jSONObject.putOpt("last_result", jSONObjectLJIIL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.vol.SmartLoudnessPredictServiceImpl", "obttruorig", "org/json/JSONException", ProfileManager.VERSION);
        }
        C19956312vu.LIZIZ(monitorData, realExtData, smartInputDataLJFF);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b A[LOOP:0: B:37:0x0069->B:38:0x006b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(long r20, final com.ss.ugc.clientai.core.api.SmartInputData r22, final com.ss.ugc.clientai.core.api.SmartService.Callback r23) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199887132s.LJIIJJI(long, com.ss.ugc.clientai.core.api.SmartInputData, com.ss.ugc.clientai.core.api.SmartService$Callback):void");
    }
}
