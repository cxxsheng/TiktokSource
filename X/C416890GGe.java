package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416890GGe {
    public static final C416920GGh LIZ(C416870GGc c416870GGc) {
        String aigcServerCodeImpl;
        Intrinsics.checkNotNullParameter(c416870GGc, "<this>");
        C416920GGh c416920GGh = new C416920GGh(c416870GGc.LJIILJJIL());
        c416920GGh.LIZJ = C416950GGk.LIZ(c416870GGc.LJIIJ());
        c416920GGh.LIZLLL = C416950GGk.LIZIZ(c416870GGc.LJIIJJI());
        AigcTaskCodeInfo aigcTaskCodeInfoLIZ = c416870GGc.LIZ();
        if (aigcTaskCodeInfoLIZ != null) {
            aigcServerCodeImpl = aigcTaskCodeInfoLIZ.getAigcServerCodeImpl();
        } else {
            aigcServerCodeImpl = null;
        }
        c416920GGh.LJ = aigcServerCodeImpl;
        c416920GGh.LJFF = c416870GGc.LIZJ();
        c416920GGh.LJI = c416870GGc.LJIILIIL();
        return c416920GGh;
    }
}
