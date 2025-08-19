package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.big_red_packet.BigRedPacketStatusCache;
import com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService;

/* renamed from: X.0fT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132470fT0 {
    public static int LIZ;
    public static boolean LIZIZ;
    public static C1130120fPD LIZJ;

    public static boolean LIZ() {
        if (LIZ == 3 && LIZJ != null && !LIZIZ) {
            if (AccountProxyService.userService().isLogin() || BigRedPacketStatusCache.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZIZ(int i) {
        LIZ = i;
        InterfaceC1132220fSb interfaceC1132220fSb = (InterfaceC1132220fSb) GoldService.INSTANCE.query(InterfaceC1132220fSb.class);
        if (interfaceC1132220fSb != null) {
            interfaceC1132220fSb.LIZLLL(i);
        }
    }
}
