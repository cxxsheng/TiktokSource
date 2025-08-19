package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("ec_video_to_mall_fix_leak")
/* renamed from: X.00hY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C190500hY {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "ec_video_to_mall_fix_leak", 31744, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.ab.ECToMallMemoryLeakFix", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
