package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.09Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2380509Ei {
    public static TeenAlbumActivityVM LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (TeenAlbumActivityVM) new ViewModelProvider(activity, new ViewModelProvider.Factory() { // from class: X.09Ej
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
                return new TeenAlbumActivityVM();
            }
        }).get(TeenAlbumActivityVM.class);
    }
}
