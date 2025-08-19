package X;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;

/* renamed from: X.0PX8, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0PX8<T extends AbsKWidgetViewModel> extends ViewModelStoreOwner {
    ViewModelProvider.Factory getViewModelFactory();

    void onUnLoad();
}
