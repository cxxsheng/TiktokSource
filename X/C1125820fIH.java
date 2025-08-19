package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125820fIH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, C1125810fIG c1125810fIG) {
        String str;
        String strLIZIZ;
        String strLIZIZ2;
        String str2 = "capsule";
        String str3 = "profit";
        String string = "";
        switch (c1125810fIG.LIZ) {
            case 1:
                str2 = "startup";
                break;
            case 2:
                if (Intrinsics.areEqual(c1125810fIG.LJFF, "finish_all_task")) {
                    str3 = "come_tomorrow";
                    break;
                }
                break;
            case 3:
                str3 = "count_video";
                str2 = "countdown";
                break;
            case 4:
            case 6:
                break;
            case 5:
                str3 = "lottery";
                break;
            default:
                str2 = "countdown";
                str3 = "";
                break;
        }
        C1125860fIL c1125860fIL = c1125810fIG.LJ;
        if (c1125860fIL != null) {
            StringBuilder sb = new StringBuilder();
            C1125840fIJ c1125840fIJLIZIZ = c1125860fIL.LIZIZ();
            if (c1125840fIJLIZIZ == null || (strLIZIZ = c1125840fIJLIZIZ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            sb.append(strLIZIZ);
            sb.append(';');
            C1125840fIJ c1125840fIJLIZ = c1125860fIL.LIZ();
            if (c1125840fIJLIZ != null && (strLIZIZ2 = c1125840fIJLIZ.LIZIZ()) != null) {
                string = strLIZIZ2;
            }
            sb.append(string);
            string = sb.toString();
        }
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        try {
            Map<String, Object> mapLJFF = c1125810fIG.LIZIZ.LJFF();
            if (mapLJFF != null) {
                for (Map.Entry<String, Object> entry : mapLJFF.entrySet()) {
                    eventMapBuilder.appendParam(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.ev.big19", "bup", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("BigAwardEventHelper", "eventPendantShow logExtra " + th);
        }
        if (zIsLogin) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_login", str);
        eventMapBuilder.appendParam("status", ProfileManager.VERSION);
        eventMapBuilder.appendParam("bar_type", str2);
        if (!TextUtils.isEmpty(str3)) {
            eventMapBuilder.appendParam("capsule_type", str3);
        }
        if (!TextUtils.isEmpty(c1125810fIG.LJFF) && c1125860fIL != null) {
            eventMapBuilder.appendParam("bubble_type", c1125810fIG.LJFF);
        }
        if (!TextUtils.isEmpty(string)) {
            eventMapBuilder.appendParam(MiPushMessage.KEY_CONTENT, string);
        }
    }
}
