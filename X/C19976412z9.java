package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.impl.task_page.SmartTaskPagePredictExperiment$SmartTaskPagePredictMLModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12z9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19976412z9 extends SmartService implements InterfaceC19961812wn, InterfaceC19936012sd {
    public static final /* synthetic */ int l = 0;
    public boolean e;
    public SmartService f;
    public C131T g;
    public String h;
    public SmartTaskPagePredictExperiment$SmartTaskPagePredictMLModel i;
    public float j;
    public boolean k;

    public C19976412z9() {
        super("smart_task_page_predict");
        this.h = "";
        this.j = 0.5f;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.f;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.f;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        if (!realExtData.LIZJ("real_report_time_ms")) {
            return true;
        }
        long jLJII = realExtData.LJII("real_report_time_ms");
        long jOptLong = monitorData.LJFF.optLong("predict_report_time_ms");
        String strOptString = monitorData.LJFF.optString("s_result");
        if (jLJII - jOptLong > 60000) {
            return true;
        }
        try {
            jSONObject.put("ss_result", realExtData.LJIIIZ("sign_in_clicked"));
            jSONObject.put("s_result", strOptString);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.tas2.sma25", "obttruorig", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "long_sign_in_pop_show")) {
            if (c19948512ue != null && Intrinsics.areEqual(c19948512ue.LIZLLL("is_auto_show"), Boolean.TRUE) && Intrinsics.areEqual(c19948512ue.LJIIIZ("is_sign_in"), "0")) {
                LJIIJJI(0L, new SmartInputData(0, 1, null), new SmartService.Callback() { // from class: X.12zC
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        if (smartOutputData != null) {
                            smartOutputData.success();
                        }
                    }
                });
            } else {
                return;
            }
        }
        if (!Intrinsics.areEqual(type, "long_sign_in_pop_click") || c19948512ue == null || !Intrinsics.areEqual(c19948512ue.LIZLLL("is_auto_show"), Boolean.TRUE) || !Intrinsics.areEqual(c19948512ue.LJIIIZ("is_sign_in"), "0") || (strLJIIIZ = c19948512ue.LJIIIZ("position")) == null) {
            return;
        }
        if (Intrinsics.areEqual(strLJIIIZ, "3")) {
            z = true;
        } else if (Intrinsics.areEqual(strLJIIIZ, "4")) {
            z = false;
        } else {
            return;
        }
        if (this.k) {
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            Map<String, Object> mapImportantMap = smartInputData.importantMap();
            mapImportantMap.put("real_track_time_ms", Long.valueOf(System.currentTimeMillis()));
            mapImportantMap.put("sign_in_clicked", Boolean.valueOf(z));
            SmartDataTrackerService.Companion.getClass();
            C131S.LIZ.onSceneRealCheckAndReport(this.h, smartInputData);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEvent ");
            sb.append(type);
            sb.append(" report truth inputData = ");
            sb.append(smartInputData);
            sb.append(' ');
            StringBuilderCache.release(sb);
        }
        C131T c131t = this.g;
        if (c131t != null) {
            C19948512ue c19948512ue2 = new C19948512ue();
            try {
                c19948512ue2.LJIIJJI(Long.valueOf(System.currentTimeMillis()), "real_report_time_ms");
                c19948512ue2.LJIIJJI(Boolean.valueOf(z), "sign_in_clicked");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.tas2.sma25", "osmacome", "java/lang/Exception", ProfileManager.VERSION);
            }
            c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, SmartInputData smartInputData, final SmartService.Callback callback) {
        Map<String, Object> mapImportantMap;
        if (smartInputData != null && (mapImportantMap = smartInputData.importantMap()) != null) {
            mapImportantMap.put("predict_track_time_ms", Long.valueOf(System.currentTimeMillis()));
        }
        SmartService smartService = this.f;
        if (smartService != null) {
            smartService.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.12zA
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    float fLIZIZ;
                    C131T c131t;
                    String str;
                    Number number;
                    this.LIZ.getClass();
                    boolean z = true;
                    if (smartOutputData != null && smartOutputData.success()) {
                        Object extData = smartOutputData.getExtData("threshold");
                        if ((extData instanceof Number) && (number = (Number) extData) != null) {
                            fLIZIZ = number.floatValue();
                        } else {
                            Calendar calendar = C19975512z0.LIZ;
                            C19976412z9 c19976412z9 = this.LIZ;
                            fLIZIZ = C19975512z0.LIZIZ(c19976412z9.i, c19976412z9.j);
                        }
                        Comparable value = smartOutputData.getValue();
                        if (value == null) {
                            value = 0;
                        }
                        if (((Float) value).floatValue() <= fLIZIZ) {
                            z = false;
                        }
                        smartOutputData.LIZJ().put("sign_in_predict", Boolean.valueOf(z));
                        if (C20011013Bh.LIZ) {
                            System.currentTimeMillis();
                        }
                        C131T c131t2 = this.LIZ.g;
                        if (c131t2 != null) {
                            ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t2.LIZLLL();
                            if (z) {
                                str = "true";
                            } else {
                                str = "false";
                            }
                            concurrentHashMapLIZLLL.put("s_result", str);
                            concurrentHashMapLIZLLL.put("predict_report_time_ms", Long.valueOf(System.currentTimeMillis()));
                        }
                        if (!z && (c131t = this.LIZ.g) != null) {
                            C19948512ue c19948512ue = new C19948512ue();
                            try {
                                c19948512ue.LJIIJJI(Long.valueOf(System.currentTimeMillis()), "real_report_time_ms");
                                c19948512ue.LJIIJJI("", "sign_in_clicked");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.tas2.SmartTaskPagePredictServiceImpl$runAsyncDelay$1", "onSmartResult", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue);
                        }
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                        if (C20011013Bh.LIZ) {
                            System.currentTimeMillis();
                            smartOutputData.toString();
                            return;
                        }
                        return;
                    }
                    SmartService.Callback callback3 = callback;
                    if (callback3 != null) {
                        callback3.onSmartResult(smartOutputData);
                    }
                }
            });
        }
    }
}
