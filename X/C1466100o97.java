package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0o97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1466100o97 extends C1466180o9F {
    public final long LIZLLL;
    public final long LJ;

    public JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.APP_ID, this.LIZ);
        jSONObject.put("room_id", this.LIZIZ);
        jSONObject.put("conn_id", this.LIZJ);
        jSONObject.put("seq", this.LIZLLL);
        jSONObject.put("time_stamp", System.currentTimeMillis());
        return jSONObject;
    }

    public /* synthetic */ C1466100o97(String str, long j, long j2, long j3) {
        this(str, j, j2, j3, 1L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1466100o97(String appId, long j, long j2, long j3, long j4) {
        super(appId, j, j3);
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZLLL = j2;
        this.LJ = j4;
    }
}
