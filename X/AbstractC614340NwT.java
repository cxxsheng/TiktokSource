package X;

import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;

/* renamed from: X.0NwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC614340NwT extends Fragment implements QViewModelOwner, SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/ec/store/search/cropped/ShopCroppedFragmentBase";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShopCroppedFragmentBase";
    }

    public abstract void onOffset(float f);

    public abstract void uV();

    public abstract void vV();

    public abstract void wV();
}
