package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;

@SettingsKey("ug_count_down_top_padding")
/* renamed from: X.01Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363501Mo {

    @Group
    public static final int LIZ;

    static {
        int i = 413;
        try {
            int intValue = SettingsManager.getInstance().getIntValue("ug_count_down_top_padding", 413);
            ALog.d("CountDownTimerTopPaddingSettings", "float view padding top " + intValue);
            if (intValue != 0) {
                i = intValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com36.com37.cou1.mo.CountDownTimerTopPaddingSettings", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = i;
    }
}
