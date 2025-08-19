package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("search_ai_share_screen_shot_scroll_delay")
/* renamed from: X.00k8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C206500k8 {
    public static final long LIZ;

    static {
        long longValue;
        try {
            longValue = ABManager.getInstance().getLongValue(true, "search_ai_share_screen_shot_scroll_delay", 31744, 500L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.ab.SearchAiShareScreenShotScrollDelay", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            longValue = 500;
        }
        LIZ = longValue;
    }
}
