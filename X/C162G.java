package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162G, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C162G extends ViewModelProvider.NewInstanceFactory {
    public final boolean a;

    public C162G(boolean z) {
        this.a = z;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, PoiViewModel.class)) {
            return new PoiViewModel(this.a);
        }
        return (T) super.create(modelClass);
    }
}
