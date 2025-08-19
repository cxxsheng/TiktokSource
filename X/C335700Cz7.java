package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Cz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335700Cz7 {
    public static C335690Cz6 LIZ() {
        boolean z;
        String string = ECSPService.INSTANCE.getString("pdp_bottom_nav_config", "");
        if (string.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                C335690Cz6 c335690Cz6 = (C335690Cz6) GsonUtil.fromJson(string, C335690Cz6.class);
                if (c335690Cz6 != null) {
                    return c335690Cz6;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.bot39", "reafsp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return new C335690Cz6(false, false);
    }
}
