package X;

import com.bytedance.android.service.manager.push.notification.PushNotificationButtonInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0HTU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTU {
    public static String LIZIZ(String str) {
        try {
            return new PushBody(new JSONObject(str)).n;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ut.ope162", "getOpenUrl", "java/lang/Exception", ProfileManager.VERSION);
            C0HZA.LJ("OpenUrlUtils", e.getMessage());
            return "";
        }
    }

    public static String LIZ(PushNotificationButtonInfo pushNotificationButtonInfo, String str) {
        if (pushNotificationButtonInfo == null) {
            C0HZA.LIZIZ("OpenUrlUtils", "buttonInfo is null");
            return LIZIZ(str);
        }
        if (!pushNotificationButtonInfo.mButtonOpenUrl.isEmpty()) {
            C0HZA.LIZIZ("OpenUrlUtils", "buttonInfo.open_url is not empty");
            return pushNotificationButtonInfo.mButtonOpenUrl;
        }
        if (pushNotificationButtonInfo.mButtonAction.equals("open_app")) {
            C0HZA.LIZIZ("OpenUrlUtils", "buttonInfo.action is open_app");
            return LIZIZ(str);
        }
        C0HZA.LIZIZ("OpenUrlUtils", "buttonInfo.open_url is empty, so open_url is empty");
        return pushNotificationButtonInfo.mButtonOpenUrl;
    }
}
