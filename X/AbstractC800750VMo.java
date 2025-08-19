package X;

import android.content.Context;
import com.ss.android.ugc.aweme.account.business.twostep.bean.TwoStepAuthWayType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC800750VMo {
    public static final /* synthetic */ int LIZJ = 0;
    public final TwoStepAuthWayType LIZ;
    public final JSONObject LIZIZ;

    public String LIZIZ() {
        return "";
    }

    public abstract String LIZJ(Context context);

    public abstract String LIZLLL(Context context);

    public int LJ() {
        return -1;
    }

    public static JSONObject LIZ(Map values) throws JSONException {
        Intrinsics.checkNotNullParameter(values, "values");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : values.entrySet()) {
            jSONObject2.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }

    public AbstractC800750VMo(TwoStepAuthWayType authWay, JSONObject rawData) {
        Intrinsics.checkNotNullParameter(authWay, "authWay");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.LIZ = authWay;
        this.LIZIZ = rawData;
    }
}
