package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ds9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071180ds9 extends ViewModelProvider.NewInstanceFactory {
    public final C0ZHL a;

    public C1071180ds9(C0ZHL c0zhl) {
        this.a = c0zhl;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(SearchInterestChannelViewModel.class)) {
            return new SearchInterestChannelViewModel(this.a);
        }
        return (T) super.create(modelClass);
    }
}
