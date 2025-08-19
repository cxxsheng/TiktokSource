package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.ss.android.ugc.aweme.school.detail.experiment.SchoolStoryConfig;
import com.ss.android.ugc.aweme.school.experiment.SchoolSafeABManager;

@NoCache
@ABKey("new_school_story_config")
/* renamed from: X.02FG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FG {

    @Group(isDefault = true, value = "默认配置")
    public static final SchoolStoryConfig LIZ = new SchoolStoryConfig(false, "关于%s的一切都在这里", 0, "发校园圈");

    public static SchoolStoryConfig LIZ() {
        SchoolStoryConfig schoolStoryConfig;
        if (SettingsManager.getInstance().getBooleanValue("school_config_reading_downgrade", false)) {
            return (SchoolStoryConfig) ABManager.getInstance().getValueSafely(false, "new_school_story_config", 31744, SchoolStoryConfig.class, LIZ);
        }
        if (SchoolSafeABManager.LIZ) {
            return null;
        }
        Object objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue(C02F2.INSTANCE, "new_school_story_config", SchoolStoryConfig.class);
        if ((objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue instanceof SchoolStoryConfig) && (schoolStoryConfig = (SchoolStoryConfig) objCom_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getValue) != null) {
            return schoolStoryConfig;
        }
        return new SchoolStoryConfig(false, "关于%s的一切都在这里", 0, "发校园圈");
    }
}
