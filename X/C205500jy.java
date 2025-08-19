package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("search_ai_share_screen_shot_bitmap_timeout")
/* renamed from: X.00jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C205500jy {
    public static final long LIZ;

    static {
        long longValue;
        try {
            longValue = ABManager.getInstance().getLongValue(true, "search_ai_share_screen_shot_bitmap_timeout", 31744, 30000L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.ab.SearchAiShareScreenShotBitmapTimeout", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            longValue = 30000;
        }
        LIZ = longValue;
    }
}
