package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("gold_like_config")
/* renamed from: X.1AWB, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWB {

    @Group
    public static final C1AWA LIZ = new C1AWA(3, 1, "", "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/social_interaction/resource/gold_booster_gold_like_introduction.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/social_interaction/resource/introduction_flower_bg.png", "金币赞越多，作品会有更多的曝光", "用户消耗自己的金币，才能给你送出金币赞哦", null);

    public static C1AWA LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1AWA c1awa = LIZ;
            C1AWA c1awa2 = (C1AWA) settingsManager.getValueSafely("gold_like_config", C1AWA.class, c1awa);
            if (c1awa2 != null) {
                return c1awa2;
            }
            return c1awa;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.ex.gol15", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
