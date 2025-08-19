package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("im_elf_ai_feedback_single_cache")
/* renamed from: X.01N5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01N5 {
    public static final boolean LIZ;

    static {
        boolean zBooleanValue = true;
        try {
            Boolean boolValueOf = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_elf_ai_feedback_single_cache", 31744, true));
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMPetAIFeedBackSingleCache", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        LIZ = zBooleanValue;
    }
}
