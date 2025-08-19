package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Wjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C835890Wjw extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/page/delegate/ProfilePageDelegateMicroAppLynx$MicroAppLynxShellFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfilePageDelegateMicroAppLynx$MicroAppLynxShellFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.setId(R.id.u0c);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.profile.page.delegate.ProfilePageDelegateMicroAppLynx$MicroAppLynxShellFragment.onCreateView()");
        return frameLayout;
    }
}
