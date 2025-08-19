package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.school.api.SchoolConfig;
import com.ss.android.ugc.aweme.school.experiment.SchoolSafeABManager;

/* renamed from: X.0e7Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080650e7Q {
    public static SchoolConfig LIZ() {
        SchoolConfig schoolConfig;
        if (SettingsManager.getInstance().getBooleanValue("school_config_reading_downgrade", false)) {
            return new SchoolConfig(false, false, false, false, false, false, false, false, false, false, false, false, 600, false, "发校园圈", 3, 100);
        }
        if (SchoolSafeABManager.LIZ) {
            return new SchoolConfig(false, false, false, false, false, false, false, false, false, false, false, false, 600, false, "发校园圈", 3, 100);
        }
        Object objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue(C02F2.INSTANCE, "new_school_circle_config", SchoolConfig.class);
        if ((objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue instanceof SchoolConfig) && (schoolConfig = (SchoolConfig) objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue) != null) {
            return schoolConfig;
        }
        return new SchoolConfig(false, false, false, false, false, false, false, false, false, false, false, false, 600, false, "发校园圈", 3, 100);
    }
}
