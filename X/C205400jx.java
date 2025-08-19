package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_chat_page_loading_delay_time_setting")
/* renamed from: X.00jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C205400jx {
    public static final long LIZ;

    static {
        long longValue;
        try {
            longValue = ABManager.getInstance().getLongValue(true, "im_chat_page_loading_delay_time_setting", 31744, 800L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMChatPageLoadingDelayTimeSetting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            longValue = 800;
        }
        LIZ = longValue;
    }
}
