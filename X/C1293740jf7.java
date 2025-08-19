package X;

import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293740jf7 {
    public static int LIZ;
    public static int LIZIZ;

    public static boolean LIZ(boolean z) {
        if (LIZ + LIZIZ >= DitoCommonSettings.LIZ().getDitoChunkDowngradeThreshold()) {
            return false;
        }
        return !z;
    }

    public static void LIZIZ(Map params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Dito dito = Dito.LIZ;
        Gson gsonLIZJ = C1912680zlP.LIZJ();
        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII != null) {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(gsonLIZJ, params);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(gson, params)");
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZJ("DitoChunkException", jSONObjectAnyToJSONObject);
        }
    }
}
