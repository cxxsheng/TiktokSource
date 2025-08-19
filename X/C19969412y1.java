package X;

import Y.ACallableS427S0100000_40;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.live_ecom.SmartLiveCartCommodityPreloadConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12y1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19969412y1 extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int q = 0;
    public boolean e;
    public SmartLiveCartCommodityPreloadConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public C131T j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f4023m;
    public String n;
    public ArrayList<String> o;
    public ArrayList<String> p;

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

    public C19969412y1() {
        super("smart_live_cart_commodity_preload");
        this.k = 0.5f;
        this.o = new ArrayList<>();
        Task.callInBackground(new ACallableS427S0100000_40(this, 36));
    }

    public final void LJIILJJIL() {
        InputFeaturesConfig features;
        InputFeaturesConfig predict;
        synchronized (this) {
            if (this.e) {
                return;
            }
            this.e = true;
            if (!C19969612y3.LIZIZ) {
                C19969612y3.LIZ = (SmartLiveCartCommodityPreloadConfig) ABManager.getInstance().getValueSafely(true, "smart_live_cart_commodity_preload", 31744, SmartLiveCartCommodityPreloadConfig.class, null);
                C19969612y3.LIZIZ = true;
            }
            SmartLiveCartCommodityPreloadConfig smartLiveCartCommodityPreloadConfig = C19969612y3.LIZ;
            if (smartLiveCartCommodityPreloadConfig == null) {
                return;
            }
            this.f = smartLiveCartCommodityPreloadConfig;
            this.f4023m = smartLiveCartCommodityPreloadConfig.runDelay;
            String scene = smartLiveCartCommodityPreloadConfig.getScene();
            if (scene == null) {
                scene = "smart_live_cart_commodity_preload";
            }
            SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
            if (smartServiceLIZIZ == null) {
                return;
            }
            this.g = smartServiceLIZIZ;
            smartServiceLIZIZ.LJFF(smartLiveCartCommodityPreloadConfig.toSmartServiceConfig(scene));
            if (enable()) {
                this.k = smartLiveCartCommodityPreloadConfig.threshold;
                MLCommonService.Companion.getClass();
                IMLCommonService iMLCommonService = C03W1.LIZ;
                iMLCommonService.addCommonEventListener("live_ecom_play_begin", this);
                iMLCommonService.addCommonEventListener("live_ecom_list_open", this);
                iMLCommonService.addCommonEventListener("live_ecom_list_close", this);
                iMLCommonService.addCommonEventListener("live_ecom_enter_pdp", this);
                OneSmartDataTrackConfig track = smartLiveCartCommodityPreloadConfig.getTrack();
                if ((track == null || (predict = track.getPredict()) == null || predict.getFTypeCombine() == null) && (features = smartLiveCartCommodityPreloadConfig.getFeatures()) != null) {
                    features.getFTypeCombine();
                }
                C131T c131tLIZ = C19951012v3.LIZ(scene);
                if (c131tLIZ != null && smartLiveCartCommodityPreloadConfig.nextRealCnt > 0) {
                    this.j = c131tLIZ;
                    c131tLIZ.LJIIIIZZ(smartLiveCartCommodityPreloadConfig, this);
                }
            }
        }
    }

    public static String LJIILL(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                if (arrayList.contains(next)) {
                    return String.valueOf(arrayList.indexOf(next) + 1);
                }
            }
            return "0";
        }
        return "0";
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        Map<String, Object> map = monitorData.LIZIZ.LJ;
        if (map != null) {
            obj = ((HashMap) map).get("promotions");
        } else {
            obj = null;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        ArrayList arrayList = (ArrayList) obj;
        JSONObject jSONObject2 = monitorData.LJFF;
        if (jSONObject2.has("threshold")) {
            double dOptDouble = jSONObject2.optDouble("threshold", 0.0d);
            String str = "0";
            String strOptString = jSONObject.optString("s_result", "0");
            if (jSONObject2.has("0")) {
                if (jSONObject2.optDouble("0") < dOptDouble) {
                    str = strOptString;
                }
                jSONObject.put("s_result", str);
            } else {
                jSONObject.put("s_result", "0");
            }
        }
        jSONObject.put("ss_result", LJIILL(arrayList, this.p));
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        ArrayList<String> arrayList;
        Object objLIZIZ;
        Object objLIZIZ2;
        OneSmartDataTrackConfig track;
        Intrinsics.checkNotNullParameter(type, "type");
        Object objLIZIZ3 = null;
        switch (type.hashCode()) {
            case 511551207:
                if (type.equals("live_ecom_list_close") && c19948512ue != null && (objLIZIZ2 = c19948512ue.LIZIZ("room_id")) != null) {
                    C131T c131t = this.j;
                    if (c131t != null) {
                        c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, null);
                    }
                    SmartLiveCartCommodityPreloadConfig smartLiveCartCommodityPreloadConfig = this.f;
                    if (smartLiveCartCommodityPreloadConfig != null && (track = smartLiveCartCommodityPreloadConfig.getTrack()) != null) {
                        SmartDataTrackerService.Companion.getClass();
                        ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
                        if (iSmartDataTrackerService.enable(track.getScene())) {
                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                            smartInputData.importantMap().put("room_id", objLIZIZ2);
                            smartInputData.importantMap().put("product_list", this.o);
                            smartInputData.importantMap().put("click_list", this.p);
                            smartInputData.importantMap().put("real_position", LJIILL(this.o, this.p));
                            iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputData);
                            break;
                        }
                    }
                }
                break;
            case 1540883323:
                if (type.equals("live_ecom_list_open")) {
                    if (c19948512ue != null) {
                        objLIZIZ = c19948512ue.LIZIZ("room_id");
                    } else {
                        objLIZIZ = null;
                    }
                    String str = (String) objLIZIZ;
                    if (str != null) {
                        this.n = str;
                        this.p = null;
                        break;
                    }
                }
                break;
            case 1728664494:
                if (type.equals("live_ecom_play_begin") && !this.l) {
                    LJIIIZ();
                    this.l = true;
                    break;
                }
                break;
            case 1907416389:
                if (type.equals("live_ecom_enter_pdp")) {
                    if (c19948512ue != null) {
                        objLIZIZ3 = c19948512ue.LIZIZ("product_id");
                    }
                    String str2 = (String) objLIZIZ3;
                    if (str2 != null) {
                        if (this.p == null) {
                            this.p = new ArrayList<>();
                        }
                        ArrayList<String> arrayList2 = this.p;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                        }
                        if (arrayList2.size() < 10 && !arrayList2.contains(str2) && (arrayList = this.p) != null) {
                            arrayList.add(str2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onEvent type:");
                        sb.append(type);
                        sb.append(" roomId:");
                        sb.append(this.n);
                        sb.append(" click_list:");
                        sb.append(this.p);
                        sb.append("  productId:");
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartLiveCartCommodityPreloadConfig smartLiveCartCommodityPreloadConfig;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        final long jCurrentTimeMillis;
        int i;
        Object obj8 = null;
        if (smartInputData != null && enable() && (smartLiveCartCommodityPreloadConfig = this.f) != null) {
            int i2 = smartLiveCartCommodityPreloadConfig.skipCount;
            if (i2 > 0 && (i = this.h) < i2) {
                this.h = i + 1;
            } else {
                PortraitFilterConfig filters = smartLiveCartCommodityPreloadConfig.getFilters();
                if (filters != null) {
                    PortraitFilterConfig.Companion.getClass();
                    if (!C1760140vnN.LIZ(filters)) {
                        this.i = true;
                    } else {
                        this.i = false;
                    }
                }
                long j2 = this.f4023m;
                if (j2 <= 0) {
                    j2 = j;
                }
                Map<String, Object> map = smartInputData.LJ;
                if (map != null) {
                    ((HashMap) map).get("room_id");
                }
                Map<String, Object> map2 = smartInputData.LJ;
                if (map2 != null) {
                    obj = ((HashMap) map2).get("promotions");
                } else {
                    obj = null;
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                final ArrayList<String> arrayList = (ArrayList) obj;
                this.o = arrayList;
                Map<String, Object> map3 = smartInputData.LJ;
                if (map3 != null) {
                    obj2 = ((HashMap) map3).get("live_recommend_info");
                } else {
                    obj2 = null;
                }
                HashMap map4 = (HashMap) GsonProtectorUtils.fromJson(new Gson(), (String) obj2, (Type) HashMap.class);
                Map<String, Object> mapImportantMap = smartInputData.importantMap();
                if (map4 != null) {
                    obj8 = map4.get("live_reason");
                }
                mapImportantMap.put("live_reason", obj8);
                if (map4 == null || (obj3 = map4.get("ecom_live_ee_current_plevel")) == null) {
                    obj3 = 0;
                }
                mapImportantMap.put("ecom_live_ee_current_plevel", obj3);
                if (map4 == null || (obj4 = map4.get("ecom_live_ee_preference_plevel")) == null) {
                    obj4 = 0;
                }
                mapImportantMap.put("ecom_live_ee_preference_plevel", obj4);
                if (map4 == null || (obj5 = map4.get("watch_activeness_l1")) == null) {
                    obj5 = 0;
                }
                mapImportantMap.put("watch_activeness_l1", obj5);
                if (map4 == null || (obj6 = map4.get("user_activeness")) == null) {
                    obj6 = 0;
                }
                mapImportantMap.put("user_activeness", obj6);
                if (map4 == null || (obj7 = map4.get("ulv_7d_score")) == null) {
                    obj7 = 0;
                }
                mapImportantMap.put("ulv_7d_score", obj7);
                if (C20011013Bh.LIZ) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = 0;
                }
                SmartService smartService = this.g;
                if (smartService != null) {
                    smartService.LJIIJJI(j2, smartInputData, new SmartService.Callback() { // from class: X.12y2
                        /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onSmartResult(com.ss.ugc.clientai.core.api.SmartOutputData r6) throws java.lang.NumberFormatException {
                            /*
                                r5 = this;
                                boolean r0 = X.C20011013Bh.LIZ
                                if (r0 == 0) goto L3a
                                long r2 = java.lang.System.currentTimeMillis()
                                long r0 = r1
                                long r2 = r2 - r0
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "runAsyncDelay end cost:"
                                r1.append(r0)
                                r1.append(r2)
                                java.lang.String r0 = " result:"
                                r1.append(r0)
                                r1.append(r6)
                                java.lang.String r0 = " productList:"
                                r1.append(r0)
                                java.util.ArrayList<java.lang.String> r0 = r3
                                r1.append(r0)
                                java.lang.String r0 = " extInputs:"
                                r1.append(r0)
                                com.ss.ugc.clientai.core.api.SmartInputData r0 = r4
                                java.lang.String r0 = X.C199875132g.LJIIJ(r0)
                                r1.append(r0)
                                com.bytedance.memoryx.StringBuilderCache.release(r1)
                            L3a:
                                java.lang.String r2 = "threshold"
                                r1 = 0
                                if (r6 == 0) goto L43
                                java.lang.Object r1 = r6.getExtData(r2)
                            L43:
                                boolean r0 = r1 instanceof java.lang.Number
                                if (r0 == 0) goto Le2
                                java.lang.Number r1 = (java.lang.Number) r1
                                if (r1 == 0) goto Le2
                                float r4 = r1.floatValue()
                            L4f:
                                if (r6 == 0) goto Ld5
                                java.util.Map r1 = r6.LIZJ()
                                java.lang.Float r0 = java.lang.Float.valueOf(r4)
                                r1.put(r2, r0)
                                java.lang.String r0 = r6.getLabel()
                                if (r0 == 0) goto Ld5
                                X.12y1 r0 = r5
                                X.131T r0 = r0.j
                                if (r0 == 0) goto L73
                                java.util.concurrent.ConcurrentHashMap r1 = r0.LIZLLL()
                                java.lang.Float r0 = java.lang.Float.valueOf(r4)
                                r1.put(r2, r0)
                            L73:
                                java.util.Map<java.lang.String, java.lang.Float> r3 = r6.LIZIZ
                                java.lang.String r2 = r6.getLabel()
                                java.lang.String r1 = "0"
                                if (r2 != 0) goto L7e
                                r2 = r1
                            L7e:
                                if (r3 == 0) goto Le0
                                boolean r0 = r3.containsKey(r1)
                                if (r0 == 0) goto Le0
                                java.lang.Object r0 = r3.get(r1)
                                java.lang.Float r0 = (java.lang.Float) r0
                                if (r0 == 0) goto Ldd
                                float r0 = r0.floatValue()
                            L92:
                                int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                                if (r0 < 0) goto Le0
                            L96:
                                int r3 = java.lang.Integer.parseInt(r1)
                                java.util.ArrayList r2 = new java.util.ArrayList
                                r2.<init>()
                                if (r3 == 0) goto Lbd
                                X.12y1 r0 = r5
                                java.util.ArrayList<java.lang.String> r0 = r0.o
                                int r0 = r0.size()
                                if (r3 > r0) goto Lbd
                                X.12y1 r0 = r5
                                java.util.ArrayList<java.lang.String> r1 = r0.o
                                int r0 = r3 + (-1)
                                java.lang.Object r1 = r1.get(r0)
                                java.lang.String r0 = "get(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                r2.add(r1)
                            Lbd:
                                java.util.Map r1 = r6.LIZJ()
                                java.lang.String r0 = "target_ids"
                                r1.put(r0, r2)
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "result:"
                                r1.append(r0)
                                r1.append(r6)
                                com.bytedance.memoryx.StringBuilderCache.release(r1)
                            Ld5:
                                com.ss.ugc.clientai.core.api.SmartService$Callback r0 = r6
                                if (r0 == 0) goto Ldc
                                r0.onSmartResult(r6)
                            Ldc:
                                return
                            Ldd:
                                r0 = 1065353216(0x3f800000, float:1.0)
                                goto L92
                            Le0:
                                r1 = r2
                                goto L96
                            Le2:
                                java.util.Calendar r0 = X.C19975512z0.LIZ
                                X.12y1 r0 = r5
                                com.ss.android.ugc.aweme.ml.impl.live_ecom.SmartLiveCartCommodityPreloadConfig r1 = r0.f
                                float r0 = r0.k
                                float r4 = X.C19975512z0.LIZIZ(r1, r0)
                                goto L4f
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C19969512y2.onSmartResult(com.ss.ugc.clientai.core.api.SmartOutputData):void");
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
