package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608700NnN extends ECWindowProductCardGroupPresenterBase {
    public final Lazy s;

    @Override // com.bytedance.android.window.shop.product.presenter.group.ECWindowProductCardGroupPresenterBase
    public final BaseWindowTabViewModel LLLFF() {
        return (BaseWindowTabViewModel) this.s.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C608700NnN(Fragment fragment, WindowLayoutType windowLayoutType) {
        super(fragment, windowLayoutType, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 140));
    }
}
