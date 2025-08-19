package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597030NNa extends ECStoreModuleBinderFragment implements QViewModelOwner {
    public static final /* synthetic */ int k = 0;

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment
    public final void BV() {
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/shopping/store/live/tab/ECStoreLiveTabStubFragment";
    }

    @Override // com.bytedance.android.shopping.store.home.ECStoreModuleBinderFragment, com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ECStoreLiveTabStubFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.bytedance.android.shopping.store.tabkit.TabKitTabFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }
}
