package X;

import com.bytedance.bdp.app.onecard.host.BdpOneCardHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.NetUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ubs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779930Ubs implements BdpOneCardHostService {
    @Override // com.bytedance.bdp.app.onecard.host.BdpOneCardHostService
    public final JSONObject getNetCommonParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        NetUtil.putCommonParams(map, true);
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.hos.BdpOneCardHostServiceDefaultImpl", "gnet1comp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }
}
