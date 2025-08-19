package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.ab.SmartHARExperiment$SmartHarModel;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.ml.impl.har.SmartHARServiceImpl;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.138P, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C138P implements InterfaceC200033138i {
    public final SmartHARExperiment$SmartHarModel LIZ;
    public final boolean LIZIZ;
    public SmartService LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC200033138i
    public final void unInit() {
    }

    @Override // X.InterfaceC200033138i
    public final boolean isReady() {
        SmartService smartService = this.LIZJ;
        if (smartService != null) {
            return smartService.LJI();
        }
        return false;
    }

    public C138P(SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel) {
        this.LIZ = smartHARExperiment$SmartHarModel;
        SmartHARService.Companion.getClass();
        this.LIZIZ = SmartHARService.debug;
    }

    @Override // X.InterfaceC200033138i
    public final void init(Context appConext) {
        String strLJ;
        Intrinsics.checkNotNullParameter(appConext, "appConext");
        SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel = this.LIZ;
        if (smartHARExperiment$SmartHarModel == null) {
            return;
        }
        String scene = smartHARExperiment$SmartHarModel.getScene();
        if (scene == null) {
            scene = "har_android";
        }
        smartHARExperiment$SmartHarModel.setScene(scene);
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.LIZJ = smartServiceLIZIZ;
        SmartServiceConfig smartServiceConfig = smartHARExperiment$SmartHarModel.toSmartServiceConfig(scene);
        smartServiceLIZIZ.LJFF(smartServiceConfig);
        if (smartServiceLIZIZ.enable()) {
            smartServiceLIZIZ.LJIIIZ();
            Intrinsics.checkNotNullParameter(smartServiceConfig, "<this>");
            SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(smartServiceConfig);
            if (smartSceneConfigLJIIJJI != null) {
                strLJ = C199875132g.LJ(smartSceneConfigLJIIJJI);
            } else {
                strLJ = null;
            }
            if (Intrinsics.areEqual(strLJ, "pitaya")) {
                this.LIZLLL = true;
            }
        }
    }

    @Override // X.InterfaceC200033138i
    public final void LIZ(float[] fArr, final C200028138d c200028138d) {
        long jCurrentTimeMillis;
        SmartService smartService = this.LIZJ;
        if (smartService != null && smartService.enable() && fArr != null) {
            final Ref.LongRef longRef = new Ref.LongRef();
            if (this.LIZIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            longRef.element = jCurrentTimeMillis;
            C138U c138u = C138Q.LIZ;
            if (c138u.LIZIZ) {
                c138u.LJIIIZ.LIZ = System.currentTimeMillis();
            }
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            if (this.LIZLLL) {
                smartInputData.LIZLLL().put("inputParams", fArr);
            } else {
                smartInputData.LIZLLL().put("har-inputs", fArr);
            }
            smartService.runAsync(smartInputData, new SmartService.Callback() { // from class: X.138R
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    int errorCode;
                    Number number;
                    float fFloatValue;
                    float fFloatValue2;
                    float fFloatValue3;
                    Number number2;
                    Number number3;
                    Number number4;
                    Map<String, Float> map;
                    Map<String, Float> map2;
                    Map<String, Float> map3;
                    Map<String, Float> map4;
                    Map<String, Float> map5;
                    float fFloatValue4;
                    Map<String, Object> map6;
                    Boolean boolValueOf;
                    if (this.LIZ.LIZIZ) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - longRef.element;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("predict onResult success:");
                        if (smartOutputData != null) {
                            boolValueOf = Boolean.valueOf(smartOutputData.success());
                        } else {
                            boolValueOf = null;
                        }
                        sb.append(boolValueOf);
                        sb.append(" cost:");
                        sb.append(jCurrentTimeMillis2);
                        sb.append(" result:");
                        sb.append(smartOutputData);
                        StringBuilderCache.release(sb);
                    }
                    if (smartOutputData != null) {
                        errorCode = smartOutputData.getErrorCode();
                    } else {
                        errorCode = -4;
                    }
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                    ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                    if (smartOutputData != null && smartOutputData.success()) {
                        SmartHARExperiment$SmartHarModel smartHARExperiment$SmartHarModel = this.LIZ.LIZ;
                        if (smartHARExperiment$SmartHarModel != null && smartHARExperiment$SmartHarModel.isMultiTask) {
                            SmartOutputData smartOutputDataLJI = smartOutputData.LJI("prediction_task_0");
                            SmartOutputData smartOutputDataLJI2 = smartOutputData.LJI("prediction_task_1");
                            SmartOutputData smartOutputDataLJI3 = smartOutputData.LJI("prediction_task_2");
                            if (this.LIZ.LIZLLL) {
                                if (smartOutputDataLJI != null) {
                                    map6 = smartOutputDataLJI.LIZLLL;
                                } else {
                                    map6 = null;
                                }
                                smartOutputData.LIZLLL = map6;
                            } else {
                                if (smartOutputDataLJI != null) {
                                    map = smartOutputDataLJI.LIZIZ;
                                } else {
                                    map = null;
                                }
                                smartOutputData.LIZIZ = map;
                                if (smartOutputDataLJI2 != null && (map3 = smartOutputDataLJI2.LIZIZ) != null) {
                                    concurrentHashMap2.putAll(map3);
                                }
                                if (smartOutputDataLJI3 != null && (map2 = smartOutputDataLJI3.LIZIZ) != null) {
                                    concurrentHashMap3.putAll(map2);
                                }
                            }
                            C138U c138u2 = C138Q.LIZ;
                            if (smartOutputDataLJI2 != null) {
                                map4 = smartOutputDataLJI2.LIZIZ;
                            } else {
                                map4 = null;
                            }
                            if (smartOutputDataLJI3 != null) {
                                map5 = smartOutputDataLJI3.LIZIZ;
                            } else {
                                map5 = null;
                            }
                            c138u2.getClass();
                            C138T c138t = new C138T();
                            c138u2.LJIILJJIL = c138t;
                            float fFloatValue5 = -1.0f;
                            if (map4 != null && (!map4.isEmpty())) {
                                C138W c138w = new C138W(map4);
                                c138t.LIZ = c138w.LIZ;
                                Float f = map4.get(c138w.LIZIZ);
                                if (f != null) {
                                    fFloatValue4 = f.floatValue();
                                } else {
                                    fFloatValue4 = -1.0f;
                                }
                                c138t.LIZIZ = fFloatValue4;
                            }
                            if (map5 != null && (!map5.isEmpty())) {
                                C138S c138s = new C138S(map5);
                                c138t.LIZJ = c138s.LIZ;
                                Float f2 = map5.get(c138s.LIZIZ);
                                if (f2 != null) {
                                    fFloatValue5 = f2.floatValue();
                                }
                                c138t.LIZLLL = fFloatValue5;
                            }
                        }
                        if (this.LIZ.LIZLLL) {
                            Map<String, Object> map7 = smartOutputData.LIZLLL;
                            if (map7 != null && map7.containsKey("0")) {
                                Object obj = map7.get("0");
                                if (obj instanceof Number) {
                                    number = (Number) obj;
                                } else {
                                    number = null;
                                }
                                float fFloatValue6 = 0.0f;
                                if (number != null) {
                                    fFloatValue = number.floatValue();
                                } else {
                                    fFloatValue = 0.0f;
                                }
                                concurrentHashMap.put("0", Float.valueOf(fFloatValue));
                                Object obj2 = map7.get("2");
                                if ((obj2 instanceof Number) && (number4 = (Number) obj2) != null) {
                                    fFloatValue2 = number4.floatValue();
                                } else {
                                    fFloatValue2 = 0.0f;
                                }
                                concurrentHashMap.put("2", Float.valueOf(fFloatValue2));
                                Object obj3 = map7.get(ProfileManager.VERSION);
                                if ((obj3 instanceof Number) && (number3 = (Number) obj3) != null) {
                                    fFloatValue3 = number3.floatValue();
                                } else {
                                    fFloatValue3 = 0.0f;
                                }
                                concurrentHashMap.put(ProfileManager.VERSION, Float.valueOf(fFloatValue3));
                                Object obj4 = map7.get("3");
                                if ((obj4 instanceof Number) && (number2 = (Number) obj4) != null) {
                                    fFloatValue6 = number2.floatValue();
                                }
                                concurrentHashMap.put("3", Float.valueOf(fFloatValue6));
                            }
                        } else {
                            Map<String, Float> map8 = smartOutputData.LIZIZ;
                            if (map8 != null) {
                                concurrentHashMap.putAll(map8);
                            }
                        }
                    }
                    C138U c138u3 = C138Q.LIZ;
                    if (c138u3.LIZIZ) {
                        c138u3.LJIIIZ.LIZIZ = System.currentTimeMillis();
                        c138u3.LJIIJJI = errorCode;
                    }
                    C138X c138x = c200028138d;
                    if (c138x != null) {
                        ((C200028138d) c138x).LIZ(!concurrentHashMap.isEmpty(), errorCode, concurrentHashMap, concurrentHashMap2, concurrentHashMap3);
                    }
                }
            });
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(fArr, "har_array");
            c19948512ue.LJIIJJI(Long.valueOf(System.currentTimeMillis()), "timestamp");
            MLCommonService.Companion.getClass();
            C03W1.LIZ.onNotifyCommonEvent("har_sensor_change", c19948512ue);
            ConcurrentHashSet<InterfaceC199913133s> concurrentHashSet = SmartHARServiceImpl.v;
            if (concurrentHashSet != null) {
                Iterator<InterfaceC199913133s> it = concurrentHashSet.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(System.currentTimeMillis(), fArr);
                }
                return;
            }
            return;
        }
        c200028138d.LIZ(false, -3, new HashMap(), null, null);
    }
}
