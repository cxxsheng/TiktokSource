package X;

import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352320Dkp {
    public final BuyNowFragment LIZ;
    public final BuyNowViewModel LIZIZ;
    public final int LIZJ;
    public final AtomicBoolean LIZLLL;
    public final AtomicBoolean LJ;

    public C352320Dkp(BuyNowFragment fragment, BuyNowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = fragment;
        this.LIZIZ = viewModel;
        this.LIZJ = 3;
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = new AtomicBoolean(false);
    }
}
