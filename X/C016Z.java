package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@NoCache
@SettingsKey("im_stranger_msg_setting_config")
/* renamed from: X.016Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C016Z {

    @Group(isDefault = true, value = "默认开启")
    public static final C01KP LIZ = new C01KP("永久关闭陌生人消息", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 3, 7, 30}));
    public static final List<Integer> LIZIZ;

    public static C01KP LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C01KP c01kp = LIZ;
            C01KP c01kp2 = (C01KP) settingsManager.getValueSafely("im_stranger_msg_setting_config", C01KP.class, c01kp);
            if (c01kp2 != null) {
                return c01kp2;
            }
            return c01kp;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ims47", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }

    static {
        LIZ().getClass();
        LIZIZ = LIZ().LIZ();
    }
}
