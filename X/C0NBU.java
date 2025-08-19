package X;

import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NBU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NBU implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECLynxCardPerfSession a;
    public final /* synthetic */ String b;

    public C0NBU(ECLynxCardPerfSession eCLynxCardPerfSession, String str) {
        this.a = eCLynxCardPerfSession;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        ECLynxCardPerfSession eCLynxCardPerfSession = this.a;
        if (eCLynxCardPerfSession == null) {
            return;
        }
        C590410Myy c590410Myy = C590410Myy.LIZ;
        String str = this.b;
        JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(eCLynxCardPerfSession.getParamsMap());
        ECLynxCardPerfSession eCLynxCardPerfSession2 = this.a;
        jSONObject.put("card_create_time", eCLynxCardPerfSession2.getCardCreateTime());
        jSONObject.put("scene_tag", eCLynxCardPerfSession2.LIZ);
        jSONObject.put("url", eCLynxCardPerfSession2.getUrl());
        c590410Myy.getClass();
        C590410Myy.LIZ(str, null, jSONObject, null);
    }
}
