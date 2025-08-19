package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.PageLayoutOpt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0doI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1068790doI extends AbstractC1071350dsQ implements InterfaceC1052410dNs, QViewModelOwner {
    @Override // X.AbstractC1071350dsQ, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/fragment/BaseRelatedHostFragment";
    }

    @Override // X.AbstractC1071350dsQ, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BaseRelatedHostFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // X.InterfaceC1052410dNs
    public final InterfaceC1056080dTn getCommentListFragment() {
        Object next;
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager;
        if (getActivity() == null) {
            return null;
        }
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1068780doH) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Fragment fragment = (Fragment) next;
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("comment_fragment");
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (!(fragmentFindFragmentByTag instanceof InterfaceC1056080dTn)) {
            return null;
        }
        return (InterfaceC1056080dTn) fragmentFindFragmentByTag;
    }

    @Override // X.AbstractC1071350dsQ, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (((Boolean) PageLayoutOpt.LIZ.getValue()).booleanValue()) {
            i = R.layout.__res_0x7f0d2c5b;
        } else {
            i = R.layout.__res_0x7f0d2c5a;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
