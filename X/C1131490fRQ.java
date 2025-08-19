package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0fRQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131490fRQ {
    public static int LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static volatile boolean LJ;
    public static InterfaceC1131700fRl LJFF;
    public static long LJI;
    public static int LJII;

    public static long LIZ() {
        if (LJI <= 0) {
            LJI = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        }
        return LJI;
    }

    public static boolean LIZIZ() {
        if (LIZ == 2) {
            return true;
        }
        return false;
    }

    static {
        ICoinAwardExitService coinAwardExitService;
        Keva.getRepo("pendant").getInt("key_pendant_style", -1);
        LIZ = C1143870flO.LIZ().LIZ.getInt("key_pendant_hidden_status", 0);
        LIZIZ = Keva.getRepo("pendant").getBoolean("is_user_active", false);
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            coinAwardExitService = iGoldBoosterServiceLIZ.getCoinAwardExitService();
        } else {
            coinAwardExitService = null;
        }
        if (coinAwardExitService != null && coinAwardExitService.LIZIZ()) {
            LIZ = 2;
        }
        LIZJ = true;
        LJI = PolarisKevaHelper.LIZIZ().getLong("key_long_video_limit_time", -1L);
        LJII = PolarisKevaHelper.LIZ("key_loop_duration", 30);
    }

    public static void LIZLLL(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        LIZJ(i);
    }

    public static void LIZJ(int i) {
        if (i != LIZ) {
            LIZ = i;
            C1143870flO.LIZ().LIZJ("key_pendant_hidden_status", i);
            InterfaceC1128640fMp interfaceC1128640fMp = (InterfaceC1128640fMp) C1128380fMP.LIZ(InterfaceC1128640fMp.class);
            if (interfaceC1128640fMp != null) {
                interfaceC1128640fMp.LLJJJJJIL(LIZIZ(), false, true, true, true, true, null);
            }
        }
    }
}
