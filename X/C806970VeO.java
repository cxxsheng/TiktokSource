package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.experiment.ThirdPartyLoginMessageSetting;

/* renamed from: X.0VeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C806970VeO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ThirdPartyLoginMessageSetting.DialogType.values().length];
        try {
            iArr[ThirdPartyLoginMessageSetting.DialogType.QQ.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.ThirdPartyUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ThirdPartyLoginMessageSetting.DialogType.WEIXIN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.ut.ThirdPartyUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ThirdPartyLoginMessageSetting.DialogType.WEIXIN_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.ut.ThirdPartyUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
