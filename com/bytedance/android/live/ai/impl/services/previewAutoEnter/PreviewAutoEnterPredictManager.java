package com.bytedance.android.live.ai.impl.services.previewAutoEnter;

import X.C2359291HGy;
import X.C911850ZjA;
import X.C912250Zjo;
import X.InterfaceC910970Zhk;
import X.InterfaceC911610Zim;
import X.InterfaceC912590ZkM;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PreviewAutoEnterPredictManager implements InterfaceC911610Zim {
    public static final PreviewAutoEnterPredictManager a = new PreviewAutoEnterPredictManager();
    public static final Map<Long, WeakReference<InterfaceC910970Zhk>> b = new LinkedHashMap();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(152));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(153));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(151));

    public static C912250Zjo LIZIZ() {
        return (C912250Zjo) c.getValue();
    }

    public final Keva LIZJ() {
        Object value = d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
        boolean z;
        int i;
        InterfaceC910970Zhk interfaceC910970Zhk;
        boolean z2;
        boolean z3;
        String str;
        InterfaceC912590ZkM featureManager;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        Object feature = null;
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            feature = featureManager.getFeature("cur_minute_in_day", 0);
        }
        linkedHashMap.put("predict_minute_in_day", String.valueOf(feature));
        if (inferResponse.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z && (inferResponse instanceof C911850ZjA)) {
            PreviewAutoEnterPredictResultStrategy previewAutoEnterPredictResultStrategy = ((C911850ZjA) inferResponse).LJFF;
            if (previewAutoEnterPredictResultStrategy == null) {
                i = -4;
            } else {
                Reference reference = (Reference) ((LinkedHashMap) b).get(Long.valueOf(previewAutoEnterPredictResultStrategy.getStartPredictTimestamp()));
                if (reference != null && reference.get() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (System.currentTimeMillis() - previewAutoEnterPredictResultStrategy.getStartPredictTimestamp() <= LIZIZ().LJFF()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                    if (z3) {
                        i = -1;
                    } else {
                        i = -2;
                    }
                } else {
                    i = -3;
                }
                if (Intrinsics.areEqual(previewAutoEnterPredictResultStrategy.getPredictAutoEnterEnable(), Boolean.TRUE)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("predict_auto_enter_enable", str);
                linkedHashMap.put("predict_auto_enter_stay_duration", String.valueOf(previewAutoEnterPredictResultStrategy.getPredictAutoEnterStayDuration()));
                linkedHashMap.put("predict_auto_enter_room_id", String.valueOf(previewAutoEnterPredictResultStrategy.getRoomId()));
                linkedHashMap.put("predict_auto_enter_anchor_id", String.valueOf(previewAutoEnterPredictResultStrategy.getAnchorId()));
                linkedHashMap.put("predict_auto_enter_enter_from_merge", String.valueOf(previewAutoEnterPredictResultStrategy.getEnterFromMerge()));
            }
        } else {
            i = inferResponse.LIZJ;
        }
        linkedHashMap.put("predict_code", String.valueOf(i));
        C2359291HGy.LIZLLL().sendLog("livesdk_liveai_preview_auto_enter_predict", linkedHashMap, new Object[0]);
        if (inferResponse.LIZ && (inferResponse instanceof C911850ZjA)) {
            PreviewAutoEnterPredictResultStrategy previewAutoEnterPredictResultStrategy2 = ((C911850ZjA) inferResponse).LJFF;
            if (previewAutoEnterPredictResultStrategy2 != null) {
                Map<Long, WeakReference<InterfaceC910970Zhk>> map = b;
                Reference reference2 = (Reference) ((LinkedHashMap) map).get(Long.valueOf(previewAutoEnterPredictResultStrategy2.getStartPredictTimestamp()));
                if (reference2 != null && (interfaceC910970Zhk = (InterfaceC910970Zhk) reference2.get()) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - previewAutoEnterPredictResultStrategy2.getStartPredictTimestamp();
                    PreviewAutoEnterPredictManager previewAutoEnterPredictManager = a;
                    if (jCurrentTimeMillis <= LIZIZ().LJFF()) {
                        Boolean updateCacheEnable = previewAutoEnterPredictResultStrategy2.getUpdateCacheEnable();
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.areEqual(updateCacheEnable, bool)) {
                            if (!LIZIZ().LIZJ()) {
                                Long cachedPredictAutoEnterStayDuration = previewAutoEnterPredictResultStrategy2.getCachedPredictAutoEnterStayDuration();
                                if (cachedPredictAutoEnterStayDuration != null) {
                                    long jLongValue = cachedPredictAutoEnterStayDuration.longValue();
                                    if (Intrinsics.areEqual(previewAutoEnterPredictResultStrategy2.getCachedPredictAutoEnterEnable(), bool)) {
                                        previewAutoEnterPredictManager.LIZJ().storeLong("predict_auto_enter_stay_duration_stable", jLongValue);
                                        previewAutoEnterPredictManager.LIZJ().storeBoolean("predict_auto_enter_enable_stable", true);
                                    }
                                }
                            } else {
                                Long cachedPredictAutoEnterStayDuration2 = previewAutoEnterPredictResultStrategy2.getCachedPredictAutoEnterStayDuration();
                                if (cachedPredictAutoEnterStayDuration2 != null) {
                                    previewAutoEnterPredictManager.LIZJ().storeLong("predict_auto_enter_stay_duration", cachedPredictAutoEnterStayDuration2.longValue());
                                }
                                Boolean cachedPredictAutoEnterEnable = previewAutoEnterPredictResultStrategy2.getCachedPredictAutoEnterEnable();
                                if (cachedPredictAutoEnterEnable != null) {
                                    previewAutoEnterPredictManager.LIZJ().storeBoolean("predict_auto_enter_enable", cachedPredictAutoEnterEnable.booleanValue());
                                }
                            }
                            Boolean cachedPredictAutoEnterEnable2 = previewAutoEnterPredictResultStrategy2.getCachedPredictAutoEnterEnable();
                            Lazy lazy = e;
                            if (!Intrinsics.areEqual(cachedPredictAutoEnterEnable2, Boolean.valueOf(((JSONObject) lazy.getValue()).optBoolean("predict_auto_enter_enable")))) {
                                previewAutoEnterPredictManager.LIZJ().storeLong("update_enable_timestamp", System.currentTimeMillis());
                            }
                            Long cachedPredictAutoEnterStayDuration3 = previewAutoEnterPredictResultStrategy2.getCachedPredictAutoEnterStayDuration();
                            long jOptLong = ((JSONObject) lazy.getValue()).optLong("predict_auto_enter_stay_duration");
                            if (cachedPredictAutoEnterStayDuration3 == null || cachedPredictAutoEnterStayDuration3.longValue() != jOptLong) {
                                previewAutoEnterPredictManager.LIZJ().storeLong("update_duration_timestamp", System.currentTimeMillis());
                            }
                            previewAutoEnterPredictManager.LIZJ().storeLong("predict_timestamp", System.currentTimeMillis());
                        }
                        interfaceC910970Zhk.LIZ(new JSONObject().putOpt("predict_auto_enter_enable", previewAutoEnterPredictResultStrategy2.getPredictAutoEnterEnable()).putOpt("predict_auto_enter_stay_duration", previewAutoEnterPredictResultStrategy2.getPredictAutoEnterStayDuration()).putOpt("predict_auto_enter_room_id", previewAutoEnterPredictResultStrategy2.getRoomId()).putOpt("predict_auto_enter_anchor_id", previewAutoEnterPredictResultStrategy2.getAnchorId()));
                    }
                }
                map.remove(Long.valueOf(previewAutoEnterPredictResultStrategy2.getStartPredictTimestamp()));
                return;
            }
            return;
        }
        ((LinkedHashMap) b).clear();
    }
}
