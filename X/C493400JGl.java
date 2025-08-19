package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0JGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493400JGl implements AppbrandNetConfigService {
    public final ConcurrentHashMap<String, BdpRequestType> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, String> b = new ConcurrentHashMap<>();

    @Override // com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService
    public final String getEngineRequestType(BdpAppContext bdpAppContext) {
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            return "default";
        }
        String str = this.b.get(appId);
        if (str != null) {
            return str;
        }
        bdpAppContext.getApplicationContext();
        GameSettings gameSettings = GameSettings.MP_HELIUM_REQUEST_TYPE;
        String strLJIIIZ = C485420Iu1.LJIIIZ("default", gameSettings, GameSettings.MpHeliumRequestType.REQ_TYPE);
        bdpAppContext.getApplicationContext();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(gameSettings, GameSettings.MpHeliumRequestType.MP_IDS);
        if (jSONObjectLIZLLL != null) {
            String strOptString = jSONObjectLIZLLL.optString(appId);
            if (!TextUtils.isEmpty(strOptString)) {
                strLJIIIZ = strOptString;
            }
        }
        this.b.put(appId, strLJIIIZ);
        return strLJIIIZ;
    }

    @Override // com.minigame.merge.miniapp.service.netconfig.AppbrandNetConfigService
    public final BdpRequestType getTTRequestType(Context context, String str) {
        BdpRequestType bdpRequestType;
        if (str != null && (bdpRequestType = this.a.get(str)) != null) {
            return bdpRequestType;
        }
        context.getApplicationContext();
        GameSettings gameSettings = GameSettings.BDP_TTREQUEST_CONFIG;
        BdpRequestType bdpRequestTypeFrom = BdpRequestType.from(C485420Iu1.LJIIIZ("default", gameSettings, GameSettings.BdpTtRequestConfig.REQUEST_TYPE));
        if (str != null) {
            JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(gameSettings, GameSettings.BdpTtRequestConfig.MP_IDS);
            if (jSONObjectLIZLLL != null) {
                String strOptString = jSONObjectLIZLLL.optString(str);
                if (!TextUtils.isEmpty(strOptString)) {
                    bdpRequestTypeFrom = BdpRequestType.from(strOptString);
                }
            }
            this.a.put(str, bdpRequestTypeFrom);
        }
        return bdpRequestTypeFrom;
    }
}
