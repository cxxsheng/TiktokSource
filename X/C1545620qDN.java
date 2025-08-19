package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545620qDN {
    public final String LIZIZ() {
        return C1532150pre.LJ.LIZ();
    }

    public final IRifleUrlInterceptor LIZ(String str) {
        InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
        if (interfaceC1545710qDWLIZIZ != null) {
            return interfaceC1545710qDWLIZIZ.LJFF(str);
        }
        return null;
    }

    public final int LIZJ(String str) {
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            return iAdLandPagePreloadServiceLJIILL.LJIIJJI(str);
        }
        return 0;
    }

    public final String LIZLLL(int i) {
        String strLIZ = C1558510qYA.LIZ(i);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "mapAppAdFrom(...)");
        return strLIZ;
    }
}
