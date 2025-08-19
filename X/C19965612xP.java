package X;

import Y.ACallableS427S0100000_40;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.live_ecom.SmartLivePopupCardPreloadConfig;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12xP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19965612xP extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int q = 0;
    public boolean e;
    public SmartLivePopupCardPreloadConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public FeatureCombineTypeConfig j;
    public C131T k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4017m;
    public long n;
    public String o;
    public String p;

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

    public C19965612xP() {
        super("smart_live_popup_card_preload");
        this.l = 0.5f;
        Task.callInBackground(new ACallableS427S0100000_40(this, 38));
    }

    public final void LJIILJJIL() {
        FeatureCombineTypeConfig fTypeCombine;
        InputFeaturesConfig predict;
        synchronized (this) {
            if (this.e) {
                return;
            }
            this.e = true;
            if (!C19965912xS.LIZIZ) {
                C19965912xS.LIZ = (SmartLivePopupCardPreloadConfig) ABManager.getInstance().getValueSafely(true, "smart_live_popup_card_preload", 31744, SmartLivePopupCardPreloadConfig.class, null);
                C19965912xS.LIZIZ = true;
            }
            SmartLivePopupCardPreloadConfig smartLivePopupCardPreloadConfig = C19965912xS.LIZ;
            if (smartLivePopupCardPreloadConfig == null) {
                return;
            }
            this.f = smartLivePopupCardPreloadConfig;
            this.n = smartLivePopupCardPreloadConfig.runDelay;
            String scene = smartLivePopupCardPreloadConfig.getScene();
            if (scene == null) {
                scene = "smart_live_popup_card_preload";
            }
            SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
            if (smartServiceLIZIZ == null) {
                return;
            }
            this.g = smartServiceLIZIZ;
            smartServiceLIZIZ.LJFF(smartLivePopupCardPreloadConfig.toSmartServiceConfig(scene));
            if (enable()) {
                this.l = smartLivePopupCardPreloadConfig.threshold;
                MLCommonService.Companion.getClass();
                IMLCommonService iMLCommonService = C03W1.LIZ;
                iMLCommonService.addCommonEventListener("live_ecom_play_begin", this);
                iMLCommonService.addCommonEventListener("live_ecom_play_end", this);
                iMLCommonService.addCommonEventListener("live_popup_card_show_entrance", this);
                iMLCommonService.addCommonEventListener("live_popup_card_click_entrance", this);
                OneSmartDataTrackConfig track = smartLivePopupCardPreloadConfig.getTrack();
                if (track == null || (predict = track.getPredict()) == null || (fTypeCombine = predict.getFTypeCombine()) == null) {
                    InputFeaturesConfig features = smartLivePopupCardPreloadConfig.getFeatures();
                    if (features != null) {
                        fTypeCombine = features.getFTypeCombine();
                    } else {
                        fTypeCombine = null;
                    }
                }
                this.j = fTypeCombine;
                C131T c131tLIZ = C19951012v3.LIZ(scene);
                if (c131tLIZ != null && smartLivePopupCardPreloadConfig.nextRealCnt > 0) {
                    this.k = c131tLIZ;
                    c131tLIZ.LJIIIIZZ(smartLivePopupCardPreloadConfig, this);
                }
            }
        }
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Object obj;
        Object obj2;
        C19942612th c19942612th;
        Object obj3;
        Object obj4;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        SmartInputData smartInputData = monitorData.LIZIZ;
        Map<String, Object> map = smartInputData.LJ;
        ConcurrentHashMap<String, Object> concurrentHashMap = null;
        if (map != null) {
            obj = ((HashMap) map).get("room_id");
        } else {
            obj = null;
        }
        String str = (String) obj;
        Map<String, Object> map2 = smartInputData.LJ;
        if (map2 != null) {
            obj2 = ((HashMap) map2).get("product_id");
        } else {
            obj2 = null;
        }
        C19942312te c19942312te = C19942412tf.LJII;
        C19942412tf c19942412tfLIZ = C19942312te.LIZ(str);
        if (c19942412tfLIZ != null && obj2 != null) {
            c19942612th = c19942412tfLIZ.LJFF.get(obj2);
        } else {
            c19942612th = null;
        }
        JSONObject jSONObject2 = monitorData.LJFF;
        String str2 = "true";
        if (jSONObject2.has("threshold")) {
            if (jSONObject.optDouble("f_result", 0.0d) >= jSONObject2.optDouble("threshold", 0.0d)) {
                obj4 = "true";
            } else {
                obj4 = "false";
            }
            jSONObject.put("s_result", obj4);
        }
        Map<String, Object> map3 = smartInputData.LJ;
        if (map3 != null) {
            obj3 = ((HashMap) map3).get("promotion_id");
        } else {
            obj3 = null;
        }
        String str3 = (String) obj3;
        if (str3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append("#cache");
            jSONObject2.put("ext_f_1", C19948712ug.LJ(c19942412tfLIZ, StringBuilderCache.release(sb), 0));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str3);
            sb2.append("#state");
            jSONObject2.put("ext_f_2", C19948712ug.LJ(c19942412tfLIZ, StringBuilderCache.release(sb2), 0));
        }
        if (C19948712ug.LIZJ(c19942612th, "blank", 0.0f) <= 0.0f) {
            str2 = "false";
        }
        jSONObject.put("ss_result", str2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("obtainTruthOrIgnore productInfo:");
        if (c19942612th != null) {
            concurrentHashMap = c19942612th.LIZ;
        }
        sb3.append(concurrentHashMap);
        sb3.append(" input:");
        sb3.append(C199875132g.LJIIJ(smartInputData));
        sb3.append(" json:");
        sb3.append(jSONObject);
        StringBuilderCache.release(sb3);
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Object objLIZIZ;
        OneSmartDataTrackConfig track;
        Object objLIZIZ2;
        Object objLIZIZ3;
        Object objLIZIZ4;
        Object objLIZIZ5;
        String lowerCase;
        Intrinsics.checkNotNullParameter(type, "type");
        Object objLIZIZ6 = null;
        switch (type.hashCode()) {
            case -956036362:
                if (type.equals("live_popup_card_click_entrance") && c19948512ue != null && (objLIZIZ3 = c19948512ue.LIZIZ("room_id")) != null) {
                    if (c19948512ue != null) {
                        objLIZIZ4 = c19948512ue.LIZIZ("product_id");
                    } else {
                        objLIZIZ4 = null;
                    }
                    String str = (String) objLIZIZ4;
                    if (str != null) {
                        if (c19948512ue != null) {
                            objLIZIZ5 = c19948512ue.LIZIZ("click_area");
                        } else {
                            objLIZIZ5 = null;
                        }
                        String str2 = (String) objLIZIZ5;
                        if (str2 != null) {
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                            lowerCase = str2.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        } else {
                            lowerCase = null;
                        }
                        if (TextUtils.equals("blank", lowerCase)) {
                            FeatureCombineTypeConfig featureCombineTypeConfig = this.j;
                            if (featureCombineTypeConfig != null && !Intrinsics.areEqual(this.o, str)) {
                                SmartInputData smartInputData = new SmartInputData(0, 1, null);
                                smartInputData.importantMap().put("room_id", objLIZIZ3);
                                smartInputData.importantMap().put("product_id", str);
                                MLDataCenterService.Companion.getClass();
                                C19940212tJ.LIZ.updateCombineTrackInfo(this.c, featureCombineTypeConfig, smartInputData, true);
                            }
                            this.o = str;
                            break;
                        }
                    }
                }
                break;
            case -155320017:
                if (type.equals("live_popup_card_show_entrance")) {
                    if (c19948512ue != null) {
                        objLIZIZ2 = c19948512ue.LIZIZ("room_id");
                    } else {
                        objLIZIZ2 = null;
                    }
                    String str3 = (String) objLIZIZ2;
                    if (str3 != null) {
                        if (c19948512ue != null) {
                            objLIZIZ6 = c19948512ue.LIZIZ("product_id");
                        }
                        String str4 = (String) objLIZIZ6;
                        if (str4 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onEvent type:");
                            sb.append(type);
                            sb.append(" roomId:");
                            sb.append(str3);
                            sb.append(" productId:");
                            sb.append(str4);
                            StringBuilderCache.release(sb);
                            break;
                        }
                    }
                }
                break;
            case 1552638240:
                if (type.equals("live_ecom_play_end")) {
                    if (c19948512ue != null) {
                        objLIZIZ = c19948512ue.LIZIZ("room_id");
                    } else {
                        objLIZIZ = null;
                    }
                    String str5 = (String) objLIZIZ;
                    if (str5 != null) {
                        C131T c131t = this.k;
                        if (c131t != null) {
                            c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                        }
                        SmartLivePopupCardPreloadConfig smartLivePopupCardPreloadConfig = this.f;
                        if (smartLivePopupCardPreloadConfig != null && (track = smartLivePopupCardPreloadConfig.getTrack()) != null) {
                            SmartDataTrackerService.Companion.getClass();
                            if (C131S.LIZ.enable(track.getScene())) {
                                SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
                                smartInputData2.importantMap().put("room_id", str5);
                                C19942312te c19942312te = C19942412tf.LJII;
                                C19942412tf c19942412tfLIZ = C19942312te.LIZ(str5);
                                if (c19942412tfLIZ != null) {
                                    Iterator<Map.Entry<String, C19942612th>> it = c19942412tfLIZ.LJFF.entrySet().iterator();
                                    while (it.hasNext()) {
                                        C19942612th value = it.next().getValue();
                                        smartInputData2.importantMap().put(value.LIZIZ, value.LIZ);
                                    }
                                }
                                SmartDataTrackerService.Companion.getClass();
                                C131S.LIZ.onSceneRealCheckAndReport(track.getScene(), smartInputData2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1728664494:
                if (type.equals("live_ecom_play_begin") && c19948512ue != null && c19948512ue.LIZIZ("room_id") != null && !this.f4017m) {
                    LJIIIZ();
                    this.f4017m = true;
                    break;
                }
                break;
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartLivePopupCardPreloadConfig smartLivePopupCardPreloadConfig;
        final long jCurrentTimeMillis;
        int i;
        Object obj = null;
        if (smartInputData != null && enable() && (smartLivePopupCardPreloadConfig = this.f) != null) {
            int i2 = smartLivePopupCardPreloadConfig.skipCount;
            if (i2 > 0 && (i = this.h) < i2) {
                this.h = i + 1;
            } else {
                PortraitFilterConfig filters = smartLivePopupCardPreloadConfig.getFilters();
                if (filters != null) {
                    PortraitFilterConfig.Companion.getClass();
                    if (!C1760140vnN.LIZ(filters)) {
                        this.i = true;
                    } else {
                        this.i = false;
                    }
                }
                long j2 = this.n;
                if (j2 <= 0) {
                    j2 = j;
                }
                Map<String, Object> map = smartInputData.LJ;
                if (map != null) {
                    ((HashMap) map).get("room_id");
                }
                Map<String, Object> map2 = smartInputData.LJ;
                if (map2 != null) {
                    obj = ((HashMap) map2).get("product_id");
                }
                final String str = (String) obj;
                Map<String, Object> map3 = smartInputData.LJ;
                if (map3 != null) {
                    ((HashMap) map3).get("promotion_id");
                }
                this.p = str;
                if (C20011013Bh.LIZ) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = 0;
                }
                SmartService smartService = this.g;
                if (smartService != null) {
                    smartService.LJIIJJI(j2, smartInputData, new SmartService.Callback() { // from class: X.12xQ
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) {
                            float fLIZIZ;
                            C131T c131t;
                            Number number;
                            if (C20011013Bh.LIZ) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("runAsyncDelay end cost:");
                                sb.append(jCurrentTimeMillis2);
                                sb.append(" result:");
                                sb.append(smartOutputData);
                                sb.append(" productId:");
                                sb.append(str);
                                sb.append(" lastRunProductId:");
                                sb.append(this.p);
                                sb.append(" extInputs:");
                                sb.append(C199875132g.LJIIJ(smartInputData));
                                StringBuilderCache.release(sb);
                            }
                            Object extData = null;
                            if (smartOutputData != null) {
                                extData = smartOutputData.getExtData("threshold");
                            }
                            if ((extData instanceof Number) && (number = (Number) extData) != null) {
                                fLIZIZ = number.floatValue();
                            } else {
                                Calendar calendar = C19975512z0.LIZ;
                                C19965612xP c19965612xP = this;
                                fLIZIZ = C19975512z0.LIZIZ(c19965612xP.f, c19965612xP.l);
                            }
                            if (smartOutputData != null) {
                                smartOutputData.LIZJ().put("threshold", Float.valueOf(fLIZIZ));
                                if (smartOutputData.getValue() != null && (c131t = this.k) != null) {
                                    c131t.LIZLLL().put("threshold", Float.valueOf(fLIZIZ));
                                }
                            }
                            SmartService.Callback callback2 = callback;
                            if (callback2 != null) {
                                callback2.onSmartResult(smartOutputData);
                            }
                        }
                    });
                    return;
                }
                return;
            }
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
