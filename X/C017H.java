package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.experiment.PandaNetworkLogSettingsConfig;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("panda_network_log_settings")
/* renamed from: X.017H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017H {

    @Group(isDefault = true, value = "default")
    public static final PandaNetworkLogSettingsConfig LIZ = new PandaNetworkLogSettingsConfig(true, false);

    public static PandaNetworkLogSettingsConfig LIZ() {
        PandaNetworkLogSettingsConfig pandaNetworkLogSettingsConfig;
        try {
            pandaNetworkLogSettingsConfig = (PandaNetworkLogSettingsConfig) SettingsManager.getInstance().getValueSafely("panda_network_log_settings", PandaNetworkLogSettingsConfig.class, LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ex.pan48", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (pandaNetworkLogSettingsConfig != null) {
            return pandaNetworkLogSettingsConfig;
        }
        Result.m1866constructorimpl(null);
        return LIZ;
    }
}
