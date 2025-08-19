package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("awe_anti_addict_lottie")
/* renamed from: X.14PX, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PX {
    public static final C14PX LIZ = new C14PX();
    public static final C14PW LIZIZ = new C14PW("", "", "", 0, 0);

    @Group(isDefault = true)
    public static final C898903Wm LIZJ;
    public static final C898903Wm LIZLLL;

    static {
        C898903Wm c898903Wm;
        C898903Wm c898903Wm2 = new C898903Wm(0, MapsKt__MapsKt.emptyMap());
        LIZJ = c898903Wm2;
        try {
            c898903Wm = (C898903Wm) SettingsManager.getInstance().getValueSafely("awe_anti_addict_lottie", C898903Wm.class, c898903Wm2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.uns.set1.UnslidableHintResSettingHolder", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c898903Wm = LIZJ;
        }
        LIZLLL = c898903Wm;
    }

    public static String LIZ(String videoId) {
        Map<String, C14PW> mapLIZIZ;
        C14PW c14pw;
        String strLJ;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        C898903Wm c898903Wm = LIZLLL;
        if (c898903Wm == null || (mapLIZIZ = c898903Wm.LIZIZ()) == null || (c14pw = mapLIZIZ.get(videoId)) == null || (strLJ = c14pw.LJ()) == null) {
            String strLJ2 = LIZIZ.LJ();
            if (strLJ2 == null) {
                return "";
            }
            return strLJ2;
        }
        return strLJ;
    }

    public static int LIZIZ(String videoId) {
        Map<String, C14PW> mapLIZIZ;
        C14PW c14pw;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        C898903Wm c898903Wm = LIZLLL;
        if (c898903Wm != null && (mapLIZIZ = c898903Wm.LIZIZ()) != null && (c14pw = mapLIZIZ.get(videoId)) != null) {
            return c14pw.LIZLLL();
        }
        return LIZIZ.LIZLLL();
    }

    public static String LIZJ(String videoId) {
        Map<String, C14PW> mapLIZIZ;
        C14PW c14pw;
        String strLIZ;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        C898903Wm c898903Wm = LIZLLL;
        if (c898903Wm == null || (mapLIZIZ = c898903Wm.LIZIZ()) == null || (c14pw = mapLIZIZ.get(videoId)) == null || (strLIZ = c14pw.LIZ()) == null) {
            String strLIZ2 = LIZIZ.LIZ();
            if (strLIZ2 == null) {
                return "";
            }
            return strLIZ2;
        }
        return strLIZ;
    }
}
