package X;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565550qjW {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    public static String LIZ() {
        if (Intrinsics.areEqual(((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getGeckoXDeployment(), "local_test")) {
            return LIZ;
        }
        return LIZIZ;
    }

    static {
        C1565590qja.LIZ().getGeckoConfig().LIZ.getClass();
        LIZ = "2d15e0aa4fe4a5c91eb47210a6ddf467";
        C1565590qja.LIZ().getGeckoConfig().LIZ.getClass();
        LIZIZ = "2373bbcf94c1b893dad48961d0a2d086";
        LIZJ = "49077650b1c008ddd3556a1afa08abd1";
        LIZLLL = "2e00ab79b254b2f09ca94ea913ac333c";
    }
}
