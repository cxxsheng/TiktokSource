package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.task_page.SmartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19975612z1 extends SmartService implements InterfaceC19961812wn, InterfaceC19936012sd {
    public static final /* synthetic */ int s = 0;
    public boolean e;
    public SmartService f;
    public C131T g;
    public String h;
    public String i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4029m;
    public int n;
    public int o;
    public int p;
    public String q;
    public JsonObject r;

    public C19975612z1() {
        super("smart_task_page_predict_v1");
        this.h = "";
        this.i = "";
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
        LJIILJJIL();
        SmartService smartService = this.f;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public final void LJIILJJIL() {
        String scene;
        if (this.e) {
            return;
        }
        this.e = true;
        if (!C19976212z7.LIZ) {
            C19976212z7.LIZIZ = (SmartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model) ABManager.getInstance().getValueSafely(true, "smart_task_page_predict_v1", 31744, SmartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.class, null);
            C19976212z7.LIZ = true;
        }
        SmartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model = C19976212z7.LIZIZ;
        if (smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model == null) {
            return;
        }
        String scene2 = smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.getScene();
        if (scene2 == null) {
            scene2 = "smart_task_page_predict_v1";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene2);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.f = smartServiceLIZIZ;
        smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.setScene(scene2);
        this.r = smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.taskNameConfig;
        smartServiceLIZIZ.LJFF(smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.toSmartServiceConfig(scene2));
        if (enable()) {
            String scene3 = null;
            if (smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.getTrack() != null) {
                OneSmartDataTrackConfig track = smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.getTrack();
                if (track != null) {
                    scene = track.getScene();
                } else {
                    scene = null;
                }
                this.h = scene;
                this.i = smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.trackTarget;
            }
            OneSmartDataTrackConfig track2 = smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.getTrack();
            if (track2 != null) {
                scene3 = track2.getScene();
            }
            this.h = scene3;
            this.q = smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.adTaskId;
            MLCommonService.Companion.getClass();
            IMLCommonService iMLCommonService = C03W1.LIZ;
            iMLCommonService.addCommonEventListener("long_sign_in_pop_show", this);
            iMLCommonService.addCommonEventListener("dyi_smart_sign", this);
            iMLCommonService.addCommonEventListener("task_page_back", this);
            iMLCommonService.addCommonEventListener("read_progress_bar_click", this);
            iMLCommonService.addCommonEventListener("lucky_bag_click", this);
            iMLCommonService.addCommonEventListener("task_list_show", this);
            iMLCommonService.addCommonEventListener("do_task_click", this);
            iMLCommonService.addCommonEventListener("long_sign_in_pop_click", this);
            C131T c131tLIZ = C19951012v3.LIZ(scene2);
            if (c131tLIZ != null) {
                this.g = c131tLIZ;
                if (smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.nextRealCnt == 0) {
                    smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model.nextRealCnt = 1;
                }
                c131tLIZ.LJIIIIZZ(smartTaskPagePredictV1Experiment$SmartTaskPagePredictMLV1Model, this);
            }
        }
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        String strLJIIJ = realExtData.LJIIJ("sign_in_pop_first_showed");
        String strLJIIJ2 = realExtData.LJIIJ("sign_in_pop_first_clicked");
        String strLJIIJ3 = realExtData.LJIIJ("sign_in_pop_extra_showed");
        String strLJIIJ4 = realExtData.LJIIJ("sign_in_pop_extra_clicked");
        String strLJIIJ5 = realExtData.LJIIJ("sign_in_cell_clicked");
        String strLJIIJ6 = realExtData.LJIIJ("ad_cell_showed");
        String strLJIIJ7 = realExtData.LJIIJ("ad_cell_clicked");
        try {
            JSONObject jSONObject = monitorData.LJFF;
            jSONObject.put("sign_in_pop_first_showed", strLJIIJ);
            jSONObject.put("sign_in_pop_first_clicked", strLJIIJ2);
            jSONObject.put("sign_in_pop_extra_showed", strLJIIJ3);
            jSONObject.put("sign_in_pop_extra_clicked", strLJIIJ4);
            jSONObject.put("sign_in_cell_clicked", strLJIIJ5);
            jSONObject.put("ad_cell_showed", strLJIIJ6);
            jSONObject.put("ad_cell_clicked", strLJIIJ7);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.tas2.sma26", "obttruorig", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        String strLJIIIZ2;
        Intrinsics.checkNotNullParameter(type, "type");
        String strLJIIIZ3 = null;
        switch (type.hashCode()) {
            case -1823761389:
                if (!type.equals("read_progress_bar_click")) {
                    return;
                }
                break;
            case -1390702086:
                if (!type.equals("lucky_bag_click")) {
                    return;
                }
                break;
            case -1052297754:
                if (!type.equals("long_sign_in_pop_show")) {
                    return;
                }
                if (c19948512ue != null) {
                    strLJIIIZ3 = c19948512ue.LJIIIZ("is_sign_in");
                }
                if (!Intrinsics.areEqual(strLJIIIZ3, "0")) {
                    return;
                }
                this.j = 1;
                return;
            case -959224892:
                if (!type.equals("task_list_show")) {
                    return;
                }
                if (c19948512ue != null) {
                    strLJIIIZ2 = c19948512ue.LJIIIZ("task_id");
                } else {
                    strLJIIIZ2 = null;
                }
                if (!Intrinsics.areEqual(strLJIIIZ2, this.q)) {
                    return;
                }
                this.o = 1;
                if (!Intrinsics.areEqual(this.i, "ad")) {
                    return;
                }
                LJIIJJI(0L, new SmartInputData(0, 1, null), new SmartService.Callback() { // from class: X.12z5
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        if (smartOutputData != null) {
                            smartOutputData.success();
                        }
                    }
                });
                return;
            case -207080162:
                if (!type.equals("dyi_smart_sign")) {
                    return;
                }
                if (c19948512ue != null) {
                    strLJIIIZ3 = c19948512ue.LJIIIZ("step");
                }
                if (!Intrinsics.areEqual(strLJIIIZ3, "first show")) {
                    return;
                }
                this.j = 0;
                this.l = 1;
                return;
            case 258800258:
                if (!type.equals("do_task_click")) {
                    return;
                }
                if (c19948512ue != null) {
                    strLJIIIZ = c19948512ue.LJIIIZ("task_id");
                } else {
                    strLJIIIZ = null;
                }
                if (Intrinsics.areEqual(strLJIIIZ, this.q)) {
                    this.p = 1;
                }
                if (c19948512ue != null) {
                    strLJIIIZ3 = c19948512ue.LJIIIZ("task_id");
                }
                if (!Intrinsics.areEqual(strLJIIIZ3, "203")) {
                    return;
                }
                this.n = 1;
                return;
            case 1148217949:
                if (!type.equals("task_page_back")) {
                    return;
                }
                if (Intrinsics.areEqual(this.i, "sign_in")) {
                    SmartInputData smartInputData = new SmartInputData(0, 1, null);
                    Map<String, Object> mapImportantMap = smartInputData.importantMap();
                    mapImportantMap.put("real_track_time_ms", Long.valueOf(System.currentTimeMillis()));
                    mapImportantMap.put("sign_in_pop_first_showed", Integer.valueOf(this.j));
                    mapImportantMap.put("sign_in_pop_first_clicked", Integer.valueOf(this.k));
                    mapImportantMap.put("sign_in_pop_extra_showed", Integer.valueOf(this.l));
                    mapImportantMap.put("sign_in_pop_extra_clicked", Integer.valueOf(this.f4029m));
                    mapImportantMap.put("sign_in_cell_clicked", Integer.valueOf(this.n));
                    mapImportantMap.put("ad_cell_showed", Integer.valueOf(this.o));
                    mapImportantMap.put("ad_cell_clicked", Integer.valueOf(this.p));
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
                if (Intrinsics.areEqual(this.i, "ad")) {
                    SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
                    smartInputData2.importantMap().put("ad_cell_clicked", Integer.valueOf(this.p));
                    SmartDataTrackerService.Companion.getClass();
                    C131S.LIZ.onSceneRealCheckAndReport(this.h, smartInputData2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onEvent ");
                    sb2.append(type);
                    sb2.append(" report truth inputData = ");
                    sb2.append(smartInputData2);
                    sb2.append(' ');
                    StringBuilderCache.release(sb2);
                }
                C131T c131t = this.g;
                if (c131t == null) {
                    return;
                }
                C19948512ue c19948512ue2 = new C19948512ue();
                try {
                    c19948512ue2.LJIIJJI(Long.valueOf(System.currentTimeMillis()), "real_report_time_ms");
                    c19948512ue2.LJIIJJI(Integer.valueOf(this.j), "sign_in_pop_first_showed");
                    c19948512ue2.LJIIJJI(Integer.valueOf(this.k), "sign_in_pop_first_clicked");
                    c19948512ue2.LJIIJJI(Integer.valueOf(this.l), "sign_in_pop_extra_showed");
                    c19948512ue2.LJIIJJI(Integer.valueOf(this.f4029m), "sign_in_pop_extra_clicked");
                    c19948512ue2.LJIIJJI(Integer.valueOf(this.n), "sign_in_cell_clicked");
                    c19948512ue2.LJIIJJI(Integer.valueOf(this.o), "ad_cell_showed");
                    c19948512ue2.LJIIJJI(Integer.valueOf(this.p), "ad_cell_clicked");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.tas2.sma26", "osmacome", "java/lang/Exception", ProfileManager.VERSION);
                }
                c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
                return;
            case 1723844543:
                if (!type.equals("long_sign_in_pop_click")) {
                    return;
                }
                if (c19948512ue != null) {
                    strLJIIIZ3 = c19948512ue.LJIIIZ("position");
                }
                if (!Intrinsics.areEqual(strLJIIIZ3, "3")) {
                    return;
                }
                if (this.l == 1) {
                    this.f4029m = 1;
                    return;
                } else {
                    this.k = 1;
                    return;
                }
            default:
                return;
        }
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.f4029m = 0;
        this.n = 0;
        this.p = 0;
        if (!Intrinsics.areEqual(this.i, "sign_in")) {
            return;
        }
        LJIIJJI(0L, new SmartInputData(0, 1, null), new SmartService.Callback() { // from class: X.12z4
            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
            public final void onSmartResult(SmartOutputData smartOutputData) {
                if (smartOutputData != null) {
                    smartOutputData.success();
                }
            }
        });
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, SmartInputData smartInputData, final SmartService.Callback callback) {
        Map<String, Object> mapImportantMap;
        if (smartInputData != null && (mapImportantMap = smartInputData.importantMap()) != null) {
            mapImportantMap.put("predict_track_time_ms", Long.valueOf(System.currentTimeMillis()));
        }
        SmartService smartService = this.f;
        if (smartService != null) {
            smartService.LJIIJJI(0L, smartInputData, new SmartService.Callback() { // from class: X.12z2
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    long jCurrentTimeMillis;
                    Set<String> setKeySet;
                    String asString;
                    Object obj;
                    this.LIZ.getClass();
                    if (smartOutputData != null && smartOutputData.success()) {
                        JsonObject jsonObject = this.LIZ.r;
                        if (jsonObject != null && (setKeySet = jsonObject.keySet()) != null) {
                            C19975612z1 c19975612z1 = this.LIZ;
                            for (String str : setKeySet) {
                                JsonObject jsonObject2 = c19975612z1.r;
                                if (jsonObject2 != null) {
                                    str.toString();
                                    JsonPrimitive asJsonPrimitive = jsonObject2.getAsJsonPrimitive(str);
                                    if (asJsonPrimitive == null || (asString = asJsonPrimitive.getAsString()) == null) {
                                        asString = "default";
                                    }
                                    Intrinsics.checkNotNull(str);
                                    SmartOutputData smartOutputDataLJI = smartOutputData.LJI(str);
                                    if (smartOutputDataLJI != null) {
                                        obj = smartOutputDataLJI.LIZJ().get("label");
                                    } else {
                                        obj = null;
                                    }
                                    smartOutputData.LIZJ().put(asString, Boolean.valueOf(Intrinsics.areEqual(obj, "true")));
                                }
                            }
                        }
                        boolean z = C20011013Bh.LIZ;
                        if (z) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        C131T c131t = this.LIZ.g;
                        if (c131t != null) {
                            c131t.LIZLLL().put("predict_report_time_ms", Long.valueOf(System.currentTimeMillis()));
                        }
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                        if (z) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("startSmartPreloadJudge result = ");
                            sb.append(smartOutputData);
                            sb.append(", outCost:");
                            sb.append(jCurrentTimeMillis2);
                            sb.append(' ');
                            StringBuilderCache.release(sb);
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
