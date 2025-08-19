package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.viewmodel.KtvModeOrderSongViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0PTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649770PTw implements ViewModelProvider.Factory {
    public final InterfaceC271390Ada a;
    public final InterfaceC655600Pgp b;
    public final C0PS0 c;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(KtvModeOrderSongViewModel.class)) {
            return new KtvModeOrderSongViewModel(this.a, this.b, this.c);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknow ViewModel class: ");
        sb.append(modelClass.getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C649770PTw(InterfaceC271390Ada interfaceC271390Ada, InterfaceC655600Pgp interfaceC655600Pgp, C648950PQs c648950PQs) {
        this.a = interfaceC271390Ada;
        this.b = interfaceC655600Pgp;
        this.c = c648950PQs;
    }
}
