package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HFB, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HFB extends C1HFE {
    public static C1HFB LIZJ;

    public C1HFB() {
        if (C1HFA.LIZLLL == null) {
            synchronized (C1HFA.class) {
                if (C1HFA.LIZLLL == null) {
                    C1HFA.LIZLLL = new C1HFA();
                }
            }
        }
        C1HFA c1hfa = C1HFA.LIZLLL;
        this.LIZIZ = c1hfa;
        c1hfa.LIZ("");
        C1HFC c1hfc = new C1HFC() { // from class: X.1HFF
            @Override // X.C1HFC
            public final void LIZIZ(String str, JSONObject jSONObject) throws JSONException {
                C936910aNa.LJIIJJI(str, 0, null, jSONObject);
            }
        };
        this.LIZ = c1hfc;
        c1hfc.LIZIZ = String.valueOf(((IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class)).appId());
    }
}
