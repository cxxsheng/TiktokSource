package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.base.api.IBindEventBus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.07iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC1979207iN extends AbstractC1970207gv implements IBindEventBus {
    public boolean mUserVisibleHint;

    public abstract void initPanel();

    @Override // com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return false;
    }

    public void onChangeNetwork() {
    }

    public int subscriberPriority() {
        return 0;
    }

    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public Bundle getArguments() {
        Fragment fragment = getFragment();
        if (fragment == null) {
            return null;
        }
        return fragment.getArguments();
    }

    public FragmentManager getChildFragmentManager() {
        Fragment fragment = getFragment();
        if (fragment == null) {
            return null;
        }
        return fragment.getChildFragmentManager();
    }

    public boolean isResumed() {
        Fragment fragment = getFragment();
        if (fragment != null && fragment.isResumed()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroyView() {
        super.onDestroyView();
        if (isRegisterEventBus()) {
            EventBusWrapper.unregister(this);
        }
    }

    public boolean isActive() {
        AbsFragment absFragment = (AbsFragment) getFragment();
        if (absFragment != null && absFragment.isActive()) {
            return true;
        }
        return false;
    }

    public boolean isViewValid() {
        AbsFragment absFragment = (AbsFragment) getFragment();
        if (absFragment != null && absFragment.isViewValid()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1970207gv
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public void setUserVisibleHint(boolean z) {
        this.mUserVisibleHint = z;
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (isRegisterEventBus()) {
            EventBusWrapper.register(this);
        }
    }
}
