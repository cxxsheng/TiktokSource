package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("ft_feed_processor_blacklist")
/* renamed from: X.011Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011Y {

    @Group(isDefault = true, value = "默认值")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr = new String[0];
        LIZ = strArr;
        try {
            String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("ft_feed_processor_blacklist", String[].class, strArr);
            if (strArr2 != null) {
                strArr = strArr2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.exp1.FTFeedProcessorBlacklistSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            strArr = LIZ;
        }
        LIZIZ = strArr;
    }
}
