package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20685815qH {
    public static final String LIZ(C20685715qG c20685715qG) throws JSONException {
        JSONArray jSONArrayLJII;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(c20685715qG, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("share_info", new JSONObject(c20685715qG.LIZ));
        UrlModel urlModelLJJLJ = c20685715qG.LIZIZ.LJJLJ();
        if (urlModelLJJLJ != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
            jSONArrayLJII = C599902Fm.LJII(urlList);
        } else {
            jSONArrayLJII = null;
        }
        jSONObject.put("qr_code_info", jSONArrayLJII);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
