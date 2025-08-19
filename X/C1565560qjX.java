package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565560qjX {
    public static final String LIZ;

    public static void LIZ() {
        LIZIZ();
        C1565610qjc.LIZ.getClass();
    }

    static {
        C1565590qja.LIZ().getGeckoConfig().LIZ.getClass();
        C1565590qja.LIZ().getGeckoConfig().LIZ.getClass();
        LIZ = "2373bbcf94c1b893dad48961d0a2d086";
    }

    public static void LIZIZ() {
        String str;
        Keva repo = Keva.getRepo("hybrid_debug_settings");
        if (((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe()) {
            str = "boe";
        } else {
            str = "local_test";
        }
        Intrinsics.areEqual("online", repo.getString("gecko_deployment", str));
    }
}
