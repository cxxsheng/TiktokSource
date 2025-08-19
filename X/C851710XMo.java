package X;

import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851710XMo {
    public static ViewModelProvider LIZIZ(C851710XMo c851710XMo, ViewModelStoreOwner owner) {
        ViewModelProvider.Factory factory;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (owner instanceof HasDefaultViewModelProviderFactory) {
            factory = ((HasDefaultViewModelProviderFactory) owner).getDefaultViewModelProviderFactory();
        } else {
            factory = C0XDC.a;
        }
        CreationExtras extras = C851720XMp.LIZ(owner);
        c851710XMo.getClass();
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new ViewModelProvider(owner.getViewModelStore(), factory, extras);
    }

    @JvmStatic
    public static ViewModelProvider LIZ(ViewModelStore store, ViewModelProvider.Factory factory, CreationExtras extras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new ViewModelProvider(store, factory, extras);
    }
}
