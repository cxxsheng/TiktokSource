package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;

/* renamed from: X.0glm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182550glm implements InterfaceC872300Y3t {
    public final /* synthetic */ ECSearchResultListPresenter a;

    @Override // X.InterfaceC872300Y3t
    public final String getIdentifier() {
        return "key_container_search_live";
    }

    @Override // X.InterfaceC872300Y3t
    public final Fragment getContainerFragment() {
        return this.a.getFragment();
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean M() {
        if (this.a.getFragment().getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC872300Y3t
    public final Object getAdapter() {
        RecyclerView innerView;
        ESCommonList eSCommonList = this.a.C2;
        if (eSCommonList != null && (innerView = eSCommonList.getInnerView()) != null) {
            return innerView.getAdapter();
        }
        return null;
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean isActive() {
        if (this.a.getFragment().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC872300Y3t
    public final Context getContext() {
        Context context;
        try {
            FragmentActivity activity = this.a.getFragment().getActivity();
            if (activity == null) {
                RecyclerView recyclerView = this.a.b;
                if (recyclerView != null) {
                    context = recyclerView.getContext();
                } else {
                    context = null;
                }
                if (!(context instanceof FragmentActivity)) {
                    return null;
                }
                return (FragmentActivity) context;
            }
            return activity;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.ECSearchResultListPresenter$getContainerStatusProvider$1", "getContext", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C1182550glm(ECSearchResultListPresenter eCSearchResultListPresenter) {
        this.a = eCSearchResultListPresenter;
    }
}
