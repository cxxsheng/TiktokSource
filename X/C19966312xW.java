package X;

import Y.ACallableS427S0100000_40;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.live_ecom.SmartLiveCartPreloadConfig;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12xW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19966312xW extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4018t = 0;
    public boolean e;
    public SmartLiveCartPreloadConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public FeatureCombineTypeConfig j;
    public C131T k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f4019m;
    public boolean n;
    public long o;
    public String p;
    public String q;
    public String r;
    public boolean s;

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

    public C19966312xW() {
        super("smart_live_cart_preload");
        this.l = 0.5f;
        this.f4019m = 0.5f;
        this.o = 200L;
        Task.callInBackground(new ACallableS427S0100000_40(this, 37));
    }

    public final void LJIILJJIL() {
        FeatureCombineTypeConfig fTypeCombine;
        InputFeaturesConfig predict;
        synchronized (this) {
            if (this.e) {
                return;
            }
            this.e = true;
            if (!C19966612xZ.LIZIZ) {
                C19966612xZ.LIZ = (SmartLiveCartPreloadConfig) ABManager.getInstance().getValueSafely(true, "smart_live_cart_preload", 31744, SmartLiveCartPreloadConfig.class, null);
                C19966612xZ.LIZIZ = true;
            }
            SmartLiveCartPreloadConfig smartLiveCartPreloadConfig = C19966612xZ.LIZ;
            if (smartLiveCartPreloadConfig == null) {
                return;
            }
            this.f = smartLiveCartPreloadConfig;
            this.o = smartLiveCartPreloadConfig.runDelay;
            String scene = smartLiveCartPreloadConfig.getScene();
            if (scene == null) {
                scene = "smart_live_cart_preload";
            }
            SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
            if (smartServiceLIZIZ == null) {
                return;
            }
            this.g = smartServiceLIZIZ;
            smartServiceLIZIZ.LJFF(smartLiveCartPreloadConfig.toSmartServiceConfig(scene));
            if (enable()) {
                this.l = smartLiveCartPreloadConfig.threshold;
                this.f4019m = smartLiveCartPreloadConfig.getViewThreshold();
                MLCommonService.Companion.getClass();
                IMLCommonService iMLCommonService = C03W1.LIZ;
                iMLCommonService.addCommonEventListener("live_cart_tag_show_entrance", this);
                iMLCommonService.addCommonEventListener("live_cart_tag_click_entrance", this);
                iMLCommonService.addCommonEventListener("live_ecom_play_end", this);
                OneSmartDataTrackConfig track = smartLiveCartPreloadConfig.getTrack();
                if (track == null || (predict = track.getPredict()) == null || (fTypeCombine = predict.getFTypeCombine()) == null) {
                    InputFeaturesConfig features = smartLiveCartPreloadConfig.getFeatures();
                    if (features != null) {
                        fTypeCombine = features.getFTypeCombine();
                    } else {
                        fTypeCombine = null;
                    }
                }
                this.j = fTypeCombine;
                C131T c131tLIZ = C19951012v3.LIZ(scene);
                if (c131tLIZ != null && smartLiveCartPreloadConfig.nextRealCnt > 0) {
                    this.k = c131tLIZ;
                    c131tLIZ.LJIIIIZZ(smartLiveCartPreloadConfig, this);
                }
            }
        }
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        String str = (String) monitorData.LIZIZ.importantMap().get("room_id");
        C19942312te c19942312te = C19942412tf.LJII;
        C19942412tf c19942412tfLIZ = C19942312te.LIZ(str);
        JSONObject jSONObject2 = monitorData.LJFF;
        String str2 = "true";
        if (jSONObject2.has("threshold") && jSONObject2.has("view_threshold")) {
            double dOptDouble = jSONObject2.optDouble("threshold", 0.0d);
            double dOptDouble2 = jSONObject2.optDouble("view_threshold", 0.0d);
            double dOptDouble3 = jSONObject.optDouble("f_result", 0.0d);
            if (dOptDouble3 >= dOptDouble) {
                obj = "true";
            } else {
                obj = "false";
            }
            jSONObject.put("s_result", obj);
            if (dOptDouble3 >= dOptDouble2) {
                obj2 = "true";
            } else {
                obj2 = "false";
            }
            jSONObject.put("s_result_view", obj2);
        }
        if (C19948712ug.LIZJ(c19942412tfLIZ, "ec_cert_click", 0.0f) <= 0.0f) {
            str2 = "false";
        }
        jSONObject.put("ss_result", str2);
        return false;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Object objLIZIZ;
        Object objLIZIZ2;
        OneSmartDataTrackConfig track;
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != -781522137) {
            if (iHashCode != 1106534398) {
                if (iHashCode == 1552638240 && type.equals("live_ecom_play_end")) {
                    if (c19948512ue != null) {
                        objLIZIZ2 = c19948512ue.LIZIZ("room_id");
                    } else {
                        objLIZIZ2 = null;
                    }
                    String str = (String) objLIZIZ2;
                    if (str == null) {
                        return;
                    }
                    if (TextUtils.equals(str, this.p)) {
                        this.p = null;
                    }
                    if (this.s) {
                        this.q = str;
                    }
                    C131T c131t = this.k;
                    if (c131t != null) {
                        c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                    }
                    SmartLiveCartPreloadConfig smartLiveCartPreloadConfig = this.f;
                    if (smartLiveCartPreloadConfig != null && (track = smartLiveCartPreloadConfig.getTrack()) != null) {
                        C199864131v c199864131v = SmartDataTrackerService.Companion;
                        c199864131v.getClass();
                        ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
                        if (iSmartDataTrackerService.enable(track.getScene())) {
                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                            smartInputData.importantMap().put("room_id", str);
                            c199864131v.getClass();
                            iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputData);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (type.equals("live_cart_tag_click_entrance")) {
                if (c19948512ue != null) {
                    objLIZIZ = c19948512ue.LIZIZ("room_id");
                } else {
                    objLIZIZ = null;
                }
                String str2 = (String) objLIZIZ;
                if (str2 == null) {
                    return;
                }
                FeatureCombineTypeConfig featureCombineTypeConfig = this.j;
                if (featureCombineTypeConfig != null && !Intrinsics.areEqual(this.p, str2)) {
                    SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
                    smartInputData2.importantMap().put("room_id", str2);
                    MLDataCenterService.Companion.getClass();
                    C19940212tJ.LIZ.updateCombineTrackInfo(this.c, featureCombineTypeConfig, smartInputData2, true);
                }
                this.p = str2;
                return;
            }
            return;
        }
        if (type.equals("live_cart_tag_show_entrance") && c19948512ue != null && c19948512ue.LIZIZ("room_id") != null && !this.n) {
            LJIIIZ();
            this.n = true;
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartLiveCartPreloadConfig smartLiveCartPreloadConfig;
        int i;
        Object obj = null;
        if (smartInputData != null && enable() && (smartLiveCartPreloadConfig = this.f) != null) {
            int i2 = smartLiveCartPreloadConfig.skipCount;
            if (i2 > 0 && (i = this.h) < i2) {
                this.h = i + 1;
            } else {
                PortraitFilterConfig filters = smartLiveCartPreloadConfig.getFilters();
                if (filters != null) {
                    PortraitFilterConfig.Companion.getClass();
                    if (!C1760140vnN.LIZ(filters)) {
                        this.i = true;
                    } else {
                        this.i = false;
                    }
                }
                long j2 = this.o;
                if (j2 > 0) {
                    j = j2;
                }
                Map<String, Object> map = smartInputData.LJ;
                if (map != null) {
                    obj = ((HashMap) map).get("room_id");
                }
                final String str = (String) obj;
                this.r = str;
                this.s = true;
                C20010613Bd.LIZJ(j, new Runnable() { // from class: X.12xY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3;
                        final long jCurrentTimeMillis;
                        C19966312xW c19966312xW = this.a;
                        c19966312xW.s = false;
                        if (TextUtils.equals(str, c19966312xW.r) && !TextUtils.equals(str, this.a.q) && !TextUtils.equals(str, this.a.p)) {
                            if (C20011013Bh.LIZ) {
                                jCurrentTimeMillis = System.currentTimeMillis();
                            } else {
                                jCurrentTimeMillis = 0;
                            }
                            final C19966312xW c19966312xW2 = this.a;
                            SmartService smartService = c19966312xW2.g;
                            if (smartService != null) {
                                final SmartInputData smartInputData2 = smartInputData;
                                final SmartService.Callback callback2 = callback;
                                smartService.runAsync(smartInputData2, new SmartService.Callback() { // from class: X.12xX
                                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                    public final void onSmartResult(SmartOutputData smartOutputData) {
                                        C19966312xW c19966312xW3;
                                        C131T c131t;
                                        if (C20011013Bh.LIZ) {
                                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("runAsyncDelay end cost:");
                                            sb.append(jCurrentTimeMillis2);
                                            sb.append(" result:");
                                            sb.append(smartOutputData);
                                            sb.append(" extInputs:");
                                            sb.append(C199875132g.LJIIJ(smartInputData2));
                                            StringBuilderCache.release(sb);
                                        }
                                        Calendar calendar = C19975512z0.LIZ;
                                        C19966312xW c19966312xW4 = c19966312xW2;
                                        float fLIZIZ = C19975512z0.LIZIZ(c19966312xW4.f, c19966312xW4.l);
                                        if (smartOutputData != null) {
                                            smartOutputData.LIZJ().put("threshold", Float.valueOf(fLIZIZ));
                                        }
                                        if (smartOutputData != null) {
                                            smartOutputData.LIZJ().put("view_threshold", Float.valueOf(c19966312xW2.f4019m));
                                            if (smartOutputData.getValue() != null && (c131t = (c19966312xW3 = c19966312xW2).k) != null) {
                                                ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
                                                concurrentHashMapLIZLLL.put("threshold", Float.valueOf(fLIZIZ));
                                                concurrentHashMapLIZLLL.put("view_threshold", Float.valueOf(c19966312xW3.f4019m));
                                            }
                                        }
                                        SmartService.Callback callback3 = callback2;
                                        if (callback3 != null) {
                                            callback3.onSmartResult(smartOutputData);
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        if (TextUtils.equals(str, this.a.q)) {
                            this.a.q = null;
                        }
                        C19966312xW c19966312xW3 = this.a;
                        C131T c131t = c19966312xW3.k;
                        if (c131t != null) {
                            String str2 = str;
                            SmartInputData smartInputData3 = smartInputData;
                            c131t.LJI();
                            if (TextUtils.equals(str2, c19966312xW3.p)) {
                                i3 = -101;
                            } else {
                                i3 = -100;
                            }
                            c131t.LJII(smartInputData3, new SmartOutputData(i3), null);
                        }
                    }
                });
                return;
            }
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
