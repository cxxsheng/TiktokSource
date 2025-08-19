package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.UNBridgeContext;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONObject;

/* renamed from: X.0JM3, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JM3 implements InterfaceC493040JFb {
    public final /* synthetic */ BdpAppContext LIZ;

    public C0JM3(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }

    public static void LIZ(UNBridgeContext uNBridgeContext, BridgeShareResult bridgeShareResult) {
        try {
            if (!TextUtils.equals(bridgeShareResult.getContext().getEvent(), uNBridgeContext.getBridgeMsg().getTarget())) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("this method 【");
            sb.append(bridgeShareResult.getContext().getEvent());
            sb.append("】 is Sync? ");
            sb.append(bridgeShareResult.getSync());
            sb.append(" result: ");
            sb.append(bridgeShareResult.getResult());
            BdpLogger.i("StarkSDK", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject(bridgeShareResult.getResult());
            int iOptInt = jSONObject.optInt("errNo", 0);
            if (iOptInt != 0) {
                uNBridgeContext.callBackFailed(iOptInt, jSONObject.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, ""));
            } else {
                uNBridgeContext.callBackResult(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.co.StarkSDK$1", "callback2UnBridge", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("StarkSDK", "unBridge share callback fail", e);
            uNBridgeContext.callBackFailed(-1, "unBridge share callback fail");
        }
    }
}
