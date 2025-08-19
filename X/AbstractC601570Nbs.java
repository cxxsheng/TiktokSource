package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nbs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC601570Nbs<T> extends QFragmentPresenter {
    public InterfaceC601210NbI a;
    public InterfaceC601630Nby b;
    public InterfaceC601870NcM c;
    public ECStoreParam d;

    public abstract void LLJLILLLLZIIL(T t2);

    public abstract void LLJLLL();

    public final ECStoreParam LLJJL() {
        ECStoreParam eCStoreParam = this.d;
        if (eCStoreParam != null) {
            return eCStoreParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeParam");
        return null;
    }

    public final Lifecycle LLJL() {
        return LLJLIL().getLifecycle();
    }

    public final LifecycleOwner LLJLIL() {
        Fragment fragment = getFragment();
        if (fragment == null) {
            return ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        }
        return fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LLJLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC601570Nbs(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new InterfaceC601210NbI() { // from class: X.0Nbx
        };
        this.b = new InterfaceC601630Nby() { // from class: X.0Nbw
        };
        this.c = new InterfaceC601870NcM() { // from class: X.0NZo
            @Override // X.InterfaceC601870NcM
            public final void LIZ(ShopContainerType containerType, C0NXG config) {
                Intrinsics.checkNotNullParameter(containerType, "containerType");
                Intrinsics.checkNotNullParameter(config, "config");
            }

            @Override // X.InterfaceC601870NcM
            public final C0NXG LIZIZ(ShopContainerType containerType) {
                Intrinsics.checkNotNullParameter(containerType, "containerType");
                return null;
            }

            @Override // X.InterfaceC601870NcM
            public final void LIZJ(ShopContainerType type, C601830NcI listener) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC601870NcM
            public final View LIZLLL(ShopContainerType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                return null;
            }
        };
    }
}
