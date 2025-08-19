package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360010DxE {
    public final CartViewModel LIZ;
    public final YaTaInstance LIZIZ;
    public final String LIZJ;
    public final PageFinder LIZLLL;
    public final AtomicBoolean LJ;

    public C360010DxE(CartViewModel cartVM, YaTaInstance yataInstance, String prefetchSessionId, PageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(cartVM, "cartVM");
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        Intrinsics.checkNotNullParameter(prefetchSessionId, "prefetchSessionId");
        this.LIZ = cartVM;
        this.LIZIZ = yataInstance;
        this.LIZJ = prefetchSessionId;
        this.LIZLLL = pageFinder;
        this.LJ = new AtomicBoolean(false);
    }
}
