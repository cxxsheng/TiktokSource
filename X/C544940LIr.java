package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import com.ss.android.ugc.aweme.utils.GsonUtil;

/* renamed from: X.0LIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544940LIr {
    public static ThirdShareParams LIZ(String str) {
        boolean z = false;
        if (str != null && str.length() == 0) {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (ThirdShareParams) GsonUtil.fromJson(str, ThirdShareParams.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.api.mo.thi8", "for4jstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
