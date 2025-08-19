package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Igd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477120Igd {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", this.LIZ);
        jSONObject.put("timestamp", this.LIZIZ);
        jSONObject.put("room_id", this.LIZJ);
        jSONObject.put(Constants.APP_ID, this.LIZLLL);
        return jSONObject;
    }

    public C477120Igd(long j, String roomid, String appid) {
        Intrinsics.checkNotNullParameter(roomid, "roomid");
        Intrinsics.checkNotNullParameter(appid, "appid");
        this.LIZ = 1L;
        this.LIZIZ = j;
        this.LIZJ = roomid;
        this.LIZLLL = appid;
    }
}
