package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("search_ai_share_screen_shot_timeout")
/* renamed from: X.00jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C205600jz {
    public static final long LIZ;

    static {
        long longValue;
        try {
            longValue = ABManager.getInstance().getLongValue(true, "search_ai_share_screen_shot_timeout", 31744, 15000L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.ab.SearchAiShareScreenShotTimeout", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            longValue = 15000;
        }
        LIZ = longValue;
    }
}
