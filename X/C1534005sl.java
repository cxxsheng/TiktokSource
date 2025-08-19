package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.05sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1534005sl {
    public static void LIZ(DataCenter dataCenter, String str, String str2, HashMap<String, String> map) {
        if (DouPlusUtil.LIZLLL(dataCenter)) {
            JSONObject jSONObject = new JSONObject();
            if (!map.isEmpty()) {
                try {
                    for (String str3 : map.keySet()) {
                        jSONObject.put(str3, map.get(str3));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.log.EComLogger", "le", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.putAdExtra(jSONObject);
            extraObtain.putAll(DouPlusUtil.LJFF(dataCenter));
            iLiveDouPlusService.logEvent(true, str, str2, extraObtain.map());
        }
    }
}
