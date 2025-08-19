package X;

import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallScene;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallType;
import kotlin.Lazy;

/* renamed from: X.12P9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12P9 {
    public static volatile long LIZ;
    public static volatile long LIZIZ;
    public static volatile long LIZJ;
    public static volatile long LIZLLL;
    public static volatile LunaAPKInstallScene LJ;
    public static volatile long LJFF;
    public static volatile LunaAPKInstallType LJI;

    public static C12OH LIZ(LunaAPKInstallScene lunaAPKInstallScene) {
        long j;
        long j2;
        long j3;
        long j4;
        Lazy lazy = MusicKVUtils.LIZ;
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("LUNA_INSTALL_FREQUENCY", 0)).intValue();
        long j5 = LIZ;
        long j6 = LJFF;
        long j7 = LIZIZ;
        if (LIZIZ <= 0) {
            j = 0;
        } else {
            j = LIZIZ - LIZ;
        }
        if (LIZJ > 0 && LIZ > 0) {
            j2 = LIZJ - LIZ;
        } else {
            j2 = 0;
        }
        if (LIZLLL > 0 && LIZJ > 0) {
            j3 = LIZLLL - LIZJ;
        } else {
            j3 = 0;
        }
        if (LIZIZ > 0 && LIZLLL > 0) {
            j4 = LIZIZ - LIZLLL;
        } else {
            j4 = 0;
        }
        return new C12OH(lunaAPKInstallScene, iIntValue, j5, j6, j7, j, j2, j3, j4, LJI);
    }
}
