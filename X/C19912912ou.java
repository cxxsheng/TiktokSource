package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInnerService;
import com.ss.android.ugc.aweme.im.service.service.IIMInnerService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.12ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19912912ou {
    @JvmStatic
    public static final long LIZ() {
        long jLongValue;
        Long serverDeltaTime;
        if (SettingsManager.getInstance().getIntValue("im_user_press_time_use_server_settings", 0) == 1) {
            IIMInnerService iIMInnerServiceCreateIIMInnerServicebyMonsterPlugin = IMInnerService.createIIMInnerServicebyMonsterPlugin(false);
            if (iIMInnerServiceCreateIIMInnerServicebyMonsterPlugin != null && (serverDeltaTime = iIMInnerServiceCreateIIMInnerServicebyMonsterPlugin.getServerDeltaTime()) != null) {
                jLongValue = serverDeltaTime.longValue();
            } else {
                jLongValue = 0;
            }
            return System.currentTimeMillis() + jLongValue;
        }
        return System.currentTimeMillis();
    }
}
