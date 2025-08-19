package X;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565670qji {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        if (Intrinsics.areEqual(((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getGeckoXDeployment(), "local_test")) {
            return "49077650b1c008ddd3556a1afa08abd1";
        }
        return "2e00ab79b254b2f09ca94ea913ac333c";
    }
}
