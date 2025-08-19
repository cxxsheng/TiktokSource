package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.19sG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21717319sG implements InterfaceC21717619sJ {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ C21717219sF LIZJ;

    public final void LIZ(JSONObject jSONObject, Error error) {
        if (error != null) {
            this.LIZJ.LIZ(this.LIZ, this.LIZIZ);
            return;
        }
        if (jSONObject == null) {
            this.LIZJ.LIZ(this.LIZ, this.LIZIZ);
            return;
        }
        C21717219sF c21717219sF = this.LIZJ;
        System.currentTimeMillis();
        c21717219sF.getClass();
        if (this.LIZJ.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch suc, fetch count = ");
            sb.append(this.LIZJ.LJ);
            sb.append(", response = ");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            StringBuilderCache.release(sb);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        InterfaceC21716819sB interfaceC21716819sB = this.LIZJ.LIZ;
        if (interfaceC21716819sB != null) {
            C21716519s8 c21716519s8 = (C21716519s8) interfaceC21716819sB;
            c21716519s8.LIZ(jSONObject.optString("msg"), this.LIZ, jSONObject.optInt("code"), jSONObjectOptJSONObject, this.LIZIZ);
        }
    }

    public C21717319sG(C21717219sF c21717219sF, String str, String str2) {
        this.LIZJ = c21717219sF;
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
