package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480020IlJ {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final C480040IlL LIZLLL;
    public String LJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mp_id", this.LIZ);
        jSONObject.put("session", this.LIZIZ);
        jSONObject.put("aid", this.LIZJ);
        C480040IlL c480040IlL = this.LIZLLL;
        c480040IlL.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data_type", c480040IlL.LIZ);
        jSONObject2.put("value", c480040IlL.LIZIZ);
        Integer num = c480040IlL.LIZJ;
        if (num != null) {
            jSONObject2.put("priority", num.intValue());
        }
        String str = c480040IlL.LIZLLL;
        if (str != null) {
            jSONObject2.put(MiPushMessage.KEY_EXTRA, str);
        }
        jSONObject.put("rank_item", jSONObject2);
        String str2 = this.LJ;
        if (str2 != null) {
            jSONObject.put("zone_id", str2);
        }
        return jSONObject;
    }

    public C480020IlJ(String mpid, String session, int i, C480040IlL rankitem) {
        Intrinsics.checkNotNullParameter(mpid, "mpid");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(rankitem, "rankitem");
        this.LIZ = mpid;
        this.LIZIZ = session;
        this.LIZJ = i;
        this.LIZLLL = rankitem;
    }
}
