package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1328, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class AnonymousClass1328 extends C131Z {
    public final String LIZIZ;

    public abstract void LJIIIZ(int i, JSONObject jSONObject, C19948512ue c19948512ue);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1328(SmartSceneConfig sceneConfig, String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(name);
        this.LIZIZ = StringBuilderCache.release(sb);
    }

    @Override // X.C131Z
    public C19948512ue LIZ(String method, C19948512ue c19948512ue) throws JSONException {
        boolean zBooleanValue;
        Integer num;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Boolean boolLIZLLL;
        Intrinsics.checkNotNullParameter(method, "method");
        if (c19948512ue != null && (boolLIZLLL = c19948512ue.LIZLLL("__isMultiRunner")) != null) {
            zBooleanValue = boolLIZLLL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (Intrinsics.areEqual(method, "fillMonitorData") && c19948512ue != null) {
            Object objLIZIZ = c19948512ue.LIZIZ("monitorType");
            if (objLIZIZ instanceof Integer) {
                num = (Integer) objLIZIZ;
            } else {
                num = null;
            }
            Object objLIZIZ2 = c19948512ue.LIZIZ("json");
            if (objLIZIZ2 instanceof JSONObject) {
                jSONObject = (JSONObject) objLIZIZ2;
            } else {
                jSONObject = null;
            }
            if (num != null && jSONObject != null) {
                if (zBooleanValue) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext_data");
                    String strLJIIIZ = c19948512ue.LJIIIZ("__multiName");
                    if (strLJIIIZ == null) {
                        strLJIIIZ = "multiple";
                    }
                    if (jSONObjectOptJSONObject == null || (jSONObject2 = jSONObjectOptJSONObject.optJSONObject(strLJIIIZ)) == null) {
                        jSONObject2 = new JSONObject();
                    }
                    LJIIIZ(num.intValue(), jSONObject2, c19948512ue);
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.putOpt(strLJIIIZ, jSONObject2);
                    }
                } else {
                    LJIIIZ(num.intValue(), jSONObject, c19948512ue);
                    return null;
                }
            }
        }
        return null;
    }
}
