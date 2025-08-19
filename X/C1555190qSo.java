package X;

import android.app.Activity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555190qSo implements InterfaceC1514750pPa {
    public final void LIZ(Activity activity, String str, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Aweme awemeLJI = AwemeService.LJIJI().LJI(str);
        if (awemeLJI != null || (awemeLJI = AwemeService.LJIJI().LJIIJJI(str)) != null) {
            ComplianceServiceProvider.reportService().LJIIIIZZ(C20715515v4.LIZIZ(awemeLJI, "homepage_hot"));
            ComplianceServiceProvider.reportService().LJIIIZ(activity, C20715515v4.LIZJ(awemeLJI, "landing_page", "ad"), awemeLJI);
        }
    }
}
