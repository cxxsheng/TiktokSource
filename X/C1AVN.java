package X;

import Y.ARunnableS382S0100000_46;
import android.net.Uri;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.scene.Scene;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1AVN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AVN {
    public final JSONObject LIZ = new JSONObject();
    public String LIZIZ = "";
    public HunterContext LIZJ;

    public final void LIZ() {
        HunterConfig hunterConfig;
        HunterContext hunterContext = this.LIZJ;
        if (hunterContext != null && (hunterConfig = hunterContext.LIZLLL) != null && hunterConfig.LJIIJJI) {
            return;
        }
        C1802810wuC.LIZ().post(new ARunnableS382S0100000_46(this, 25));
    }

    public final void LIZIZ(Uri uri) throws JSONException {
        String queryParameter;
        Pair<String, String> pairLIZIZ = HunterUtilsKt.LIZIZ(uri);
        if (pairLIZIZ == null) {
            pairLIZIZ = TuplesKt.to("", "");
        }
        String first = pairLIZIZ.getFirst();
        String second = pairLIZIZ.getSecond();
        this.LIZIZ = String.valueOf(uri);
        JSONObject jSONObject = this.LIZ;
        if (uri != null) {
            queryParameter = uri.getQueryParameter(Scene.SCENE_SERVICE);
        } else {
            queryParameter = null;
        }
        jSONObject.putOpt(Scene.SCENE_SERVICE, queryParameter);
        this.LIZ.putOpt("schema", this.LIZIZ);
        this.LIZ.putOpt("raw_schema", this.LIZIZ);
        this.LIZ.putOpt("channel", first);
        this.LIZ.putOpt("bundle", second);
    }

    public final void LIZJ(String key, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.putOpt(key, str);
    }
}
