package X;

import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C19948612uf {
    public static final /* synthetic */ int a = 0;

    public void LIZJ(SmartServiceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
    }

    public Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return null;
    }

    public final Number LJIIIIZZ(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return C620002Nf.LIZJ(LJFF(featureName, jSONObject));
    }

    public final JSONObject LJ(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Object objLJFF = LJFF(featureName, jSONObject);
        if (!(objLJFF instanceof JSONObject)) {
            objLJFF = null;
        }
        return (JSONObject) objLJFF;
    }

    public final String LJIIIZ(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Object objLJFF = LJFF(featureName, jSONObject);
        if (objLJFF != null) {
            return objLJFF.toString();
        }
        return null;
    }

    public final Number LJII(String featureName, Number defValue, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        Number numberLJIIIIZZ = LJIIIIZZ(featureName, jSONObject);
        if (numberLJIIIIZZ != null) {
            return numberLJIIIIZZ;
        }
        return defValue;
    }
}
