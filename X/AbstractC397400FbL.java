package X;

import android.view.View;
import androidx.fragment.app.FragmentManager;

/* renamed from: X.0FbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC397400FbL extends AbstractC1866010yY8 implements FragmentManager.OnBackStackChangedListener {
    public int e;
    public FragmentManager f;

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/chat/ImAnalyzedTalkbackFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImAnalyzedTalkbackFragment";
    }

    public final void IV() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            this.f = fragmentManager;
            this.e = fragmentManager.getBackStackEntryCount();
            fragmentManager.removeOnBackStackChangedListener(this);
            fragmentManager.addOnBackStackChangedListener(this);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
    public void onBackStackChanged() {
        int backStackEntryCount;
        int i;
        View view = getView();
        if (view != null) {
            FragmentManager fragmentManager = this.f;
            if (fragmentManager != null) {
                backStackEntryCount = fragmentManager.getBackStackEntryCount();
            } else {
                backStackEntryCount = 0;
            }
            if (backStackEntryCount == this.e) {
                i = 1;
            } else {
                i = 4;
            }
            view.setImportantForAccessibility(i);
        }
    }
}
