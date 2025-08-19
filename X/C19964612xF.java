package X;

import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.impl.app_exit.SmartSquareExitPredictConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19964612xF extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int n = 0;
    public boolean e;
    public SmartSquareExitPredictConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public long j;
    public C131T k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Integer> f4015m;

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

    public C19964612xF() {
        super("smart_square_exit_predict");
        this.l = 60000L;
        this.f4015m = MapsKt__MapsKt.mapOf(new Pair("enter_homepage_square", 1), new Pair("square_inner_back", 2), new Pair("square_outer_refresh", 3), new Pair("c2_feed_scroll_idel", 4));
    }

    public final void LJIILJJIL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        SmartInputData smartInputData = new SmartInputData(0, 1, null);
        Map<String, Object> mapImportantMap = smartInputData.importantMap();
        mapImportantMap.put("predict_time", Long.valueOf(System.currentTimeMillis()));
        mapImportantMap.put("predict_type", this.f4015m.get(type));
        runAsync(smartInputData, new SmartService.Callback() { // from class: X.12xJ
            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
            public final void onSmartResult(SmartOutputData smartOutputData) {
                boolean z = C20011013Bh.LIZ;
            }
        });
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Number number;
        Number number2;
        String str;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        SmartInputData smartInputData = monitorData.LIZIZ;
        Number numberLJIIIIZZ = realExtData.LJIIIIZZ("exit_square_time");
        if (numberLJIIIIZZ != null) {
            long jLongValue = numberLJIIIIZZ.longValue();
            Object objLIZ = smartInputData.LIZ("predict_time");
            if ((objLIZ instanceof Number) && (number = (Number) objLIZ) != null) {
                long jLongValue2 = number.longValue();
                Object objLIZ2 = smartInputData.LIZ("predict_type");
                if ((objLIZ2 instanceof Number) && (number2 = (Number) objLIZ2) != null) {
                    int iIntValue = number2.intValue();
                    JSONObject jSONObject2 = monitorData.LJFF;
                    jSONObject2.put("predict_time", jLongValue2);
                    jSONObject2.put("predict_type", iIntValue);
                    jSONObject2.put("exit_time", jLongValue);
                    long j = jLongValue - jLongValue2;
                    jSONObject2.put("gap_time", j);
                    if (j > this.l) {
                        str = "false";
                    } else {
                        str = "true";
                    }
                    jSONObject.put("ss_result", str);
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        OneSmartDataTrackConfig track;
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1877204107:
                if (type.equals("square_outer_refresh")) {
                    LJIILJJIL(type);
                    break;
                }
                break;
            case -1443427545:
                if (type.equals("enter_homepage_square")) {
                    LJIILJJIL(type);
                    break;
                }
                break;
            case -842175965:
                if (type.equals("c2_feed_scroll_idel")) {
                    LJIILJJIL(type);
                    break;
                }
                break;
            case 626986386:
                if (type.equals("square_inner_back")) {
                    LJIILJJIL(type);
                    break;
                }
                break;
            case 1999794541:
                if (type.equals("exit_homepage_square")) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C131T c131t = this.k;
                    if (c131t != null) {
                        C19948512ue c19948512ue2 = new C19948512ue();
                        c19948512ue2.LJIIJJI(Long.valueOf(jCurrentTimeMillis), "exit_square_time");
                        c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
                    }
                    SmartSquareExitPredictConfig smartSquareExitPredictConfig = this.f;
                    if (smartSquareExitPredictConfig != null && (track = smartSquareExitPredictConfig.getTrack()) != null) {
                        SmartDataTrackerService.Companion.getClass();
                        ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
                        if (iSmartDataTrackerService.enable(track.getScene())) {
                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                            Map<String, Object> mapImportantMap = smartInputData.importantMap();
                            mapImportantMap.put("exit_square_time", Long.valueOf(jCurrentTimeMillis));
                            mapImportantMap.put("predict_target", Long.valueOf(this.l));
                            iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputData);
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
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
            com.ss.android.ugc.aweme.ml.impl.app_exit.SmartSquareExitPredictConfig r6 = r11.f
            if (r6 == 0) goto L1b
            int r3 = r6.skipCount
            if (r3 <= 0) goto L22
            int r2 = r11.h
            if (r2 >= r3) goto L22
            int r0 = r2 + 1
            r11.h = r0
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
            long r4 = r11.j
            long r9 = r2 - r4
            long r4 = r6.runTimeGap
            int r8 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r8 < 0) goto L1b
            r11.j = r2
        L38:
            com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig r3 = r6.getFilters()
            if (r3 == 0) goto L4c
            X.0vnN r2 = com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig.Companion
            r2.getClass()
            boolean r2 = X.C1760140vnN.LIZ(r3)
            if (r2 != 0) goto L4c
            r11.i = r7
            goto L1b
        L4c:
            boolean r2 = X.C20011013Bh.LIZ
            if (r2 == 0) goto L54
            long r0 = java.lang.System.currentTimeMillis()
        L54:
            com.ss.ugc.clientai.core.api.SmartService r3 = r11.g
            if (r3 == 0) goto L60
            X.12xR r2 = new X.12xR
            r2.<init>()
            r3.LJIIJJI(r12, r14, r2)
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19964612xF.LJIIJJI(long, com.ss.ugc.clientai.core.api.SmartInputData, com.ss.ugc.clientai.core.api.SmartService$Callback):void");
    }
}
