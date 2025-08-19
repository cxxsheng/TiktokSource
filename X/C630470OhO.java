package X;

import com.bytedance.android.liveffect.EffectWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630470OhO {
    public static int LIZ(JSONObject config, String str) {
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            JSONArray jSONArray = new JSONArray(C630570OhY.LJ(str));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                String key = JSONObjectProtectorUtils.getString(jSONObject, "key");
                if (config.has(key)) {
                    int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "dataType");
                    if (i2 == EffectWrapper.BEF_AB_DATA_TYPE_BOOL) {
                        boolean z = JSONObjectProtectorUtils.getBoolean(config, key);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        EffectWrapper.nativeConfigABBooleanValue(key, z);
                    } else if (i2 == EffectWrapper.BEF_AB_DATA_TYPE_INT) {
                        int i3 = JSONObjectProtectorUtils.getInt(config, key);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        EffectWrapper.nativeConfigABIntValue(key, i3);
                    } else if (i2 == EffectWrapper.BEF_AB_DATA_TYPE_FLOAT) {
                        float f = (float) JSONObjectProtectorUtils.getDouble(config, key);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        EffectWrapper.nativeConfigABFloatValue(key, f);
                    } else if (i2 == EffectWrapper.BEF_AB_DATA_TYPE_STRING) {
                        String stringvalue = JSONObjectProtectorUtils.getString(config, key);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        Intrinsics.checkNotNullExpressionValue(stringvalue, "stringvalue");
                        EffectWrapper.nativeConfigABStringValue(key, stringvalue);
                    }
                }
            }
            return 0;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liveffect.EffectWrapper$Companion", "setEffectABInfoWithLicense", "org/json/JSONException", ProfileManager.VERSION);
            return -1;
        }
    }
}
