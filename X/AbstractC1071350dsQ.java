package X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.component.fragment.AbsMLVideoFragmentComponent;
import com.ss.android.ugc.aweme.component.fragment.MLVideoFragmentState;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1071350dsQ extends CommonPageFragment {
    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/fragment/BaseRelatedStateDispatchFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseRelatedStateDispatchFragment";
    }

    public abstract AbsMLVideoFragmentComponent uV();

    public AbstractC1071350dsQ() {
        new QUIManager();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        uV();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onMultiWindowModeChanged(boolean z) {
        super.onMultiWindowModeChanged(z);
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment
    public final void setUserVisibleHintCompat(boolean z) {
        super.setUserVisibleHintCompat(z);
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C092D.LIZIZ(getActivity()).d.observe(this, new C03J4(new ALambdaS908S0100000_24(this, 501)));
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        new Pair(view, bundle);
        throw null;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        uV();
        MLVideoFragmentState mLVideoFragmentState = MLVideoFragmentState.ON_CREATE;
        new Pair(viewGroup, bundle);
        throw null;
    }
}
