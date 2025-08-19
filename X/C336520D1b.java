package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0D1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336520D1b {
    public static C336530D1c LIZ() {
        String string = ECSPService.INSTANCE.getString("pdp_jisoo_config", "");
        if (string.length() > 0 && 1 != 0) {
            try {
                C336530D1c c336530D1c = (C336530D1c) GsonUtil.fromJson(string, C336530D1c.class);
                if (c336530D1c != null) {
                    return c336530D1c;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.jis", "reafsp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return new C336530D1c(false, "", false, 3);
    }
}
