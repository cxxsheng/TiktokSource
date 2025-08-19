package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608950Nnm extends ECWindowProductCardGroupPresenterBase {
    public final Lazy s;

    @Override // com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase
    public final String LLL() {
        return "live_order";
    }

    @Override // com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase
    public final BaseWindowTabViewModel LLLFF() {
        return (BaseWindowTabViewModel) this.s.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C608950Nnm(Fragment fragment, C608960Nnn c608960Nnn) {
        super(fragment, null, c608960Nnn);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 135));
    }
}
