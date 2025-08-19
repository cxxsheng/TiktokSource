package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("search_ai_share_max_count")
/* renamed from: X.00iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C194700iE {
    public static final int LIZ;

    static {
        int intValue = 10;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "search_ai_share_max_count", 31744, 10);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.ab.SearchAiShareMaxCount", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
