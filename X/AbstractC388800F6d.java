package X;

import X.C388510F5a;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0F6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC388800F6d<VM extends C388510F5a> implements ViewModelProvider.Factory {
    public abstract VM LIZ();

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(KClass<T> modelClass, CreationExtras extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        C388510F5a c388510F5aLIZ = LIZ();
        Object objLIZ = extras.LIZ(C0F7V.LIZ);
        c388510F5aLIZ.getClass();
        if (objLIZ == null) {
            C384910EwI.LIZIZ.LJI("Klay", "internal error, moduleNode extra data is null", true);
        }
        c388510F5aLIZ.Yk1();
        Intrinsics.checkNotNull(c388510F5aLIZ, "null cannot be cast to non-null type T of com.bytedance.kmp.klay.vm.KlayViewModelFactory.create");
        return c388510F5aLIZ;
    }
}
