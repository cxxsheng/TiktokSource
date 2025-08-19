package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.task_page.SmartTaskVolumeAdjustmentConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt__RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.133P, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C133P extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int o = 0;
    public boolean e;
    public SmartTaskVolumeAdjustmentConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public long j;
    public long k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f4053m;
    public float n;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    public C133P() {
        super("smart_task_volume_adjustment");
        this.l = 0.67f;
        this.n = 1.5f;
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

    public final SmartOutputData LJIILLIIL(float f) {
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
        mapLIZJ.put("success", Boolean.TRUE);
        float fMin = Math.min(Math.max(f, this.f4053m), this.n);
        mapLIZJ.put("volumeCoefficient", Float.valueOf(fMin));
        smartOutputData.LJ = 0;
        smartOutputData.LIZJ = Float.valueOf(fMin);
        return smartOutputData;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        SmartOutputData smartOutputDataRunSync = null;
        if (smartInputData != null && !LJIILL(smartInputData)) {
            if (C20011013Bh.LIZ) {
                System.currentTimeMillis();
            }
            try {
                SmartService smartService = this.g;
                if (smartService != null) {
                    smartOutputDataRunSync = smartService.runSync(smartInputData);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.tas2.sma20", "rusy", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (C20011013Bh.LIZ) {
                System.currentTimeMillis();
                Objects.toString(smartOutputDataRunSync);
                C199875132g.LJIIJ(smartInputData);
            }
        }
        return smartOutputDataRunSync;
    }

    public final boolean LJIILL(SmartInputData smartInputData) {
        SmartTaskVolumeAdjustmentConfig smartTaskVolumeAdjustmentConfig;
        Object obj;
        Map<String, Object> mapImportantMap;
        if (!enable() || (smartTaskVolumeAdjustmentConfig = this.f) == null) {
            return true;
        }
        int i = smartTaskVolumeAdjustmentConfig.skipCount;
        if (i > 0 && this.h < i) {
            if (smartInputData != null && (mapImportantMap = smartInputData.importantMap()) != null) {
                obj = mapImportantMap.get("moment");
            } else {
                obj = null;
            }
            if (TextUtils.equals(String.valueOf(obj), "play")) {
                this.h++;
                return true;
            }
        }
        if (smartTaskVolumeAdjustmentConfig.runTimeGap > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.j < smartTaskVolumeAdjustmentConfig.runTimeGap) {
                return true;
            }
            this.j = jCurrentTimeMillis;
        }
        PortraitFilterConfig filters = smartTaskVolumeAdjustmentConfig.getFilters();
        if (filters != null) {
            PortraitFilterConfig.Companion.getClass();
            if (!C1760140vnN.LIZ(filters)) {
                this.i = true;
                return true;
            }
            this.i = false;
        }
        return false;
    }

    public final float LJIILJJIL(SmartTaskVolumeAdjustmentConfig.ModuleConfig moduleConfig) {
        List<SmartTaskVolumeAdjustmentConfig.FeatureConfig> strategyConfig;
        String featureName;
        C964160b5X c964160b5X;
        String valueType;
        Object objLJFF;
        List<Map<String, Float>> strategyBucket;
        Float floatOrNull;
        SmartTaskVolumeAdjustmentConfig.LinearConfig strategyLinear;
        Map<String, Float> strategyEnum;
        if (moduleConfig != null && (strategyConfig = moduleConfig.getStrategyConfig()) != null) {
            if (strategyConfig.isEmpty()) {
                return this.l;
            }
            JSONObject jSONObject = null;
            List<C964160b5X> listMutableListOf = null;
            boolean z = false;
            float f = 0.0f;
            float f2 = 0.0f;
            for (SmartTaskVolumeAdjustmentConfig.FeatureConfig featureConfig : strategyConfig) {
                if (featureConfig == null || (featureName = featureConfig.getFeatureName()) == null) {
                    featureName = "";
                }
                if (featureConfig != null) {
                    float weight = featureConfig.getWeight();
                    String strategyType = featureConfig.getStrategyType();
                    if (strategyType == null || (valueType = featureConfig.getValueType()) == null || (objLJFF = C134Q.b.LJFF(featureName, jSONObject)) == null) {
                        c964160b5X = new C964160b5X(this.l, weight, false);
                    } else {
                        int iHashCode = strategyType.hashCode();
                        if (iHashCode != -1378203158) {
                            if (iHashCode != -1102672091) {
                                if (iHashCode != 3118337 || !strategyType.equals("enum") || (strategyEnum = featureConfig.getStrategyEnum()) == null) {
                                    c964160b5X = new C964160b5X(this.l, weight, false);
                                } else {
                                    Float f3 = strategyEnum.get(objLJFF.toString());
                                    if (f3 == null) {
                                        c964160b5X = new C964160b5X(this.l, weight, true);
                                    } else {
                                        c964160b5X = new C964160b5X(f3.floatValue(), weight, true);
                                    }
                                }
                            } else if (strategyType.equals("linear") && !TextUtils.equals("string", valueType) && (strategyLinear = featureConfig.getStrategyLinear()) != null) {
                                float scale = strategyLinear.getScale();
                                SmartTaskVolumeAdjustmentConfig.LinearConfig strategyLinear2 = featureConfig.getStrategyLinear();
                                if (strategyLinear2 != null) {
                                    float bias = strategyLinear2.getBias();
                                    Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(objLJFF.toString());
                                    if (floatOrNull2 == null) {
                                        c964160b5X = new C964160b5X(this.l, weight, false);
                                    } else {
                                        c964160b5X = new C964160b5X((floatOrNull2.floatValue() * scale) + bias, weight, true);
                                    }
                                } else {
                                    c964160b5X = new C964160b5X(this.l, weight, false);
                                }
                            } else {
                                c964160b5X = new C964160b5X(this.l, weight, false);
                            }
                        } else if (strategyType.equals("bucket") && !TextUtils.equals("string", valueType) && (strategyBucket = featureConfig.getStrategyBucket()) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(objLJFF.toString())) != null && (!strategyBucket.isEmpty())) {
                            Iterator<Map<String, Float>> it = strategyBucket.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Map<String, Float> next = it.next();
                                    Float f4 = next.get("start");
                                    if (f4 != null) {
                                        float fFloatValue = f4.floatValue();
                                        Float f5 = next.get("end");
                                        if (f5 != null) {
                                            float fFloatValue2 = f5.floatValue();
                                            Float f6 = next.get("value");
                                            if (f6 != null) {
                                                float fFloatValue3 = f6.floatValue();
                                                if (RangesKt__RangesKt.rangeTo(fFloatValue, fFloatValue2).contains(floatOrNull)) {
                                                    c964160b5X = new C964160b5X(fFloatValue3, weight, true);
                                                    break;
                                                }
                                            } else {
                                                continue;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                } else {
                                    c964160b5X = new C964160b5X(this.l, weight, true);
                                    break;
                                }
                            }
                        } else {
                            c964160b5X = new C964160b5X(this.l, weight, false);
                        }
                    }
                } else {
                    c964160b5X = new C964160b5X(this.l, 0.0f, false);
                }
                f2 += c964160b5X.LIZ * c964160b5X.LIZIZ;
                if (moduleConfig.getWeightNormalize()) {
                    if (c964160b5X.LIZJ) {
                        f += c964160b5X.LIZIZ;
                    } else {
                        z = true;
                    }
                    if (listMutableListOf == null) {
                        listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c964160b5X);
                    } else {
                        listMutableListOf.add(c964160b5X);
                    }
                }
                jSONObject = null;
            }
            if (moduleConfig.getWeightNormalize() && listMutableListOf != null && z) {
                if (f <= 0.0f) {
                    return this.l;
                }
                f2 = 0.0f;
                for (C964160b5X c964160b5X2 : listMutableListOf) {
                    if (c964160b5X2.LIZJ) {
                        f2 += (c964160b5X2.LIZ * c964160b5X2.LIZIZ) / f;
                    }
                }
            }
            return f2;
        }
        return this.l;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        SmartTaskVolumeAdjustmentConfig smartTaskVolumeAdjustmentConfig;
        Aweme awemeLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "task_page_visible_2")) {
            SmartTaskVolumeAdjustmentConfig smartTaskVolumeAdjustmentConfig2 = this.f;
            if ((smartTaskVolumeAdjustmentConfig2 != null && smartTaskVolumeAdjustmentConfig2.getOpenForTrack()) || ((smartTaskVolumeAdjustmentConfig = this.f) != null && smartTaskVolumeAdjustmentConfig.getTriggerByDefault())) {
                String strLJIIIZ = null;
                if (c19948512ue != null) {
                    awemeLIZ = C19947612uV.LIZ(c19948512ue);
                    strLJIIIZ = c19948512ue.LJIIIZ("enterType");
                } else {
                    awemeLIZ = null;
                }
                LJIIJJI(0L, C199875132g.LJFF(awemeLIZ, strLJIIIZ), new SmartService.Callback() { // from class: X.133Q
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        this.LIZ.LJIIIIZZ(smartOutputData);
                    }
                });
            }
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, final SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartOutputData smartOutputDataLJIILLIIL = null;
        if (smartInputData != null && !LJIILL(smartInputData)) {
            long j2 = this.k;
            final long jCurrentTimeMillis = 0;
            if (j2 > 0) {
                j = j2;
            }
            if (C20011013Bh.LIZ) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SmartTaskVolumeAdjustmentConfig smartTaskVolumeAdjustmentConfig = this.f;
            if (smartTaskVolumeAdjustmentConfig != null && smartTaskVolumeAdjustmentConfig.getUseClientModule()) {
                try {
                    float f = this.l;
                    SmartTaskVolumeAdjustmentConfig smartTaskVolumeAdjustmentConfig2 = this.f;
                    if (smartTaskVolumeAdjustmentConfig2 == null) {
                        smartOutputDataLJIILLIIL = LJIILLIIL(f);
                    } else {
                        smartOutputDataLJIILLIIL = LJIILLIIL(LJIILJJIL(smartTaskVolumeAdjustmentConfig2.getModuleConfig()));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.tas2.sma20", "ruclimod2", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (callback != null) {
                    callback.onSmartResult(smartOutputDataLJIILLIIL);
                }
                System.currentTimeMillis();
                return;
            }
            SmartService smartService = this.g;
            if (smartService != null) {
                smartService.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.12y9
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
