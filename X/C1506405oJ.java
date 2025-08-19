package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;

/* renamed from: X.05oJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1506405oJ extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/gamecp/business/floatwindow/requestpermission/StartActivityForResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StartActivityForResultFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "onActivityResult", "fragment"));
    }
}
