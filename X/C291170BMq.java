package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0BMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291170BMq {
    @JvmStatic
    public static InterfaceC271390Ada LIZ(ViewModelStoreOwner viewModelStoreOwner, final InterfaceC271260AdN orderSongHandler) {
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(orderSongHandler, "orderSongHandler");
        return (InterfaceC271390Ada) new ViewModelProvider(viewModelStoreOwner, new ViewModelProvider.Factory(orderSongHandler) { // from class: X.0BMn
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
                Intrinsics.checkNotNullParameter(orderSongHandler, "orderSongHandler");
                this.a = orderSongHandler;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(CommonOrderSongViewModel.class)) {
                    return new CommonOrderSongViewModel(this.a);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown model ");
                sb.append(modelClass.getName());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }).get(CommonOrderSongViewModel.class);
    }
}
