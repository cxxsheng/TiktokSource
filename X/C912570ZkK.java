package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912570ZkK implements C13DO {
    public static final C912570ZkK LIZ = new C912570ZkK();
    public static final Boolean LIZIZ = new SettingKey<Boolean>() { // from class: X.0ZkL
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @Override // X.C13DO
    public final void LIZJ(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
    }

    @Override // X.C13DO
    public final void getGroupName() {
    }

    @Override // X.C13DO
    public final String LIZ(String featureName) {
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Boolean enable = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(enable, "enable");
        Object obj = null;
        if (!enable.booleanValue() || (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
            return null;
        }
        try {
            objCreateFailure = (String) featureManager.getFeature(featureName, "");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.processors.pro16.liv162", "gstrfea", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C13DO
    public final Float LIZIZ(String featureName) {
        IFeatureService iFeatureService;
        InterfaceC912590ZkM featureManager;
        Boolean bool;
        Float f;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Boolean enable = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(enable, "enable");
        boolean zBooleanValue = enable.booleanValue();
        float f2 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        if (zBooleanValue && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            Object obj = featureManager.LJI(false).get(featureName);
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            } else {
                bool = null;
            }
            if (bool != null) {
                if (bool.booleanValue()) {
                    f2 = 1.0f;
                }
                return Float.valueOf(f2);
            }
            try {
                Float fValueOf2 = Float.valueOf(((Number) featureManager.getFeature(featureName, fValueOf)).floatValue());
                Result.m1866constructorimpl(fValueOf2);
                f = fValueOf2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.processors.pro16.liv162", "gnum3fea", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                f = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(f)) {
                fValueOf = f;
            }
            return fValueOf;
        }
        return fValueOf;
    }

    @Override // X.C13DO
    public final JSONObject LIZLLL(String featureName, JSONObject jSONObject) throws JSONException {
        InterfaceC912590ZkM featureManager;
        Object feature;
        Object objCreateFailure;
        ConcurrentHashMap<String, Object> concurrentHashMapLJI;
        InterfaceC912590ZkM featureManager2;
        Object objLJIILIIL;
        JSONArray jSONArrayOptJSONArray;
        InterfaceC912590ZkM featureManager3;
        JSONObject jSONObjectLJIIIZ;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Boolean enable = LIZIZ;
        Intrinsics.checkNotNullExpressionValue(enable, "enable");
        if (!enable.booleanValue()) {
            return null;
        }
        int iHashCode = featureName.hashCode();
        if (iHashCode != -1233182991) {
            if (iHashCode != -621356340) {
                if (iHashCode != 625329735 || !featureName.equals("linkage_room_batch_feature") || jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("anchor_ids")) == null) {
                    return null;
                }
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    featureManager3 = iFeatureService.getFeatureManager();
                } else {
                    featureManager3 = null;
                }
                JSONObject jSONObject2 = new JSONObject();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (featureManager3 != null) {
                        Intrinsics.checkNotNull(strOptString);
                        jSONObjectLJIIIZ = featureManager3.LJIIIZ(strOptString);
                    } else {
                        jSONObjectLJIIIZ = null;
                    }
                    jSONObject2.putOpt(strOptString, jSONObjectLJIIIZ);
                }
                return jSONObject2;
            }
            if (!featureName.equals("linkage_room_feature") || jSONObject == null) {
                return null;
            }
            IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService2 != null) {
                featureManager2 = iFeatureService2.getFeatureManager();
            } else {
                featureManager2 = null;
            }
            JSONObject jSONObject3 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(next, "$", (String) null, 2, (Object) null);
                String strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(next, "$", (String) null, 2, (Object) null);
                if (!TextUtils.isEmpty(strSubstringBefore$default) && !TextUtils.isEmpty(strSubstringAfter$default)) {
                    if (featureManager2 != null) {
                        objLJIILIIL = featureManager2.LJIILIIL(jSONObject.opt(next), strSubstringAfter$default, strSubstringBefore$default);
                    } else {
                        objLJIILIIL = null;
                    }
                    jSONObject3.putOpt(next, objLJIILIIL);
                }
            }
            return jSONObject3;
        }
        if (featureName.equals("batch_feature")) {
            IFeatureService iFeatureService3 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService3 != null) {
                featureManager = iFeatureService3.getFeatureManager();
            } else {
                featureManager = null;
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                if (jSONObject.opt("all") != null) {
                    if (featureManager != null && (concurrentHashMapLJI = featureManager.LJI(true)) != null) {
                        return new JSONObject(concurrentHashMapLJI);
                    }
                } else {
                    JSONObject jSONObject4 = new JSONObject();
                    Iterator<String> itKeys2 = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        Object objOpt = jSONObject.opt(next2);
                        if (objOpt != null) {
                            boolean z = objOpt instanceof Number;
                            C912570ZkK c912570ZkK = LIZ;
                            if (!z && !(objOpt instanceof Boolean)) {
                                if (objOpt instanceof String) {
                                    Intrinsics.checkNotNull(next2);
                                    jSONObject4.putOpt(next2, c912570ZkK.LIZ(next2));
                                } else {
                                    if (featureManager == null) {
                                        feature = null;
                                    } else {
                                        try {
                                            Intrinsics.checkNotNull(next2);
                                            feature = featureManager.getFeature(next2, objOpt);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.processors.pro16.liv162", "gbatfea", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                    }
                                    objCreateFailure = jSONObject4.putOpt(next2, feature);
                                    Result.m1866constructorimpl(objCreateFailure);
                                    Result.m1865boximpl(objCreateFailure);
                                }
                            } else {
                                Intrinsics.checkNotNull(next2);
                                jSONObject4.putOpt(next2, c912570ZkK.LIZIZ(next2));
                            }
                        }
                    }
                    return jSONObject4;
                }
            }
        }
        return null;
    }
}
