package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;

/* renamed from: X.0gHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163930gHk extends ContainerIntermediateFragment {
    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    public final String CV() {
        return "userProfile";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/intermediate/ContainerIntermediateUserProfileFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ContainerIntermediateUserProfileFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    public final void EV() {
        BtmSDK.INSTANCE.registerPageInstance(this, "a1128.b7821", true);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
    public final FeedModel BV(SearchEnterParam searchEnterParam) {
        FeedModel feedModelLIZ = C1163940gHl.LIZ();
        if (feedModelLIZ == null) {
            return wV(getContext(), "intermediate/search_main_v2_profile.json");
        }
        return feedModelLIZ;
    }
}
