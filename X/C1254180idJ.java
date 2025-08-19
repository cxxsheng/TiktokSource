package X;

import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0idJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254180idJ {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("com.ss.android.ugc.aweme.cjpay.CJOuterPayRooterActivity", "com.ss.android.ugc.aweme.cjpay.DyPayRooterActivity");
    public static volatile boolean LIZIZ;
    public static long LIZJ;
    public static C1148920ftX LIZLLL;

    public static final boolean LIZ(String str) {
        if (!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(str) && !Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.app.AppLinkHandler")) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(String str) {
        if (!Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.main.MainActivity") && !Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.splash.SplashActivity")) {
            return false;
        }
        return true;
    }
}
