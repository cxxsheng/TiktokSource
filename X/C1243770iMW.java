package X;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iMW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243770iMW {
    public static C1244760iO7 LIZ(int i, Cert cert) {
        ArrayList<C722402l9> arrayList;
        String asString;
        String key;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        C722102l6 c722102l6LIZLLL;
        IRulerBusinessService iRulerBusinessService = (IRulerBusinessService) ServiceManager.get().getServiceForReal(IRulerBusinessService.class);
        String strCertToken = cert.certToken();
        if (strCertToken == null) {
            strCertToken = "";
        }
        HashMap map = new HashMap();
        map.put("source", "clipboard_suite");
        map.put("api_id", Integer.valueOf(i));
        map.put("cert_token", strCertToken);
        if (iRulerBusinessService != null && (c722102l6LIZLLL = iRulerBusinessService.LIZLLL(map)) != null) {
            arrayList = c722102l6LIZLLL.LJIIIZ;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                return new C1244760iO7(false, "", strCertToken, 0);
            }
            Iterator<C722402l9> it = arrayList.iterator();
            while (it.hasNext()) {
                C722402l9 next = it.next();
                JsonElement jsonElement2 = next.LJ;
                if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("action")) != null) {
                    asString = jsonElement.getAsString();
                } else {
                    asString = null;
                }
                C719402kf c719402kf = next.LIZJ;
                if (next.LIZ == 0 && Intrinsics.areEqual(asString, "fuse")) {
                    if (c719402kf == null || (key = c719402kf.getKey()) == null) {
                        key = "intercept by rule engine";
                    }
                    return new C1244760iO7(true, key, strCertToken, -6011);
                }
            }
        }
        return new C1244760iO7(false, "", strCertToken, 0);
    }
}
