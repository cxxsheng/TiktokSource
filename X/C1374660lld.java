package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterApplyApi;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374660lld implements IMomentFilterController, IMomentFilterApplyApi {
    public final C1764720vul LIZ;
    public final IMomentFilterApplyApi LIZIZ;

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentFilterApplyApi
    public final void removeFilter() {
        this.LIZIZ.removeFilter();
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentFilterApplyApi
    public final void setFilter(FilterBean filterBean, float f) {
        this.LIZIZ.setFilter(filterBean, f);
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentFilterApplyApi
    public final void setLeftRightFilters(FilterBean left, float f, FilterBean right, float f2, float f3) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        this.LIZIZ.setLeftRightFilters(left, f, right, f2, f3);
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentFilterController
    public final void onEnvReady() {
        C1771850w6G.LJI("moment_filter", "onEnvReady");
        ((InterfaceC1374590llW) this.LIZ.LJIIIIZZ.getValue()).LIZ();
    }

    public C1374660lld(C1764720vul liteCam) {
        C1374630lla c1374630lla = new C1374630lla();
        Intrinsics.checkNotNullParameter(liteCam, "liteCam");
        this.LIZ = liteCam;
        this.LIZIZ = c1374630lla;
        c1374630lla.LIZ = liteCam;
    }
}
