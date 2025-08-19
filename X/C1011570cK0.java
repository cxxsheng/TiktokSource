package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cK0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1011570cK0 {
    public final String LIZ;
    public final C1011470cJq LIZIZ;

    public JSONObject LIZ() throws JSONException {
        String str;
        Aweme aweme;
        JSONObject jSONObject = new JSONObject();
        C1011470cJq c1011470cJq = this.LIZIZ;
        Integer numValueOf = null;
        if (c1011470cJq != null) {
            str = c1011470cJq.LIZ;
        } else {
            str = null;
        }
        jSONObject.put("dcard_scene", str);
        C1011470cJq c1011470cJq2 = this.LIZIZ;
        if (c1011470cJq2 != null && (aweme = c1011470cJq2.LIZIZ) != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        jSONObject.put("aweme_type", numValueOf);
        return jSONObject;
    }

    public C1011570cK0(String eventName, C1011470cJq c1011470cJq) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = c1011470cJq;
    }
}
