package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0m8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389100m8v {
    @JvmStatic
    public static CheckMsgInfo LIZ(String str) {
        try {
            return (CheckMsgInfo) C0WXH.LIZ(str, CheckMsgInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.mo.ime2", "gchmsi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
