package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_autoemoji_cache_disable_strategy_opt")
/* renamed from: X.00iW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C196500iW {
    public static final int LIZ;

    static {
        int intValue;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "im_autoemoji_cache_disable_strategy_opt", 31744, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMAutoEmojiCacheDisableOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            intValue = 0;
        }
        LIZ = intValue;
    }
}
