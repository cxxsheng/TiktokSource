package X;

import android.content.Context;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopVideoPreviewGroupPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601580Nbt implements InterfaceC601210NbI {
    public final Context LIZ;
    public final ECStoreViewModel LIZIZ;

    public C601580Nbt(Context context, ECShopVideoPreviewGroupPresenter presenter, ECStoreViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = context;
        this.LIZIZ = viewModel;
    }
}
