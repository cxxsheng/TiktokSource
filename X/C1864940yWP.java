package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

@SettingsKey("im_skylight_fold_config")
/* renamed from: X.0yWP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864940yWP {

    @Group(isDefault = true)
    public static final C1864960yWR LIZ;
    public static final String LIZIZ;
    public static final int LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final int[] LJI;

    static {
        C1864960yWR c1864960yWR = new C1864960yWR(new int[]{0, 1, 2, 3}, CameraPositionSearchWaitTime.DEFAULT, "新的回忆", "{count} 个新{social_brand}", "{count} 人在线");
        LIZ = c1864960yWR;
        try {
            C1864960yWR c1864960yWR2 = (C1864960yWR) SettingsManager.getInstance().getValueSafely("im_skylight_fold_config", C1864960yWR.class, c1864960yWR);
            if (c1864960yWR2 != null) {
                c1864960yWR = c1864960yWR2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMSkylightFoldSetting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1864960yWR = LIZ;
        }
        LIZIZ = "{count}";
        LIZJ = c1864960yWR.LIZ();
        String strLIZJ = c1864960yWR.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "新的回忆";
        }
        LIZLLL = strLIZJ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC576950MdG brand = platformAbility.getBrand();
        String strLIZIZ = c1864960yWR.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "{count} 个新{social_brand}";
        }
        LJ = brand.getString(strLIZIZ, platformAbility.getBrand().getDefaultMapForMoment());
        String strLJ = c1864960yWR.LJ();
        if (strLJ == null) {
            strLJ = "{count} 人在线";
        }
        LJFF = strLJ;
        int[] iArrLIZLLL = c1864960yWR.LIZLLL();
        if (iArrLIZLLL == null) {
            iArrLIZLLL = new int[]{0, 1, 2, 3};
        }
        LJI = iArrLIZLLL;
    }
}
