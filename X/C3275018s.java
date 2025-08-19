package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.ab.NewPrivacySettingExperimentStruct;

@ABKey("new_privacy_setting")
/* renamed from: X.018s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3275018s {

    @Group("default")
    public static final NewPrivacySettingExperimentStruct LIZ;
    public static final NewPrivacySettingExperimentStruct LIZIZ;

    static {
        NewPrivacySettingExperimentStruct newPrivacySettingExperimentStruct = new NewPrivacySettingExperimentStruct(Boolean.FALSE, Boolean.TRUE);
        LIZ = newPrivacySettingExperimentStruct;
        try {
            NewPrivacySettingExperimentStruct newPrivacySettingExperimentStruct2 = (NewPrivacySettingExperimentStruct) ABManager.getInstance().getValueSafely(true, "new_privacy_setting", 31744, NewPrivacySettingExperimentStruct.class, newPrivacySettingExperimentStruct);
            if (newPrivacySettingExperimentStruct2 != null) {
                newPrivacySettingExperimentStruct = newPrivacySettingExperimentStruct2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ab.PrivacyMangerActivityReconstructExperiment", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            newPrivacySettingExperimentStruct = LIZ;
        }
        LIZIZ = newPrivacySettingExperimentStruct;
    }
}
