package X;

import android.content.Context;
import com.bytedance.android.annie.service.live.IAnnieXLiveExtService;
import com.bytedance.android.live.browser.AnnieParamUtil;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_AUDIENCE;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.coremedia.iso.boxes.PerformerBox;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482670oZq extends IAnnieXLiveExtService {
    @Override // com.bytedance.android.annie.service.live.IAnnieXLiveExtService
    public final Map<String, Object> getCommonExtProps() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String[] strArr = AnnieParamUtil.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer value = LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_AUDIENCE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        linkedHashMap.put(PerformerBox.TYPE, value);
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            linkedHashMap.put("aid", String.valueOf(iMiddleWareHostContext.appId()));
            linkedHashMap.put("appID", String.valueOf(iMiddleWareHostContext.appId()));
            String strAppName = iMiddleWareHostContext.appName();
            Intrinsics.checkNotNullExpressionValue(strAppName, "appName(...)");
            linkedHashMap.put("appName", strAppName);
            String strAppName2 = iMiddleWareHostContext.appName();
            Intrinsics.checkNotNullExpressionValue(strAppName2, "appName(...)");
            linkedHashMap.put("app_name", strAppName2);
            String channel = iMiddleWareHostContext.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
            linkedHashMap.put("channel", channel);
            String versionCode = iMiddleWareHostContext.getVersionCode();
            Intrinsics.checkNotNullExpressionValue(versionCode, "getVersionCode(...)");
            linkedHashMap.put("version_code", versionCode);
            linkedHashMap.put("webcast_sdk_version", String.valueOf(C468020IGv.LIZ));
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            String currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            if (currentUserIdStr != null) {
                linkedHashMap.put("user_id", currentUserIdStr);
            }
            String secUid = iMiddlewareUserCenterUser.getCurrentUser().getSecUid();
            if (secUid != null) {
                linkedHashMap.put("sec_user_id", secUid);
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.annie.service.live.IAnnieXLiveExtService
    public final Map<String, Object> getCommonExtByContext(Context context) {
        int i;
        String[] strArr = AnnieParamUtil.LIZ;
        if (context != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if ((context.getResources().getConfiguration().screenLayout & 15) >= 3) {
                i = 1;
            } else {
                i = 0;
            }
            linkedHashMap.put("is_pad", Integer.valueOf(i));
            linkedHashMap.put("is_notch", Integer.valueOf(DigHoleScreenUtil.LIZ(context) ? 1 : 0));
            return linkedHashMap;
        }
        return null;
    }
}
