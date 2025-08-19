package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.live.ktv.common.search.viewmodel.CommonSearchViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0BMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291160BMp {
    @JvmStatic
    public static InterfaceC655600Pgp LIZ(ViewModelStoreOwner viewModelStoreOwner, final InterfaceC271260AdN ktvOrderSongHandler) {
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(ktvOrderSongHandler, "ktvOrderSongHandler");
        return (InterfaceC655600Pgp) new ViewModelProvider(viewModelStoreOwner, new ViewModelProvider.Factory(ktvOrderSongHandler) { // from class: X.0BMo
            public final InterfaceC271260AdN a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(ktvOrderSongHandler, "orderSongHandler");
                this.a = ktvOrderSongHandler;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(CommonSearchViewModel.class)) {
                    return new CommonSearchViewModel(this.a);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown model ");
                sb.append(modelClass.getName());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }).get(CommonSearchViewModel.class);
    }
}
