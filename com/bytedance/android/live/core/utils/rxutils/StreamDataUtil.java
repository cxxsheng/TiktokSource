package com.bytedance.android.live.core.utils.rxutils;

import X.C908150ZdC;
import X.C908160ZdD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class StreamDataUtil {
    public static final StreamDataUtil INSTANCE;
    public static FIFOConcurrentMap<Integer, ConcurrentHashMap<String, JSONObject>> sdkParamsCache;
    public static final Lazy sdkParamsOptimizeConfig$delegate;
    public static FIFOConcurrentMap<Integer, JSONObject> streamDataCache;
    public static final Lazy streamDataOptimizeConfig$delegate;

    private final C908160ZdD getSdkParamsOptimizeConfig() {
        return (C908160ZdD) sdkParamsOptimizeConfig$delegate.getValue();
    }

    private final C908150ZdC getStreamDataOptimizeConfig() {
        return (C908150ZdC) streamDataOptimizeConfig$delegate.getValue();
    }

    static {
        StreamDataUtil streamDataUtil = new StreamDataUtil();
        INSTANCE = streamDataUtil;
        streamDataOptimizeConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(323));
        sdkParamsOptimizeConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(322));
        if (streamDataUtil.getStreamDataOptimizeConfig().LIZIZ()) {
            streamDataCache = new FIFOConcurrentMap<>(streamDataUtil.getStreamDataOptimizeConfig().LIZ(), streamDataUtil.getStreamDataOptimizeConfig().LIZJ());
        }
        if (streamDataUtil.getSdkParamsOptimizeConfig().LIZIZ()) {
            sdkParamsCache = new FIFOConcurrentMap<>(streamDataUtil.getSdkParamsOptimizeConfig().LIZ(), streamDataUtil.getSdkParamsOptimizeConfig().LIZJ());
        }
    }

    public final JSONObject getStreamDataObject(String multiStreamData) {
        boolean z;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(multiStreamData, "multiStreamData");
        if (multiStreamData.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new JSONObject();
        }
        try {
            if (getStreamDataOptimizeConfig().LIZIZ()) {
                FIFOConcurrentMap<Integer, JSONObject> fIFOConcurrentMap = streamDataCache;
                if (fIFOConcurrentMap != null) {
                    jSONObject = fIFOConcurrentMap.get(Integer.valueOf(multiStreamData.hashCode()));
                } else {
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    JSONObject jSONObject2 = new JSONObject(multiStreamData);
                    FIFOConcurrentMap<Integer, JSONObject> fIFOConcurrentMap2 = streamDataCache;
                    if (fIFOConcurrentMap2 != null) {
                        fIFOConcurrentMap2.put(Integer.valueOf(multiStreamData.hashCode()), jSONObject2);
                        return jSONObject2;
                    }
                    return jSONObject2;
                }
                return jSONObject;
            }
            return new JSONObject(multiStreamData);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.rx.str27", "gstr1dob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public final JSONObject getResolutionSdkParamsObj(String streamDataString, String sdkKey) {
        ConcurrentHashMap<String, JSONObject> concurrentHashMap;
        Intrinsics.checkNotNullParameter(streamDataString, "streamDataString");
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        FIFOConcurrentMap<Integer, ConcurrentHashMap<String, JSONObject>> fIFOConcurrentMap = sdkParamsCache;
        if (fIFOConcurrentMap != null && (concurrentHashMap = fIFOConcurrentMap.get(Integer.valueOf(streamDataString.hashCode()))) != null) {
            return concurrentHashMap.get(sdkKey);
        }
        return null;
    }

    public final JSONObject getSdkParamsObject(String streamDataString, JSONObject jSONObject, String currentResolution, String level) {
        boolean z;
        String strOptString;
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(streamDataString, "streamDataString");
        Intrinsics.checkNotNullParameter(currentResolution, "currentResolution");
        Intrinsics.checkNotNullParameter(level, "level");
        boolean z2 = true;
        if (streamDataString.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && jSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(currentResolution);
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(level)) == null || (strOptString = jSONObjectOptJSONObject.optString("sdk_params")) == null) {
                strOptString = "";
            }
            if (strOptString.length() != 0) {
                z2 = false;
            }
            if (z2) {
                return new JSONObject();
            }
            try {
                if (getSdkParamsOptimizeConfig().LIZIZ()) {
                    FIFOConcurrentMap<Integer, ConcurrentHashMap<String, JSONObject>> fIFOConcurrentMap = sdkParamsCache;
                    if (fIFOConcurrentMap != null) {
                        ConcurrentHashMap<String, JSONObject> concurrentHashMap = fIFOConcurrentMap.get(Integer.valueOf(streamDataString.hashCode()));
                        if (concurrentHashMap != null) {
                            jSONObject2 = concurrentHashMap.get(currentResolution);
                        } else {
                            jSONObject2 = null;
                        }
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap<>();
                            jSONObject2 = new JSONObject(strOptString);
                            concurrentHashMap.put(currentResolution, jSONObject2);
                        } else if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject(strOptString);
                            concurrentHashMap.put(currentResolution, jSONObject2);
                        }
                        fIFOConcurrentMap.put(Integer.valueOf(streamDataString.hashCode()), concurrentHashMap);
                        return jSONObject2;
                    }
                    return new JSONObject(strOptString);
                }
                return new JSONObject(strOptString);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.rx.str27", "gsdpob", "java/lang/Exception", ProfileManager.VERSION);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }
}
