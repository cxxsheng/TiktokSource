package X;

import androidx.collection.RenamedSparseArrayCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.reflect.KClass;

/* renamed from: X.0M7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C567490M7k extends ViewModel {
    public static final C567480M7j c = new ViewModelProvider.Factory() { // from class: X.0M7j
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> cls) {
            return new C567490M7k();
        }
    };
    public final RenamedSparseArrayCompat<C1EA8> a = new RenamedSparseArrayCompat<>();
    public boolean b = false;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            this.a.valueAt(i).LIZ(true);
        }
        this.a.clear();
    }
}
