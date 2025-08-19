package X;

import android.view.MotionEvent;
import com.bytedance.ies.uikit.base.AbsFragment;

/* renamed from: X.0L5F, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C0L5F extends AbsFragment {
    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/BaseProfileEditFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseProfileEditFragment";
    }

    public abstract void onBackPressed();

    public abstract boolean uV(MotionEvent motionEvent);
}
