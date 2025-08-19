package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.event.EventActionImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6A, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N6A {
    public final InterfaceC584730Mpo LIZ;
    public final MCTFMiddleware LIZIZ;
    public C0N6B LIZJ;
    public final Map<String, Long> LIZLLL;
    public final Lazy LJ;

    public final Map LIZ(int i) {
        Fragment fragment;
        Fragment fragmentLJLLL;
        if (this.LIZJ == null) {
            this.LIZJ = C585360Mqp.LJ();
        }
        C0N6B c0n6b = this.LIZJ;
        if (c0n6b == null || (fragment = c0n6b.getFragment(i)) == null || "c0.d0".length() == 0) {
            return null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (mapCreateReportParams.isEmpty()) {
            if (this.LIZJ == null) {
                this.LIZJ = C585360Mqp.LJ();
            }
            C0N6B c0n6b2 = this.LIZJ;
            if (c0n6b2 == null || (fragmentLJLLL = c0n6b2.LJLLL(CategoryTabId.HOME.getId())) == null) {
                return null;
            }
            PageFinder pageFinderVia2 = PageFinder.via(fragmentLJLLL);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            return btmSDK.createReportParams("c0.d0", pageFinderVia2);
        }
        return mapCreateReportParams;
    }

    public C0N6A(EventActionImpl eventAction, MCTFMiddleware middleware) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        this.LIZ = eventAction;
        this.LIZIZ = middleware;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 875));
    }
}
