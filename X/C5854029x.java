package X;

import com.bytedance.scene.Scene;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;

/* renamed from: X.029x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5854029x {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        float fFloatValue;
        Float value;
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_cold_start_predict_service");
        if (service != null && str != null) {
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, str);
            smartInputData.importantMap().putAll(map);
            SmartOutputData smartOutputDataRunSync = service.runSync(smartInputData);
            if (smartOutputDataRunSync != null && (value = smartOutputDataRunSync.getValue()) != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            if (fFloatValue < 0.5d) {
                return true;
            }
        }
        return false;
    }
}
