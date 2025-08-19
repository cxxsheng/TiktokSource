package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;

/* renamed from: X.0B3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286270B3u extends BaseFeedMonitor {
    public static final String LIZLLL = BaseFeedMonitor.RequestType.SERVICE_REQUEST_TYPE_REFRESH.getType();
    public static final String LJ = BaseFeedMonitor.RequestType.SERVICE_REQUEST_TYPE_LOADMORE.getType();
    public long LIZJ;

    public static void LJIJJ(boolean z, String str, BaseFeedMonitor.SubScene subScene, Throwable th) {
        String str2;
        String str3;
        String string;
        int errorCode;
        if (BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_DRAWER_SJB == subScene) {
            HashMap map = new HashMap();
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "2";
            }
            map.put("status", str2);
            if (TextUtils.equals(str, LIZLLL)) {
                str3 = "refresh";
            } else {
                str3 = "load_more";
            }
            map.put("api_type", str3);
            if (th != null) {
                if (th instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) th;
                    errorCode = apiServerException.getErrorCode();
                    string = apiServerException.getErrorMsg();
                } else if (th instanceof NetworkErrorException) {
                    NetworkErrorException networkErrorException = (NetworkErrorException) th;
                    errorCode = networkErrorException.statusCode;
                    string = networkErrorException.getMessage();
                } else if (th instanceof ApiException) {
                    ApiException apiException = (ApiException) th;
                    errorCode = apiException.getErrorCode();
                    string = apiException.getMessage();
                } else {
                    string = th.toString();
                }
                map.put("error", string);
                map.put("code", String.valueOf(errorCode));
                C2359291HGy.LIZLLL().sendLog("livesdk_vs_special_drawer_api", map, Room.class);
            }
            string = "";
            errorCode = 0;
            map.put("error", string);
            map.put("code", String.valueOf(errorCode));
            C2359291HGy.LIZLLL().sendLog("livesdk_vs_special_drawer_api", map, Room.class);
        }
    }
}
