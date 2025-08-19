package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19946112uG extends C19948612uf {
    public static final C19946112uG b = new C19946112uG();

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C19946312uI.b.LIZJ(config);
        C19946212uH.b.LIZJ(config);
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        C19946312uI.b.LIZLLL(config, inputData);
        C19946212uH.b.LIZLLL(config, inputData);
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) throws JSONException {
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        JSONObject jSONObject2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("type");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(featureName, "batch_feature")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBatchFeatureByType in featureName:");
            sb.append(featureName);
            sb.append(" type:");
            sb.append(strOptString);
            sb.append(" keys:");
            if (jSONObject != null) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("keys");
            } else {
                jSONArrayOptJSONArray = null;
            }
            sb.append(jSONArrayOptJSONArray);
            StringBuilderCache.release(sb);
            if (jSONObject != null && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("keys")) != null) {
                jSONObject2 = new JSONObject();
                int length = jSONArrayOptJSONArray2.length();
                for (int i = 0; i < length; i++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i);
                    Intrinsics.checkNotNull(strOptString2);
                    Object objLJIIJ = LJIIJ(strOptString2, strOptString, jSONObject);
                    if (objLJIIJ != null) {
                        if (C19940112tI.LIZLLL(objLJIIJ)) {
                            float f = C219300mC.LIZ;
                            if (f > 0.0f && Random.Default.nextFloat() < f) {
                                RuntimeException runtimeException = new RuntimeException("Client AI feature isNaNorInfiniteNumber");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getBatchFeatureByType featureName:");
                                sb2.append(featureName);
                                sb2.append(", value:");
                                sb2.append(objLJIIJ);
                                EnsureManager.ensureNotReachHere(runtimeException, StringBuilderCache.release(sb2));
                            }
                        } else {
                            jSONObject2.put(strOptString2, objLJIIJ);
                        }
                    }
                }
            }
            return jSONObject2;
        }
        return LJIIJ(featureName, strOptString, jSONObject);
    }

    public final Object LJIIJ(String str, String str2, JSONObject jSONObject) {
        Object objLJFF;
        if (Intrinsics.areEqual(str2, "sequence")) {
            Object objLJFF2 = C19946312uI.b.LJFF(str, jSONObject);
            if (objLJFF2 != null) {
                return objLJFF2;
            }
            return null;
        }
        if (Intrinsics.areEqual(str2, "single") && (objLJFF = C19946212uH.b.LJFF(str, jSONObject)) != null) {
            return objLJFF;
        }
        return null;
    }
}
