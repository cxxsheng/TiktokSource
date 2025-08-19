package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.JvmStatic;

@SettingsKey("cross_diversion_open")
/* renamed from: X.03j8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C964703j8 {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            return SettingsManager.getInstance().getBooleanValue("cross_diversion_open", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.cro12", "isop", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CrossDiversionOpenSetting", O.C("get err: ", th.getMessage()));
            return true;
        }
    }
}
