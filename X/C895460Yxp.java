package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895460Yxp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SearchEnterParam searchEnterParam) {
        if (searchEnterParam != null) {
            String extra = searchEnterParam.getExtra();
            if (extra == null) {
                extra = null;
            } else {
                try {
                    String strOptString = new JSONObject(extra).optString("recommend_word_type", "");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        C0Z1B.LIZLLL(extra, jSONObject);
                        jSONObject.put("recommend_word_type", "");
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        extra = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.uti.jso26", "res6kv", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(extra + " is error. " + th);
                }
            }
            searchEnterParam.setExtra(extra);
        }
    }
}
