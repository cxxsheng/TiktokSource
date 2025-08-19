package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.backflow.CommandListSettingsService;
import com.ss.android.ugc.aweme.backflow.experiment.CommandListSettingsServiceDefaultImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

@SettingsKey("ug_command_gallery_white_list")
/* renamed from: X.02tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C777002tx {
    @JvmStatic
    public static final int LIZ() {
        CommandListSettingsService commandListSettingsServiceLIZIZ;
        int intValue = 0;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(CommandListSettingsService.class, false);
        if (serviceFromMap != null) {
            commandListSettingsServiceLIZIZ = (CommandListSettingsService) serviceFromMap;
        } else {
            commandListSettingsServiceLIZIZ = CommandListSettingsServiceDefaultImpl.LIZIZ();
        }
        commandListSettingsServiceLIZIZ.LIZ();
        try {
            CrashlyticsWrapper.log("ug_command_gallery_white_list", "get int value--- ");
            intValue = SettingsManager.getInstance().getIntValue("ug_command_gallery_white_list", 0);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.re.dou.f.sha.com9.com349", "ginwhili", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }
}
