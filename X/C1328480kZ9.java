package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0kZ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328480kZ9 {
    public static final C1669220tQj LIZ = new InterfaceC1669210tQi() { // from class: X.0tQj
        @Override // X.InterfaceC1669210tQi
        public final <A extends InterfaceC861103Hy> void LIZ(Class<A> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
        }

        @Override // X.InterfaceC1669210tQi
        public final <T extends InterfaceC860503Hs> void LIZIZ(Class<T> clazz, T listener) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        @Override // X.InterfaceC1669210tQi
        public final <T extends InterfaceC860503Hs> void LIZLLL(Class<T> clazz, T listener) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        @Override // X.InterfaceC1669210tQi
        public final <A extends InterfaceC861103Hy> void LJ(Class<A> clazz, A action) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(action, "action");
        }

        @Override // X.InterfaceC1669210tQi
        public final <A extends InterfaceC861103Hy> A getAbility(Class<A> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return null;
        }

        @Override // X.InterfaceC1669210tQi
        public final <T extends InterfaceC860503Hs> List<T> LIZJ(Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return CollectionsKt__CollectionsKt.emptyList();
        }
    };

    @JvmStatic
    public static final InterfaceC1669210tQi LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() == null) {
            return LIZ;
        }
        return ((C1115330f1M) ViewModelProviders.of(fragment, new ViewModelProvider.Factory() { // from class: X.06rH
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        }).get(C1115330f1M.class)).a;
    }
}
