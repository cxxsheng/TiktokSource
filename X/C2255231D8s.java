package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pineapple.RPStorageRepo;
import com.ss.ugc.aweme.TCVideoRedPacketStruct;

/* renamed from: X.1D8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255231D8s {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordPacketNotOpenable ");
        sb.append(str);
        C1102370egS.LIZIZ(StringBuilderCache.release(sb));
        ((C412070Fz0) RPStorageRepo.LIZLLL.getValue()).LJ(1, str);
    }

    public static C1D93 LIZ(Aweme aweme) {
        String aid;
        String aid2;
        TCVideoRedPacketStruct tCVideoRedPacketStruct;
        C412070Fz0 c412070Fz0LIZIZ = RPStorageRepo.LIZIZ();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        int iLIZLLL = C412070Fz0.LIZLLL(c412070Fz0LIZIZ, aid, 0);
        if ((aweme == null || (tCVideoRedPacketStruct = aweme.videoRedPacketInfo) == null || !tCVideoRedPacketStruct.isVisible) && iLIZLLL != 1) {
            iLIZLLL = -1;
        }
        C1D93 c1d93 = new C1D93();
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        c1d93.LIZ = aid2;
        c1d93.LIZIZ = iLIZLLL;
        return c1d93;
    }

    public static int LIZIZ(String str) {
        if (!AccountProxyService.userService().isLogin()) {
            return 1;
        }
        if (C412070Fz0.LIZIZ(RPStorageRepo.LIZ())) {
            return C412070Fz0.LIZLLL(RPStorageRepo.LIZ(), str, 1);
        }
        return 0;
    }
}
