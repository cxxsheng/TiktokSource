package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ml.ab.PreloadStrategyV2Config;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import java.util.Objects;

@ABKey("smart_preload_strategy_v2")
/* renamed from: X.1363, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1363 {
    public static boolean LIZ;
    public static PreloadStrategyV2Config LIZIZ;
    public static JsonObject LIZJ;

    public static PreloadStrategyV2Config LIZ() {
        if (!LIZ) {
            LIZ = true;
            boolean z = MLConstants.debug;
            if (z) {
                System.currentTimeMillis();
            }
            JsonObject jsonObject = (JsonObject) ABManager.getInstance().getValueSafely(true, "smart_preload_strategy_v2", 31744, JsonObject.class, null);
            LIZJ = jsonObject;
            if (jsonObject != null) {
                LIZIZ = (PreloadStrategyV2Config) GsonProtectorUtils.fromJson(new Gson(), (JsonElement) LIZJ, PreloadStrategyV2Config.class);
            }
            if (z) {
                System.currentTimeMillis();
                Objects.toString(LIZJ);
                Objects.toString(LIZIZ);
            }
        }
        return LIZIZ;
    }
}
