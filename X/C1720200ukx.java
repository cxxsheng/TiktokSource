package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@NoCache
@SettingsKey("im_stranger_con_simplify")
/* renamed from: X.0ukx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720200ukx {

    @Group(isDefault = true)
    public static final C1720210uky LIZ = new C1720210uky(false, false, false, false, new C1720190ukw(false, "折叠会话", "当前会话已折叠在陌生人消息中", 7), false);
    public static final boolean LIZIZ = LIZ().LIZJ();
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final C1720190ukw LJFF;

    public static C1720210uky LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1720210uky c1720210uky = LIZ;
            C1720210uky c1720210uky2 = (C1720210uky) settingsManager.getValueSafely("im_stranger_con_simplify", C1720210uky.class, c1720210uky);
            if (c1720210uky2 != null) {
                return c1720210uky2;
            }
            return c1720210uky;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ims19", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }

    static {
        boolean zLIZIZ;
        C1720190ukw c1720190ukwLIZLLL = LIZ().LIZLLL();
        if (c1720190ukwLIZLLL != null) {
            zLIZIZ = c1720190ukwLIZLLL.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        LIZJ = zLIZIZ;
        LIZLLL = LIZ().LIZIZ();
        LJ = LIZ().LIZ();
        LJFF = LIZ().LIZLLL();
        LIZ().getClass();
    }
}
