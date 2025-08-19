package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12tX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19941612tX extends C19948612uf {
    public static final C19941612tX b = new C19941612tX();
    public static final ConcurrentHashMap<String, SmartServiceConfig> c = new ConcurrentHashMap<>();

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C19940712tO.b.LIZJ(config);
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        C19940712tO.b.LIZLLL(config, inputData);
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (Intrinsics.areEqual(featureName, "batch_feature")) {
            if (jSONObject != null) {
                try {
                    String strOptString = jSONObject.optString("serviceName");
                    if (strOptString != null && !TextUtils.isEmpty(strOptString)) {
                        ConcurrentHashMap<String, SmartServiceConfig> concurrentHashMap = c;
                        SmartServiceConfig smartServiceConfigLJ = concurrentHashMap.get(strOptString);
                        if (smartServiceConfigLJ == null) {
                            smartServiceConfigLJ = C19950212uv.LJ(strOptString, jSONObject);
                            if (smartServiceConfigLJ != null) {
                                concurrentHashMap.put(strOptString, smartServiceConfigLJ);
                                LIZJ(smartServiceConfigLJ);
                            }
                        }
                        SmartInputData smartInputDataLIZLLL = C19950212uv.LIZLLL(jSONObject);
                        LIZLLL(smartServiceConfigLJ, smartInputDataLIZLLL);
                        return new JSONObject(smartInputDataLIZLLL.LIZLLL());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.fea.pro16.com1.sma83", "gbatfea", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
        C19940712tO.b.getClass();
        return null;
    }
}
