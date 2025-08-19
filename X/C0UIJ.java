package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseResourceMatchRule;

/* renamed from: X.0UIJ, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EnterpriseResourceMatchRule.values().length];
        try {
            iArr[EnterpriseResourceMatchRule.Customized.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.rif.AbsEnterpriseRifleContainer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
