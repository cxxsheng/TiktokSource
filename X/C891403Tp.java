package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.NearbyFeedApiSequenceConfig;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import kotlin.jvm.JvmStatic;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.03Tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C891403Tp {
    @JvmStatic
    public static final String LIZ() {
        JSONObject jSONObject = new JSONObject();
        for (String str : (String[]) NearbyFeedApiSequenceConfig.LIZIZ.getValue()) {
            JSONArray jSONArrayLIZIZ = CommonFeedServiceImpl.LJJJ().LIZ().LIZIZ(str);
            if (jSONArrayLIZIZ != null) {
                jSONObject.put(str, jSONArrayLIZIZ);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
